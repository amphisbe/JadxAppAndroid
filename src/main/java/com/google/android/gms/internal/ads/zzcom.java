package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcom extends zzcra {

    @Nullable
    private final zzcfg zzc;
    private final int zzd;
    private final Context zze;
    private final zzcoa zzf;
    private final zzdgn zzg;
    private final zzddh zzh;
    private final zzcwl zzi;
    private final boolean zzj;
    private final zzbzw zzk;
    private boolean zzl;

    public zzcom(zzcqz zzcqzVar, Context context, @Nullable zzcfg zzcfgVar, int i7, zzcoa zzcoaVar, zzdgn zzdgnVar, zzddh zzddhVar, zzcwl zzcwlVar, zzbzw zzbzwVar) {
        super(zzcqzVar);
        this.zzl = false;
        this.zzc = zzcfgVar;
        this.zze = context;
        this.zzd = i7;
        this.zzf = zzcoaVar;
        this.zzg = zzdgnVar;
        this.zzh = zzddhVar;
        this.zzi = zzcwlVar;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfK)).booleanValue();
        this.zzk = zzbzwVar;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcra
    public final void zzb() {
        super.zzb();
        zzcfg zzcfgVar = this.zzc;
        if (zzcfgVar != null) {
            zzcfgVar.destroy();
        }
    }

    public final void zzc(zzbaq zzbaqVar) {
        zzcfg zzcfgVar = this.zzc;
        if (zzcfgVar != null) {
            zzcfgVar.zzak(zzbaqVar);
        }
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
    public final void zzd(Activity activity, zzbbd zzbbdVar, boolean z3) throws RemoteException {
        zzcfg zzcfgVar;
        zzfca zzfcaVarZzD;
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        boolean z7 = this.zzj;
        if (z7) {
            this.zzh.zzb();
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        zzdgn zzdgnVar = this.zzg;
        if (!com.google.android.gms.ads.internal.util.zzs.zzO(zzdgnVar.zza())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaQ)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                if (com.google.android.gms.ads.internal.util.zzs.zzH(context)) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzi.zzd();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaR)).booleanValue()) {
                        new zzfot(context.getApplicationContext(), com.google.android.gms.ads.internal.zzv.zzv().zzb()).zza(this.zza.zzb.zzb.zzb);
                        return;
                    }
                    return;
                }
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmp)).booleanValue() && (zzcfgVar = this.zzc) != null && (zzfcaVarZzD = zzcfgVar.zzD()) != null && zzfcaVarZzD.zzar && zzfcaVarZzD.zzas != this.zzk.zzb()) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("The app open consent form has been shown.");
            this.zzi.zzc(zzfdx.zzd(12, "The consent form has already been shown.", null));
            return;
        }
        if (this.zzl) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("App open interstitial ad is already visible.");
            this.zzi.zzc(zzfdx.zzd(10, null, null));
        }
        if (this.zzl) {
            return;
        }
        try {
            zzdgnVar.zzb(z3, context, this.zzi);
            if (z7) {
                this.zzh.zza();
            }
            this.zzl = true;
        } catch (zzdgm e2) {
            this.zzi.zze(e2);
        }
    }

    public final void zze(long j, int i7) {
        this.zzf.zza(j, i7);
    }
}
