package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgpy implements zzgow {
    private static final zzgpy zza = new zzgpy();

    private zzgpy() {
    }

    public static void zzc() throws GeneralSecurityException {
        zzgnv.zza().zzd(zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgow
    public final Class zza() {
        return zzgpv.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgow
    public final Class zzb() {
        return zzgpv.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgow
    public final /* bridge */ /* synthetic */ Object zze(zzgmy zzgmyVar, zzgnh zzgnhVar, zzgor zzgorVar) throws GeneralSecurityException {
        zzgxe zzgxeVarZzc;
        zzgfg zzgfgVarZzc = ((zzgfi) zzgmyVar).zzc();
        zzgoj zzgojVar = new zzgoj();
        for (int i7 = 0; i7 < zzgmyVar.zza(); i7++) {
            zzgfg zzgfgVarZzb = ((zzgfi) zzgmyVar).zzb(i7);
            if (zzgfgVarZzb.zzc().equals(zzgfb.zza)) {
                zzgpv zzgpvVar = (zzgpv) zzgorVar.zza(zzgfgVarZzb);
                zzgez zzgezVarZzb = zzgfgVarZzb.zzb();
                if (zzgezVarZzb instanceof zzgqn) {
                    zzgxeVarZzc = ((zzgqn) zzgezVarZzb).zzd();
                } else {
                    if (!(zzgezVarZzb instanceof zzgnd)) {
                        throw new GeneralSecurityException(AbstractC4549a.h("Cannot get output prefix for key of class ", zzgezVarZzb.getClass().getName(), " with parameters ", String.valueOf(zzgezVarZzb.zza())));
                    }
                    zzgxeVarZzc = ((zzgnd) zzgezVarZzb).zzc();
                }
                zzgojVar.zza(zzgxeVarZzc, zzgpvVar);
            }
        }
        return new zzgpw(zzgojVar.zzb(), (zzgpv) zzgorVar.zza(zzgfgVarZzc), null);
    }
}
