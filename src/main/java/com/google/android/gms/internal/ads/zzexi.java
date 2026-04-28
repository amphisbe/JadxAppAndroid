package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzexi implements zzelo {
    protected final zzche zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzexy zzd;
    private final zzezr zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfhx zzh;
    private final zzfcu zzi;
    private j6.c zzj;

    public zzexi(Context context, Executor executor, zzche zzcheVar, zzezr zzezrVar, zzexy zzexyVar, zzfcu zzfcuVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcheVar;
        this.zze = zzezrVar;
        this.zzd = zzexyVar;
        this.zzi = zzfcuVar;
        this.zzf = versionInfoParcel;
        this.zzg = new FrameLayout(context);
        this.zzh = zzcheVar.zzy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzcvd zzm(zzezp zzezpVar) {
        zzexg zzexgVar = (zzexg) zzezpVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziB)).booleanValue()) {
            zzcop zzcopVar = new zzcop(this.zzg);
            zzcvf zzcvfVar = new zzcvf();
            zzcvfVar.zzf(this.zzb);
            zzcvfVar.zzk(zzexgVar.zza);
            zzcvh zzcvhVarZzl = zzcvfVar.zzl();
            zzdbu zzdbuVar = new zzdbu();
            zzexy zzexyVar = this.zzd;
            Executor executor = this.zzc;
            zzdbuVar.zzc(zzexyVar, executor);
            zzdbuVar.zzl(zzexyVar, executor);
            return zze(zzcopVar, zzcvhVarZzl, zzdbuVar.zzn());
        }
        zzexy zzexyVarZzi = zzexy.zzi(this.zzd);
        zzdbu zzdbuVar2 = new zzdbu();
        Executor executor2 = this.zzc;
        zzdbuVar2.zzb(zzexyVarZzi, executor2);
        zzdbuVar2.zzg(zzexyVarZzi, executor2);
        zzdbuVar2.zzh(zzexyVarZzi, executor2);
        zzdbuVar2.zzi(zzexyVarZzi, executor2);
        zzdbuVar2.zzc(zzexyVarZzi, executor2);
        zzdbuVar2.zzl(zzexyVarZzi, executor2);
        zzdbuVar2.zzm(zzexyVarZzi);
        zzcop zzcopVar2 = new zzcop(this.zzg);
        zzcvf zzcvfVar2 = new zzcvf();
        zzcvfVar2.zzf(this.zzb);
        zzcvfVar2.zzk(zzexgVar.zza);
        return zze(zzcopVar2, zzcvfVar2.zzl(), zzdbuVar2.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzelo
    public final boolean zza() {
        j6.c cVar = this.zzj;
        return (cVar == null || cVar.isDone()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // com.google.android.gms.internal.ads.zzelo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzm r10, java.lang.String r11, com.google.android.gms.internal.ads.zzelm r12, com.google.android.gms.internal.ads.zzeln r13) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzexi.zzb(com.google.android.gms.ads.internal.client.zzm, java.lang.String, com.google.android.gms.internal.ads.zzelm, com.google.android.gms.internal.ads.zzeln):boolean");
    }

    public abstract zzcvd zze(zzcop zzcopVar, zzcvh zzcvhVar, zzdbw zzdbwVar);

    public final void zzl(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzi.zzv(zzxVar);
    }
}
