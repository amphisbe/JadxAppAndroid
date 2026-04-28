package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwc implements zzget {
    private static final ThreadLocal zza = new zzgwa();
    private static final ThreadLocal zzb = new zzgwb();
    private final byte[] zzc;
    private final byte[] zzd;
    private final byte[] zze;
    private final SecretKeySpec zzf;
    private final int zzg;

    private zzgwc(byte[] bArr, int i7, byte[] bArr2) throws GeneralSecurityException {
        if (!zzgmg.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i7 != 12 && i7 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.zzg = i7;
        zzgxc.zza(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.kuaishou.weapon.p0.b.f21076e);
        this.zzf = secretKeySpec;
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrZzd = zzd(cipher.doFinal(new byte[16]));
        this.zzc = bArrZzd;
        this.zzd = zzd(bArrZzd);
        this.zze = bArr2;
    }

    public static zzget zzb(zzggu zzgguVar) throws GeneralSecurityException {
        if (zzgmg.zza(1)) {
            return new zzgwc(zzgguVar.zze().zzd(zzgey.zza()), zzgguVar.zzd().zzb(), zzgguVar.zzb().zzd());
        }
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    private static void zzc(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            bArr[i7] = (byte) (bArr[i7] ^ bArr2[i7]);
        }
    }

    private static byte[] zzd(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i7 = 0;
        while (i7 < 15) {
            byte b8 = bArr[i7];
            int i9 = i7 + 1;
            bArr2[i7] = (byte) (((b8 + b8) ^ ((bArr[i9] & 255) >>> 7)) & 255);
            i7 = i9;
        }
        byte b10 = bArr[15];
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (b10 + b10));
        return bArr2;
    }

    private final byte[] zze(Cipher cipher, int i7, byte[] bArr, int i9, int i10) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int length;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i7;
        if (i10 == 0) {
            zzc(bArr2, this.zzc);
            return cipher.doFinal(bArr2);
        }
        byte[] bArr3 = new byte[16];
        cipher.doFinal(bArr2, 0, 16, bArr3);
        int i11 = 0;
        while (true) {
            byte[] bArr4 = bArr2;
            bArr2 = bArr3;
            bArr3 = bArr4;
            if (i10 - i11 <= 16) {
                break;
            }
            for (int i12 = 0; i12 < 16; i12++) {
                bArr2[i12] = (byte) (bArr[(i9 + i11) + i12] ^ bArr2[i12]);
            }
            cipher.doFinal(bArr2, 0, 16, bArr3);
            i11 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11 + i9, i9 + i10);
        if (bArrCopyOfRange.length == 16) {
            zzc(bArrCopyOfRange, this.zzc);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(this.zzd, 16);
            int i13 = 0;
            while (true) {
                length = bArrCopyOfRange.length;
                if (i13 >= length) {
                    break;
                }
                bArrCopyOf[i13] = (byte) (bArrCopyOf[i13] ^ bArrCopyOfRange[i13]);
                i13++;
            }
            bArrCopyOf[length] = (byte) (bArrCopyOf[length] ^ ByteCompanionObject.MIN_VALUE);
            bArrCopyOfRange = bArrCopyOf;
        }
        zzc(bArr2, bArrCopyOfRange);
        cipher.doFinal(bArr2, 0, 16, bArr3);
        return bArr3;
    }

    @Override // com.google.android.gms.internal.ads.zzget
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zze;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i7 = this.zzg;
        int i9 = ((length - length2) - i7) - 16;
        if (i9 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzgpj.zzc(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = (Cipher) zza.get();
        SecretKeySpec secretKeySpec = this.zzf;
        cipher.init(1, secretKeySpec);
        byte[] bArrZze = zze(cipher, 0, bArr, length2, i7);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte b8 = 0;
        byte[] bArrZze2 = zze(cipher, 1, bArr4, 0, bArr4.length);
        byte[] bArrZze3 = zze(cipher, 2, bArr, length2 + i7, i9);
        int i10 = length - 16;
        int i11 = 0;
        while (i11 < 16) {
            byte b10 = (byte) (b8 | (((bArr[i10 + i11] ^ bArrZze2[i11]) ^ bArrZze[i11]) ^ bArrZze3[i11]));
            i11++;
            b8 = b10;
        }
        if (b8 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) zzb.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrZze));
        return cipher2.doFinal(bArr, bArr3.length + i7, i9);
    }
}
