package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.atomic.AtomicBoolean;
import o.h;
import o.o;
import o.r;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbed extends o {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    @Nullable
    private Context zzc;

    @Nullable
    private zzdsj zzd;

    @Nullable
    private r zze;

    @Nullable
    private h zzf;

    public static /* synthetic */ void zzb(zzbed zzbedVar, int i7) {
        zzdsj zzdsjVar = zzbedVar.zzd;
        if (zzdsjVar != null) {
            zzdsi zzdsiVarZza = zzdsjVar.zza();
            zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "cct_nav");
            zzdsiVarZza.zzb("cct_navs", String.valueOf(i7));
            zzdsiVarZza.zzj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(@Nullable Context context) {
        String strB;
        if (this.zzf != null || context == null || (strB = h.b(context, null, false)) == null || strB.equals(context.getPackageName())) {
            return;
        }
        h.a(context, strB, this);
    }

    @Override // o.o
    public final void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull h hVar) {
        this.zzf = hVar;
        hVar.d();
        this.zze = hVar.c(new zzbec(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    @Nullable
    public final r zza() {
        if (this.zze == null) {
            zzcaf.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbeb
                @Override // java.lang.Runnable
                public final void run() {
                    zzbed zzbedVar = this.zza;
                    zzbedVar.zzf(zzbedVar.zzc);
                }
            });
        }
        return this.zze;
    }

    public final void zzd(Context context, zzdsj zzdsjVar) {
        if (this.zzb.getAndSet(true)) {
            return;
        }
        this.zzc = context;
        this.zzd = zzdsjVar;
        zzf(context);
    }

    public final void zze(final int i7) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeS)).booleanValue() || this.zzd == null) {
            return;
        }
        zzcaf.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbea
            @Override // java.lang.Runnable
            public final void run() {
                zzbed.zzb(this.zza, i7);
            }
        });
    }
}
