package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfb extends zzcra {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzddh zze;
    private final zzdgn zzf;
    private final zzcrv zzg;
    private final zzfot zzh;
    private final zzcwl zzi;
    private final zzbzw zzj;
    private boolean zzk;

    public zzdfb(zzcqz zzcqzVar, Context context, zzcfg zzcfgVar, zzddh zzddhVar, zzdgn zzdgnVar, zzcrv zzcrvVar, zzfot zzfotVar, zzcwl zzcwlVar, zzbzw zzbzwVar) {
        super(zzcqzVar);
        this.zzk = false;
        this.zzc = context;
        this.zzd = new WeakReference(zzcfgVar);
        this.zze = zzddhVar;
        this.zzf = zzdgnVar;
        this.zzg = zzcrvVar;
        this.zzh = zzfotVar;
        this.zzi = zzcwlVar;
        this.zzj = zzbzwVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcfg zzcfgVar = (zzcfg) this.zzd.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgU)).booleanValue()) {
                if (!this.zzk && zzcfgVar != null) {
                    zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdfa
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

    public final boolean zza() {
        return this.zzg.zzg();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005f  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(boolean r7, android.app.Activity r8) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdfb.zzc(boolean, android.app.Activity):boolean");
    }
}
