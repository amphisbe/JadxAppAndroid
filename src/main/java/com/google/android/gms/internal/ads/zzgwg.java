package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwg implements zzget {
    private final zzgww zza;
    private final zzgfl zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzgwg(zzgww zzgwwVar, zzgfl zzgflVar, int i7, byte[] bArr) {
        this.zza = zzgwwVar;
        this.zzb = zzgflVar;
        this.zzc = i7;
        this.zzd = bArr;
    }

    public static zzget zzb(zzggi zzggiVar) throws GeneralSecurityException {
        zzgvz zzgvzVar = new zzgvz(zzggiVar.zze().zzd(zzgey.zza()), zzggiVar.zzd().zzd());
        String strValueOf = String.valueOf(zzggiVar.zzd().zzg());
        return new zzgwg(zzgvzVar, new zzgxb(new zzgxa("HMAC".concat(strValueOf), new SecretKeySpec(zzggiVar.zzf().zzd(zzgey.zza()), "HMAC")), zzggiVar.zzd().zze()), zzggiVar.zzd().zze(), zzggiVar.zzb().zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzget
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzd;
        int length = bArr.length;
        int i7 = this.zzc;
        int length2 = bArr3.length;
        if (length < i7 + length2) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!zzgpj.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int i9 = length - i7;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i9);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i9, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8);
        if (MessageDigest.isEqual(((zzgxb) this.zzb).zzc(zzgwe.zzb(bArr2, bArrCopyOfRange, bArrCopyOf)), bArrCopyOfRange2)) {
            return this.zza.zza(bArrCopyOfRange);
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
