package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgqm {
    static {
        int i7 = zzgvi.zza;
        try {
            zza();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzgqt.zzc();
        zzgpy.zzc();
        zzgqg.zza(true);
        if (zzgmh.zzb()) {
            return;
        }
        zzgpq.zzd(true);
    }
}
