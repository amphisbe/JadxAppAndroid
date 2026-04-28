package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
final class zzefm implements zzdgn {
    private final zzfca zza;
    private final zzbrp zzb;
    private final AdFormat zzc;

    @Nullable
    private zzcwq zzd = null;

    public zzefm(zzfca zzfcaVar, zzbrp zzbrpVar, AdFormat adFormat) {
        this.zza = zzfcaVar;
        this.zzb = zzbrpVar;
        this.zzc = adFormat;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    @Nullable
    public final zzfca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzb(boolean z3, Context context, @Nullable zzcwl zzcwlVar) throws zzdgm {
        boolean zZzs;
        try {
            AdFormat adFormat = AdFormat.BANNER;
            int iOrdinal = this.zzc.ordinal();
            if (iOrdinal == 1) {
                zZzs = this.zzb.zzs(ObjectWrapper.wrap(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zZzs = this.zzb.zzr(ObjectWrapper.wrap(context));
                    }
                    throw new zzdgm("Adapter failed to show.");
                }
                zZzs = this.zzb.zzt(ObjectWrapper.wrap(context));
            }
            if (zZzs) {
                zzcwq zzcwqVar = this.zzd;
                if (zzcwqVar == null) {
                    return;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbI)).booleanValue() || this.zza.zzY != 2) {
                    return;
                }
                zzcwqVar.zza();
                return;
            }
            throw new zzdgm("Adapter failed to show.");
        } catch (Throwable th) {
            throw new zzdgm(th);
        }
    }

    public final void zzc(zzcwq zzcwqVar) {
        this.zzd = zzcwqVar;
    }
}
