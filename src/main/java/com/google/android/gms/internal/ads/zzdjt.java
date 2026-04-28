package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdjt {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzfcw zzc;
    private final zzdiy zzd;
    private final zzdit zze;

    @Nullable
    private final zzdkh zzf;

    @Nullable
    private final zzdkp zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbge zzj;
    private final zzdiq zzk;

    public zzdjt(com.google.android.gms.ads.internal.util.zzg zzgVar, zzfcw zzfcwVar, zzdiy zzdiyVar, zzdit zzditVar, @Nullable zzdkh zzdkhVar, @Nullable zzdkp zzdkpVar, Executor executor, Executor executor2, zzdiq zzdiqVar) {
        this.zzb = zzgVar;
        this.zzc = zzfcwVar;
        this.zzj = zzfcwVar.zzi;
        this.zzd = zzdiyVar;
        this.zze = zzditVar;
        this.zzf = zzdkhVar;
        this.zzg = zzdkpVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdiqVar;
    }

    public static /* synthetic */ void zza(zzdjt zzdjtVar, ViewGroup viewGroup) {
        zzdit zzditVar = zzdjtVar.zze;
        if (zzditVar.zzf() != null) {
            boolean z3 = viewGroup != null;
            if (zzditVar.zzc() == 2 || zzditVar.zzc() == 1) {
                zzdjtVar.zzb.zzF(zzdjtVar.zzc.zzf, String.valueOf(zzditVar.zzc()), z3);
            } else if (zzditVar.zzc() == 6) {
                com.google.android.gms.ads.internal.util.zzg zzgVar = zzdjtVar.zzb;
                String str = zzdjtVar.zzc.zzf;
                zzgVar.zzF(str, "2", z3);
                zzgVar.zzF(str, "1", z3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void zzb(final com.google.android.gms.internal.ads.zzdjt r10, com.google.android.gms.internal.ads.zzdkr r11) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdjt.zzb(com.google.android.gms.internal.ads.zzdjt, com.google.android.gms.internal.ads.zzdkr):void");
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i7) {
        if (i7 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i7 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i7 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z3) {
        View viewZzf = z3 ? this.zze.zzf() : this.zze.zzg();
        if (viewZzf == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewZzf.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZzf.getParent()).removeView(viewZzf);
        }
        viewGroup.addView(viewZzf, ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzef)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final void zzc(@Nullable zzdkr zzdkrVar) {
        zzdkh zzdkhVar;
        if (zzdkrVar == null || (zzdkhVar = this.zzf) == null || zzdkrVar.zzh() == null || !this.zzd.zzg()) {
            return;
        }
        try {
            zzdkrVar.zzh().addView(zzdkhVar.zza());
        } catch (zzcfs e2) {
            com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e2);
        }
    }

    public final void zzd(@Nullable zzdkr zzdkrVar) {
        if (zzdkrVar == null) {
            return;
        }
        Context context = zzdkrVar.zzf().getContext();
        if (com.google.android.gms.ads.internal.util.zzbv.zzi(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Activity context is needed for policy validator.");
                return;
            }
            zzdkp zzdkpVar = this.zzg;
            if (zzdkpVar == null || zzdkrVar.zzh() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(zzdkpVar.zza(zzdkrVar.zzh(), windowManager), com.google.android.gms.ads.internal.util.zzbv.zzb());
            } catch (zzcfs e2) {
                com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e2);
            }
        }
    }

    public final void zze(final zzdkr zzdkrVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdjr
            @Override // java.lang.Runnable
            public final void run() {
                zzdjt.zzb(this.zza, zzdkrVar);
            }
        });
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final boolean zzg(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }
}
