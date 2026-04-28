package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdkw implements zzdjb, zzdax {

    @Nullable
    private final zzbqf zza;
    private final zzcwq zzb;
    private final zzcym zzc;
    private final zzcvw zzd;
    private final zzdeb zze;
    private final Context zzf;
    private final zzfca zzg;
    private final VersionInfoParcel zzh;
    private final zzfcw zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private boolean zzl = true;

    @Nullable
    private final zzbqb zzm;

    @Nullable
    private final zzbqc zzn;

    public zzdkw(@Nullable zzbqb zzbqbVar, @Nullable zzbqc zzbqcVar, @Nullable zzbqf zzbqfVar, zzcwq zzcwqVar, zzcym zzcymVar, zzcvw zzcvwVar, zzdeb zzdebVar, Context context, zzfca zzfcaVar, VersionInfoParcel versionInfoParcel, zzfcw zzfcwVar) {
        this.zzm = zzbqbVar;
        this.zzn = zzbqcVar;
        this.zza = zzbqfVar;
        this.zzb = zzcwqVar;
        this.zzc = zzcymVar;
        this.zzd = zzcvwVar;
        this.zze = zzdebVar;
        this.zzf = context;
        this.zzg = zzfcaVar;
        this.zzh = versionInfoParcel;
        this.zzi = zzfcwVar;
    }

    private final void zzc(View view) {
        try {
            zzbqf zzbqfVar = this.zza;
            if (zzbqfVar != null && !zzbqfVar.zzA()) {
                zzbqfVar.zzw(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzli)).booleanValue()) {
                    this.zze.zzdf();
                    return;
                }
                return;
            }
            zzbqb zzbqbVar = this.zzm;
            if (zzbqbVar != null && !zzbqbVar.zzx()) {
                zzbqbVar.zzs(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzli)).booleanValue()) {
                    this.zze.zzdf();
                    return;
                }
                return;
            }
            zzbqc zzbqcVar = this.zzn;
            if (zzbqcVar == null || zzbqcVar.zzv()) {
                return;
            }
            zzbqcVar.zzq(ObjectWrapper.wrap(view));
            this.zzd.onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzli)).booleanValue()) {
                this.zze.zzdf();
            }
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call handleClick", e2);
        }
    }

    private static final HashMap zzd(Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            synchronized (map) {
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        View view = (View) ((WeakReference) entry.getValue()).get();
                        if (view != null) {
                            map2.put((String) entry.getKey(), view);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return map2;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzA(zzbig zzbigVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf A[Catch: RemoteException -> 0x002b, JSONException -> 0x0047, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0047, blocks: (B:49:0x00b4, B:50:0x00c9, B:52:0x00cf), top: B:73:0x00b4 }] */
    @Override // com.google.android.gms.internal.ads.zzdjb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzB(android.view.View r9, @androidx.annotation.Nullable java.util.Map r10, @androidx.annotation.Nullable java.util.Map r11, android.view.View.OnTouchListener r12, android.view.View.OnClickListener r13) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdkw.zzB(android.view.View, java.util.Map, java.util.Map, android.view.View$OnTouchListener, android.view.View$OnClickListener):void");
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzC(View view, @Nullable Map map) {
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(view);
            zzbqf zzbqfVar = this.zza;
            if (zzbqfVar != null) {
                zzbqfVar.zzz(iObjectWrapperWrap);
                return;
            }
            zzbqb zzbqbVar = this.zzm;
            if (zzbqbVar != null) {
                zzbqbVar.zzw(iObjectWrapperWrap);
                return;
            }
            zzbqc zzbqcVar = this.zzn;
            if (zzbqcVar != null) {
                zzbqcVar.zzu(iObjectWrapperWrap);
            }
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call untrackView", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final boolean zzD() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final boolean zzE() {
        return this.zzg.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final boolean zzF(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdax
    public final void zzdp() {
    }

    @Override // com.google.android.gms.internal.ads.zzdax
    public final void zzdq() {
        try {
            zzbqf zzbqfVar = this.zza;
            if (zzbqfVar == null || !zzbqfVar.zzB()) {
                return;
            }
            zzfca zzfcaVar = this.zzg;
            if (zzfcaVar.zze != 4 && !zzfcaVar.zzaC) {
                return;
            }
            zzbqfVar.zzx();
            this.zzb.zza();
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to report impression from an adapter", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    @Nullable
    public final JSONObject zzf(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    @Nullable
    public final JSONObject zzg(View view, Map map, Map map2, @Nullable ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzi() {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzj() {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzk() {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzl(@Nullable com.google.android.gms.ads.internal.client.zzdj zzdjVar) {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzm(View view, @Nullable View view2, @Nullable Map map, @Nullable Map map2, boolean z3, @Nullable ImageView.ScaleType scaleType) {
        if (this.zzk && this.zzg.zzL) {
            return;
        }
        zzc(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzn(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzo(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzq(View view, View view2, Map map, Map map2, boolean z3, @Nullable ImageView.ScaleType scaleType, int i7) {
        if (!this.zzk) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.zzg.zzL) {
            zzc(view2);
        } else {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzr(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzs() {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzt(@Nullable View view, @Nullable Map map, @Nullable Map map2, @Nullable ImageView.ScaleType scaleType) {
        try {
            if (!this.zzj) {
                this.zzj = com.google.android.gms.ads.internal.zzv.zzu().zzn(this.zzf, this.zzh.afmaVersion, this.zzg.zzC.toString(), this.zzi.zzf);
            }
            if (this.zzl) {
                zzbqf zzbqfVar = this.zza;
                if (zzbqfVar == null) {
                    zzbqb zzbqbVar = this.zzm;
                    if (zzbqbVar != null && !zzbqbVar.zzy()) {
                        zzbqbVar.zzt();
                        this.zzb.zza();
                        return;
                    }
                    zzbqc zzbqcVar = this.zzn;
                    if (zzbqcVar == null || zzbqcVar.zzw()) {
                        return;
                    }
                    zzbqcVar.zzr();
                    this.zzb.zza();
                    return;
                }
                zzfca zzfcaVar = this.zzg;
                if (zzfcaVar.zzaC) {
                    if (zzbqfVar.zzB()) {
                        return;
                    }
                    zzbqfVar.zzx();
                    this.zzb.zza();
                    return;
                }
                if (zzbqfVar.zzB() && zzfcaVar.zze == 4) {
                    this.zzc.zza();
                } else {
                    zzbqfVar.zzx();
                    this.zzb.zza();
                }
            }
        } catch (RemoteException e2) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to call recordImpression", e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzu() {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzv(View view, MotionEvent motionEvent, @Nullable View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzw(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzx(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzy() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdjb
    public final void zzz(com.google.android.gms.ads.internal.client.zzdf zzdfVar) {
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Mute This Ad is not supported for 3rd party ads");
    }
}
