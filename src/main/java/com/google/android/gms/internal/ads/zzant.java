package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.impl.N;

/* JADX INFO: loaded from: classes2.dex */
public final class zzant implements zzaoo {
    private final zzamz zza;
    private final zzem zzb = new zzem(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzeu zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzant(zzamz zzamzVar) {
        this.zza = zzamzVar;
    }

    private final void zze(int i7) {
        this.zzc = i7;
        this.zzd = 0;
    }

    private final boolean zzf(zzen zzenVar, @Nullable byte[] bArr, int i7) {
        int iMin = Math.min(zzenVar.zza(), i7 - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzenVar.zzM(iMin);
        } else {
            zzenVar.zzH(bArr, this.zzd, iMin);
        }
        int i9 = this.zzd + iMin;
        this.zzd = i9;
        return i9 == i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r9v11, types: [com.google.android.gms.internal.ads.zzem] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.google.android.gms.internal.ads.zzamz] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zza(zzen zzenVar, int i7) throws zzaz {
        int i9;
        int i10;
        ?? r22;
        int i11;
        zzen zzenVar2;
        int i12;
        int i13;
        long jZzb;
        zzen zzenVar3 = zzenVar;
        zzdd.zzb(this.zze);
        int i14 = -1;
        int i15 = 2;
        ?? r62 = 0;
        int i16 = 1;
        if ((i7 & 1) != 0) {
            int i17 = this.zzc;
            if (i17 != 0 && i17 != 1) {
                if (i17 != 2) {
                    int i18 = this.zzj;
                    if (i18 != -1) {
                        zzea.zzf("PesReader", "Unexpected start indicator: expected " + i18 + " more bytes");
                    }
                    this.zza.zzc(zzenVar.zzd() == 0);
                } else {
                    zzea.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zze(1);
        }
        int i19 = i7;
        while (zzenVar.zza() > 0) {
            int i20 = this.zzc;
            if (i20 == 0) {
                i9 = i19;
                i10 = i15;
                r22 = r62;
                i11 = i16;
                zzenVar2 = zzenVar3;
                zzenVar2.zzM(zzenVar.zza());
            } else if (i20 == i16) {
                i9 = i19;
                zzem zzemVar = this.zzb;
                zzenVar2 = zzenVar;
                if (zzf(zzenVar2, zzemVar.zza, 9)) {
                    r22 = 0;
                    zzemVar.zzl(0);
                    int iZzd = zzemVar.zzd(24);
                    i11 = 1;
                    if (iZzd != 1) {
                        N.r(iZzd, "Unexpected start code prefix: ", "PesReader");
                        this.zzj = -1;
                        i14 = -1;
                        i12 = 0;
                        i10 = 2;
                    } else {
                        zzemVar.zzn(8);
                        int iZzd2 = zzemVar.zzd(16);
                        zzemVar.zzn(5);
                        this.zzk = zzemVar.zzp();
                        i10 = 2;
                        zzemVar.zzn(2);
                        this.zzf = zzemVar.zzp();
                        this.zzg = zzemVar.zzp();
                        zzemVar.zzn(6);
                        int iZzd3 = zzemVar.zzd(8);
                        this.zzi = iZzd3;
                        i14 = -1;
                        if (iZzd2 == 0) {
                            this.zzj = -1;
                        } else {
                            int i21 = (iZzd2 - 3) - iZzd3;
                            this.zzj = i21;
                            if (i21 < 0) {
                                N.r(i21, "Found negative packet payload size: ", "PesReader");
                                this.zzj = -1;
                            }
                        }
                        i12 = 2;
                    }
                    zze(i12);
                } else {
                    r22 = 0;
                    i14 = -1;
                    i11 = 1;
                    i10 = 2;
                }
            } else if (i20 != i15) {
                int iZza = zzenVar.zza();
                int i22 = this.zzj;
                ?? r92 = i22 == i14 ? r62 : iZza - i22;
                if (r92 > 0) {
                    iZza -= r92;
                    zzenVar3.zzK(zzenVar.zzc() + iZza);
                }
                ?? r93 = this.zza;
                r93.zza(zzenVar3);
                int i23 = this.zzj;
                if (i23 != i14) {
                    int i24 = i23 - iZza;
                    this.zzj = i24;
                    if (i24 == 0) {
                        r93.zzc(r62);
                        zze(i16);
                    }
                }
                i9 = i19;
                i10 = i15;
                r22 = r62;
                i11 = i16;
                zzenVar2 = zzenVar3;
            } else {
                int iMin = Math.min(10, this.zzi);
                ?? r94 = this.zzb;
                if (zzf(zzenVar3, r94.zza, iMin) && zzf(zzenVar3, null, this.zzi)) {
                    r94.zzl(r62);
                    if (this.zzf) {
                        r94.zzn(4);
                        long jZzd = r94.zzd(3);
                        r94.zzn(i16);
                        int iZzd4 = r94.zzd(15) << 15;
                        r94.zzn(i16);
                        long jZzd2 = r94.zzd(15);
                        r94.zzn(i16);
                        if (this.zzh || !this.zzg) {
                            i13 = i19;
                        } else {
                            r94.zzn(4);
                            long jZzd3 = ((long) r94.zzd(3)) << 30;
                            r94.zzn(i16);
                            int iZzd5 = r94.zzd(15) << 15;
                            r94.zzn(i16);
                            i13 = i19;
                            long jZzd4 = r94.zzd(15);
                            r94.zzn(i16);
                            this.zze.zzb(jZzd4 | ((long) iZzd5) | jZzd3);
                            this.zzh = true;
                        }
                        jZzb = this.zze.zzb((jZzd << 30) | ((long) iZzd4) | jZzd2);
                    } else {
                        i13 = i19;
                        jZzb = -9223372036854775807L;
                    }
                    int i25 = i13 | (true != this.zzk ? 0 : 4);
                    this.zza.zzd(jZzb, i25);
                    zze(3);
                    zzenVar3 = zzenVar;
                    i19 = i25;
                    i14 = -1;
                    i15 = 2;
                    r62 = 0;
                    i16 = 1;
                } else {
                    i9 = i19;
                    i10 = i15;
                    r22 = r62;
                    i11 = i16;
                    zzenVar2 = zzenVar;
                }
            }
            zzenVar3 = zzenVar2;
            i16 = i11;
            i15 = i10;
            r62 = r22;
            i19 = i9;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zzb(zzeu zzeuVar, zzady zzadyVar, zzaon zzaonVar) {
        this.zze = zzeuVar;
        this.zza.zzb(zzadyVar, zzaonVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }

    public final boolean zzd(boolean z3) {
        return this.zzc == 3 && this.zzj == -1;
    }
}
