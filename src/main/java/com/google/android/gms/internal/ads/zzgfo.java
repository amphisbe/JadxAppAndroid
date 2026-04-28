package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgfo {
    public static zzgfm zza(byte[] bArr) throws GeneralSecurityException {
        try {
            zzguf zzgufVarZzf = zzguf.zzf(bArr, zzgyr.zza());
            zzgny zzgnyVarZzc = zzgny.zzc();
            zzgoy zzgoyVarZza = zzgoy.zza(zzgufVarZzf);
            return !zzgnyVarZzc.zzk(zzgoyVarZza) ? new zzgne(zzgoyVarZza) : zzgnyVarZzc.zzb(zzgoyVarZza);
        } catch (IOException e2) {
            throw new GeneralSecurityException("Failed to parse proto", e2);
        }
    }

    public static byte[] zzb(zzgfm zzgfmVar) throws GeneralSecurityException {
        return ((zzgoy) zzgny.zzc().zze(zzgfmVar, zzgoy.class)).zzc().zzaV();
    }
}
