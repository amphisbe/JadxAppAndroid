package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzban extends zzbae {
    private MessageDigest zzb;
    private final int zzc;
    private final int zzd;

    public zzban(int i7) {
        int i9 = i7 >> 3;
        this.zzc = (i7 & 7) > 0 ? i9 + 1 : i9;
        this.zzd = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    public final byte[] zzb(String str) {
        synchronized (this.zza) {
            try {
                MessageDigest messageDigestZza = zza();
                this.zzb = messageDigestZza;
                if (messageDigestZza == null) {
                    return new byte[0];
                }
                messageDigestZza.reset();
                this.zzb.update(str.getBytes(Charset.forName("UTF-8")));
                byte[] bArrDigest = this.zzb.digest();
                int length = bArrDigest.length;
                int i7 = this.zzc;
                if (length > i7) {
                    length = i7;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                int i9 = this.zzd & 7;
                if (i9 > 0) {
                    long j = 0;
                    for (int i10 = 0; i10 < length; i10++) {
                        if (i10 > 0) {
                            j <<= 8;
                        }
                        j += (long) (bArr[i10] & 255);
                    }
                    long j9 = j >>> (8 - i9);
                    while (true) {
                        i7--;
                        if (i7 < 0) {
                            break;
                        }
                        bArr[i7] = (byte) (255 & j9);
                        j9 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
