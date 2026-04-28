package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzglh {
    int[] zza;
    private final int zzb;

    public zzglh(byte[] bArr, int i7) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzglf.zze(bArr);
        this.zzb = i7;
    }

    public abstract int zza();

    public abstract int[] zzb(int[] iArr, int i7);

    public final ByteBuffer zzc(byte[] bArr, int i7) {
        int[] iArrZzb = zzb(zzglf.zze(bArr), i7);
        int[] iArr = (int[]) iArrZzb.clone();
        zzglf.zzc(iArr);
        for (int i9 = 0; i9 < 16; i9++) {
            iArrZzb[i9] = iArrZzb[i9] + iArr[i9];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZzb, 0, 16);
        return byteBufferOrder;
    }

    public final byte[] zzd(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length != zza()) {
            throw new GeneralSecurityException(AbstractC3879d.k(zza(), "The nonce length (in bytes) must be "));
        }
        int iRemaining = byteBuffer.remaining();
        int i7 = iRemaining / 64;
        for (int i9 = 0; i9 < i7 + 1; i9++) {
            ByteBuffer byteBufferZzc = zzc(bArr, this.zzb + i9);
            if (i9 == i7) {
                zzgwe.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, iRemaining % 64);
            } else {
                zzgwe.zza(byteBufferAllocate, byteBuffer, byteBufferZzc, 64);
            }
        }
        return byteBufferAllocate.array();
    }
}
