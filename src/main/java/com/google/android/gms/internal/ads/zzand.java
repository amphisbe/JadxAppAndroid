package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzand {
    private final zzafb zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    public zzand(zzafb zzafbVar) {
        this.zza = zzafbVar;
    }

    public final void zza(byte[] bArr, int i7, int i9) {
        if (this.zzc) {
            int i10 = this.zzf;
            int i11 = (i7 + 1) - i10;
            if (i11 >= i9) {
                this.zzf = (i9 - i7) + i10;
            } else {
                this.zzd = ((bArr[i11] & 192) >> 6) == 0;
                this.zzc = false;
            }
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
    public final void zzb(long j, int i7, boolean z3) {
        zzdd.zzf(this.zzh != -9223372036854775807L);
        if (this.zze == 182 && z3 && this.zzb) {
            this.zza.zzt(this.zzh, this.zzd ? 1 : 0, (int) (j - this.zzg), i7, null);
        }
        if (this.zze != 179) {
            this.zzg = j;
        }
    }

    public final void zzc(int i7, long j) {
        boolean z3;
        this.zze = i7;
        this.zzd = false;
        if (i7 == 182) {
            z3 = true;
        } else if (i7 == 179) {
            i7 = 179;
            z3 = true;
        } else {
            z3 = false;
        }
        this.zzb = z3;
        this.zzc = i7 == 182;
        this.zzf = 0;
        this.zzh = j;
    }

    public final void zzd() {
        this.zzb = false;
        this.zzc = false;
        this.zzd = false;
        this.zze = -1;
    }
}
