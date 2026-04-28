package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmg implements zzfmj {
    private static final zzfmg zza = new zzfmg(new zzfmk());
    private Date zzb;
    private boolean zzc;
    private final zzfmk zzd;
    private boolean zze;

    private zzfmg(zzfmk zzfmkVar) {
        this.zzd = zzfmkVar;
    }

    public static zzfmg zza() {
        return zza;
    }

    public final Date zzb() {
        Date date = this.zzb;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfmj
    public final void zzc(boolean z3) {
        if (!this.zze && z3) {
            Date date = new Date();
            Date date2 = this.zzb;
            if (date2 == null || date.after(date2)) {
                this.zzb = date;
                if (this.zzc) {
                    Iterator it = zzfmi.zza().zzb().iterator();
                    while (it.hasNext()) {
                        ((zzflp) it.next()).zzg().zzg(zzb());
                    }
                }
            }
        }
        this.zze = z3;
    }

    public final void zzd(@NonNull Context context) {
        if (this.zzc) {
            return;
        }
        zzfmk zzfmkVar = this.zzd;
        zzfmkVar.zzd(context);
        zzfmkVar.zze(this);
        zzfmkVar.zzf();
        this.zze = zzfmkVar.zza;
        this.zzc = true;
    }
}
