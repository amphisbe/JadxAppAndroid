package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
final class zzanf {
    private final zzafb zza;
    private final SparseArray zzb = new SparseArray();
    private final SparseArray zzc = new SparseArray();
    private final byte[] zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private boolean zzl;

    public zzanf(zzafb zzafbVar, boolean z3, boolean z7) {
        this.zza = zzafbVar;
        byte[] bArr = new byte[128];
        this.zzd = bArr;
        new zzfw(bArr, 0, 0);
        this.zzh = false;
    }

    public final void zza(zzft zzftVar) {
        this.zzc.append(zzftVar.zza, zzftVar);
    }

    public final void zzb(zzfu zzfuVar) {
        this.zzb.append(zzfuVar.zzd, zzfuVar);
    }

    public final void zzc() {
        this.zzh = false;
    }

    public final void zzd(long j, int i7, long j9, boolean z3) {
        this.zze = i7;
        this.zzg = j9;
        this.zzf = j;
        this.zzl = z3;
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
    public final boolean zze(long j, int i7, boolean z3) {
        boolean z7 = false;
        if (this.zze == 9) {
            if (z3 && this.zzh) {
                long j9 = this.zzf;
                int i9 = i7 + ((int) (j - j9));
                long j10 = this.zzj;
                if (j10 != -9223372036854775807L) {
                    long j11 = this.zzi;
                    if (j9 != j11) {
                        this.zza.zzt(j10, this.zzk ? 1 : 0, (int) (j9 - j11), i9, null);
                    }
                }
            }
            this.zzi = this.zzf;
            this.zzj = this.zzg;
            this.zzk = false;
            this.zzh = true;
        }
        boolean z10 = this.zzl;
        boolean z11 = this.zzk;
        int i10 = this.zze;
        if (i10 == 5 || (z10 && i10 == 1)) {
            z7 = true;
        }
        boolean z12 = z11 | z7;
        this.zzk = z12;
        this.zze = 24;
        return z12;
    }
}
