package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdon extends zzcra {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdgn zze;
    private final zzddh zzf;
    private final zzcwl zzg;
    private final zzcxs zzh;
    private final zzcrv zzi;
    private final zzbws zzj;
    private final zzfot zzk;
    private final zzfcp zzl;
    private boolean zzm;

    public zzdon(zzcqz zzcqzVar, Context context, @Nullable zzcfg zzcfgVar, zzdgn zzdgnVar, zzddh zzddhVar, zzcwl zzcwlVar, zzcxs zzcxsVar, zzcrv zzcrvVar, zzfca zzfcaVar, zzfot zzfotVar, zzfcp zzfcpVar) {
        super(zzcqzVar);
        this.zzm = false;
        this.zzc = context;
        this.zze = zzdgnVar;
        this.zzd = new WeakReference(zzcfgVar);
        this.zzf = zzddhVar;
        this.zzg = zzcwlVar;
        this.zzh = zzcxsVar;
        this.zzi = zzcrvVar;
        this.zzk = zzfotVar;
        zzbwo zzbwoVar = zzfcaVar.zzl;
        this.zzj = new zzbxm(zzbwoVar != null ? zzbwoVar.zza : "", zzbwoVar != null ? zzbwoVar.zzb : 1);
        this.zzl = zzfcpVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcfg zzcfgVar = (zzcfg) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgU)).booleanValue()) {
                if (!this.zzm && zzcfgVar != null) {
                    zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdom
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzcfgVar.destroy();
                        }
                    });
                }
            } else if (zzcfgVar != null) {
                zzcfgVar.destroy();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public final Bundle zza() {
        return this.zzh.zzb();
    }

    public final zzbws zzc() {
        return this.zzj;
    }

    public final zzfcp zzd() {
        return this.zzl;
    }

    public final boolean zze() {
        return this.zzi.zzg();
    }

    public final boolean zzf() {
        return this.zzm;
    }

    public final boolean zzg() {
        zzcfg zzcfgVar = (zzcfg) this.zzd.get();
        return (zzcfgVar == null || zzcfgVar.zzaG()) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zzh(boolean z3, @Nullable Activity activity) {
        com.google.android.gms.ads.internal.zzv.zzr();
        zzdgn zzdgnVar = this.zze;
        if (!com.google.android.gms.ads.internal.util.zzs.zzO(zzdgnVar.zza())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaQ)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                if (com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc)) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzg.zzd();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaR)).booleanValue()) {
                        this.zzk.zza(this.zza.zzb.zzb.zzb);
                    }
                    return false;
                }
            }
        }
        if (this.zzm) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("The rewarded ad have been showed.");
            this.zzg.zzc(zzfdx.zzd(10, null, null));
            return false;
        }
        this.zzm = true;
        zzddh zzddhVar = this.zzf;
        zzddhVar.zzb();
        Context context = activity;
        if (activity == null) {
            context = this.zzc;
        }
        try {
            zzdgnVar.zzb(z3, context, this.zzg);
            zzddhVar.zza();
            return true;
        } catch (zzdgm e2) {
            this.zzg.zze(e2);
            return false;
        }
    }
}
