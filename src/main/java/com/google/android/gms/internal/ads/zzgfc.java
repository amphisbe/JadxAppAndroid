package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgfc {
    public static final zzgfm zza(zzgfm zzgfmVar) throws GeneralSecurityException {
        return zzgfmVar != null ? zzgfmVar : zzgfo.zza(zzb(null).zzaV());
    }

    public static final zzguf zzb(zzgfm zzgfmVar) {
        try {
            return ((zzgoy) zzgny.zzc().zze(null, zzgoy.class)).zzc();
        } catch (GeneralSecurityException e2) {
            throw new zzgpi("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat("null"), e2);
        }
    }
}
