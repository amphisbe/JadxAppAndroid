package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;
import o.h;
import o.o;
import o.r;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbef {

    @Nullable
    private r zza;

    @Nullable
    private h zzb;

    @Nullable
    private o zzc;

    @Nullable
    private zzbee zzd;

    public static boolean zzg(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i7 = 0; i7 < listQueryIntentActivities.size(); i7++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i7).activityInfo.name)) {
                        return resolveInfoResolveActivity.activityInfo.packageName.equals(zzhhh.zza(context));
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public final r zza() {
        h hVar = this.zzb;
        if (hVar == null) {
            this.zza = null;
        } else if (this.zza == null) {
            this.zza = hVar.c(null);
        }
        return this.zza;
    }

    public final void zzb(Activity activity) {
        String strZza;
        if (this.zzb == null && (strZza = zzhhh.zza(activity)) != null) {
            zzhhi zzhhiVar = new zzhhi(this);
            this.zzc = zzhhiVar;
            h.a(activity, strZza, zzhhiVar);
        }
    }

    public final void zzc(h hVar) {
        this.zzb = hVar;
        hVar.d();
        zzbee zzbeeVar = this.zzd;
        if (zzbeeVar != null) {
            zzbeeVar.zza();
        }
    }

    public final void zzd() {
        this.zzb = null;
        this.zza = null;
    }

    public final void zze(zzbee zzbeeVar) {
        this.zzd = zzbeeVar;
    }

    public final void zzf(Activity activity) {
        o oVar = this.zzc;
        if (oVar == null) {
            return;
        }
        activity.unbindService(oVar);
        this.zzb = null;
        this.zza = null;
        this.zzc = null;
    }
}
