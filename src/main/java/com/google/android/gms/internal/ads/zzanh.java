package com.google.android.gms.internal.ads;

import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzanh {
    private final zzafb zza;
    private long zzb;
    private boolean zzc;
    private int zzd;
    private long zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private long zzk;
    private long zzl;
    private boolean zzm;

    public zzanh(zzafb zzafbVar) {
        this.zza = zzafbVar;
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
    private final void zze(int i7) {
        long j = this.zzl;
        if (j != -9223372036854775807L) {
            long j9 = this.zzb;
            long j10 = this.zzk;
            if (j9 == j10) {
                return;
            }
            this.zza.zzt(j, this.zzm ? 1 : 0, (int) (j9 - j10), i7, null);
        }
    }

    public final void zza(long j, int i7, boolean z3) {
        if (this.zzj && this.zzg) {
            this.zzm = this.zzc;
            this.zzj = false;
        } else if (this.zzh || this.zzg) {
            if (z3 && this.zzi) {
                zze(i7 + ((int) (j - this.zzb)));
            }
            this.zzk = this.zzb;
            this.zzl = this.zze;
            this.zzm = this.zzc;
            this.zzi = true;
        }
    }

    public final void zzb(byte[] bArr, int i7, int i9) {
        if (this.zzf) {
            int i10 = this.zzd;
            int i11 = (i7 + 2) - i10;
            if (i11 >= i9) {
                this.zzd = (i9 - i7) + i10;
            } else {
                this.zzg = (bArr[i11] & ByteCompanionObject.MIN_VALUE) != 0;
                this.zzf = false;
            }
        }
    }

    public final void zzc() {
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzi = false;
        this.zzj = false;
    }

    public final void zzd(long j, int i7, int i9, long j9, boolean z3) {
        this.zzg = false;
        this.zzh = false;
        this.zze = j9;
        this.zzd = 0;
        this.zzb = j;
        if (i9 >= 32 && i9 != 40) {
            if (this.zzi && !this.zzj) {
                if (z3) {
                    zze(i7);
                }
                this.zzi = false;
            }
            if (i9 <= 35 || i9 == 39) {
                this.zzh = !this.zzj;
                this.zzj = true;
            }
        }
        boolean z7 = i9 >= 16 && i9 <= 21;
        this.zzc = z7;
        this.zzf = z7 || i9 <= 9;
    }
}
