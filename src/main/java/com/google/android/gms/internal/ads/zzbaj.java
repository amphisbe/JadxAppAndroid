package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbaj extends zzbae {
    private MessageDigest zzb;

    @Override // com.google.android.gms.internal.ads.zzbae
    public final byte[] zzb(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = strArrSplit.length;
        int i7 = 4;
        if (length == 1) {
            int iZza = zzbai.zza(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iZza);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                    int iZza2 = zzbai.zza(strArrSplit[i9]);
                    int i10 = (iZza2 >> 16) ^ ((char) iZza2);
                    byte b8 = (byte) i10;
                    byte b10 = (byte) (i10 >> 8);
                    int i11 = i9 + i9;
                    bArr[i11] = new byte[]{b8, b10}[0];
                    bArr[i11 + 1] = b10;
                }
            } else {
                bArr = new byte[length];
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    int iZza3 = zzbai.zza(strArrSplit[i12]);
                    bArr[i12] = (byte) ((iZza3 >> 24) ^ (((iZza3 & 255) ^ ((iZza3 >> 8) & 255)) ^ ((iZza3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.zzb = zza();
        synchronized (this.zza) {
            try {
                MessageDigest messageDigest = this.zzb;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.zzb.update(bArrArray);
                byte[] bArrDigest = this.zzb.digest();
                int length2 = bArrDigest.length;
                if (length2 <= 4) {
                    i7 = length2;
                }
                byte[] bArr2 = new byte[i7];
                System.arraycopy(bArrDigest, 0, bArr2, 0, i7);
                return bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
