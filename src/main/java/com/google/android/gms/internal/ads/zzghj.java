package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzghj {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private zzghk zzd = zzghk.zzc;

    private zzghj() {
    }

    public final zzghj zza(int i7) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzghj zzb(int i7) throws GeneralSecurityException {
        if (i7 != 16 && i7 != 24 && i7 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i7)));
        }
        this.zza = Integer.valueOf(i7);
        return this;
    }

    public final zzghj zzc(int i7) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzghj zzd(zzghk zzghkVar) {
        this.zzd = zzghkVar;
        return this;
    }

    public final zzghm zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (this.zzd == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (this.zzc == null) {
            throw new GeneralSecurityException("Tag size is not set");
        }
        int iIntValue = num.intValue();
        this.zzb.getClass();
        this.zzc.getClass();
        return new zzghm(iIntValue, 12, 16, this.zzd, null);
    }

    public /* synthetic */ zzghj(zzghl zzghlVar) {
    }
}
