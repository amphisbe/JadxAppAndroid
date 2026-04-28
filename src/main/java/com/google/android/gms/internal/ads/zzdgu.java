package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdgu implements zzcrd {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzhhg zzd;
    private final zzdje zze;

    public zzdgu(Map map, Map map2, Map map3, zzhhg zzhhgVar, zzdje zzdjeVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzhhgVar;
        this.zze = zzdjeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcrd
    @Nullable
    public final zzedm zza(int i7, String str) {
        zzedm zzedmVarZza;
        zzedm zzedmVar = (zzedm) this.zza.get(str);
        if (zzedmVar != null) {
            return zzedmVar;
        }
        if (i7 != 1) {
            if (i7 != 4) {
                return null;
            }
            zzefv zzefvVar = (zzefv) this.zzc.get(str);
            if (zzefvVar != null) {
                return new zzedn(zzefvVar, new zzfve() { // from class: com.google.android.gms.internal.ads.zzcrf
                    @Override // com.google.android.gms.internal.ads.zzfve
                    public final Object apply(Object obj) {
                        return new zzcri((List) obj);
                    }
                });
            }
            zzedmVarZza = (zzedm) this.zzb.get(str);
            if (zzedmVarZza == null) {
                return null;
            }
        } else if (this.zze.zze() == null || (zzedmVarZza = ((zzcrd) this.zzd.zzb()).zza(i7, str)) == null) {
            return null;
        }
        return new zzedn(zzedmVarZza, new zzfve() { // from class: com.google.android.gms.internal.ads.zzcrg
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                return new zzcri((zzcra) obj);
            }
        });
    }
}
