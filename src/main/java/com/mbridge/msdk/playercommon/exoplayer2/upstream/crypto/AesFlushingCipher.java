package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class AesFlushingCipher {
    private final int blockSize;
    private final Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    public AesFlushingCipher(int i7, byte[] bArr, long j, long j9) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.cipher = cipher;
            int blockSize = cipher.getBlockSize();
            this.blockSize = blockSize;
            this.zerosBlock = new byte[blockSize];
            this.flushedBlock = new byte[blockSize];
            long j10 = blockSize;
            long j11 = j9 / j10;
            int i9 = (int) (j9 % j10);
            cipher.init(i7, new SecretKeySpec(bArr, Util.splitAtFirst(cipher.getAlgorithm(), "/")[0]), new IvParameterSpec(getInitializationVector(j, j11)));
            if (i9 != 0) {
                updateInPlace(new byte[i9], 0, i9);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    private byte[] getInitializationVector(long j, long j9) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j9).array();
    }

    private int nonFlushingUpdate(byte[] bArr, int i7, int i9, byte[] bArr2, int i10) {
        try {
            return this.cipher.update(bArr, i7, i9, bArr2, i10);
        } catch (ShortBufferException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void update(byte[] bArr, int i7, int i9, byte[] bArr2, int i10) {
        int i11 = i7;
        do {
            int i12 = this.pendingXorBytes;
            if (i12 <= 0) {
                int iNonFlushingUpdate = nonFlushingUpdate(bArr, i11, i9, bArr2, i10);
                if (i9 == iNonFlushingUpdate) {
                    return;
                }
                int i13 = i9 - iNonFlushingUpdate;
                int i14 = 0;
                Assertions.checkState(i13 < this.blockSize);
                int i15 = i10 + iNonFlushingUpdate;
                int i16 = this.blockSize - i13;
                this.pendingXorBytes = i16;
                Assertions.checkState(nonFlushingUpdate(this.zerosBlock, 0, i16, this.flushedBlock, 0) == this.blockSize);
                while (i14 < i13) {
                    bArr2[i15] = this.flushedBlock[i14];
                    i14++;
                    i15++;
                }
                return;
            }
            bArr2[i10] = (byte) (bArr[i11] ^ this.flushedBlock[this.blockSize - i12]);
            i10++;
            i11++;
            this.pendingXorBytes = i12 - 1;
            i9--;
        } while (i9 != 0);
    }

    public void updateInPlace(byte[] bArr, int i7, int i9) {
        update(bArr, i7, i9, bArr, i7);
    }
}
