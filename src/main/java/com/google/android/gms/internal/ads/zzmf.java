package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmf {
    private final zzma zza;
    private final int zzb;

    @Nullable
    private final zzma zzc;
    private int zzd = 0;
    private boolean zze = false;
    private boolean zzf = false;

    public zzmf(zzma zzmaVar, @Nullable zzma zzmaVar2, int i7) {
        this.zza = zzmaVar;
        this.zzb = i7;
        this.zzc = zzmaVar2;
    }

    private final int zzM(@Nullable zzma zzmaVar, zzlc zzlcVar, zzze zzzeVar, zzil zzilVar) throws zzin {
        if (zzmaVar != null && zzU(zzmaVar)) {
            zzma zzmaVar2 = this.zza;
            boolean z3 = zzmaVar != zzmaVar2;
            if ((zzmaVar != zzmaVar2 || !zzT()) && (zzmaVar != this.zzc || !zzV())) {
                zzwz zzwzVarZzq = zzmaVar.zzq();
                zzwz[] zzwzVarArr = zzlcVar.zzc;
                int i7 = this.zzb;
                zzwz zzwzVar = zzwzVarArr[i7];
                boolean zZzb = zzzeVar.zzb(i7);
                if (zZzb && zzwzVarZzq == zzwzVar) {
                    return 1;
                }
                if (!zzmaVar.zzS()) {
                    zzz[] zzzVarArrZzW = zzW(zzzeVar.zzc[i7]);
                    zzwz zzwzVar2 = zzwzVarArr[i7];
                    zzwzVar2.getClass();
                    zzmaVar.zzI(zzzVarArrZzW, zzwzVar2, zzlcVar.zzf(), zzlcVar.zze(), zzlcVar.zzg.zza);
                    return 3;
                }
                if (!zzmaVar.zzX()) {
                    return 0;
                }
                zzO(zzmaVar, zzilVar);
                if (!zZzb || zzI()) {
                    zzQ(!z3);
                }
                return 1;
            }
        }
        return 1;
    }

    @Nullable
    private final zzma zzN(@Nullable zzlc zzlcVar) {
        if (zzlcVar != null) {
            int i7 = this.zzb;
            zzwz[] zzwzVarArr = zzlcVar.zzc;
            if (zzwzVarArr[i7] != null) {
                zzma zzmaVar = this.zza;
                zzwz zzwzVarZzq = zzmaVar.zzq();
                zzwz zzwzVar = zzwzVarArr[i7];
                if (zzwzVarZzq == zzwzVar) {
                    return zzmaVar;
                }
                zzma zzmaVar2 = this.zzc;
                if (zzmaVar2 != null && zzmaVar2.zzq() == zzwzVar) {
                    return zzmaVar2;
                }
            }
        }
        return null;
    }

    private final void zzO(zzma zzmaVar, zzil zzilVar) {
        boolean z3 = true;
        if (this.zza != zzmaVar && this.zzc != zzmaVar) {
            z3 = false;
        }
        zzdd.zzf(z3);
        if (zzU(zzmaVar)) {
            zzilVar.zzd(zzmaVar);
            zzX(zzmaVar);
            zzmaVar.zzs();
        }
    }

    private final void zzP(zzma zzmaVar, zzwz zzwzVar, zzil zzilVar, long j, boolean z3) throws zzin {
        if (zzU(zzmaVar)) {
            if (zzwzVar != zzmaVar.zzq()) {
                zzO(zzmaVar, zzilVar);
            } else if (z3) {
                zzmaVar.zzK(j);
            }
        }
    }

    private final void zzQ(boolean z3) {
        if (z3) {
            if (this.zze) {
                this.zza.zzJ();
                this.zze = false;
                return;
            }
            return;
        }
        if (this.zzf) {
            zzma zzmaVar = this.zzc;
            zzmaVar.getClass();
            zzmaVar.zzJ();
            this.zzf = false;
        }
    }

    private final void zzR(boolean z3) throws zzin {
        if (z3) {
            zzma zzmaVar = this.zzc;
            zzmaVar.getClass();
            zzmaVar.zzv(17, this.zza);
        } else {
            zzma zzmaVar2 = this.zza;
            zzma zzmaVar3 = this.zzc;
            zzmaVar3.getClass();
            zzmaVar2.zzv(17, zzmaVar3);
        }
    }

    private final boolean zzS(zzlc zzlcVar, @Nullable zzma zzmaVar) {
        if (zzmaVar == null) {
            return true;
        }
        zzwz[] zzwzVarArr = zzlcVar.zzc;
        int i7 = this.zzb;
        zzwz zzwzVar = zzwzVarArr[i7];
        if (zzmaVar.zzq() != null) {
            if (zzmaVar.zzq() == zzwzVar) {
                if (zzwzVar != null && !zzmaVar.zzR()) {
                    zzlcVar.zzg();
                    boolean z3 = zzlcVar.zzg.zzg;
                }
            }
            zzlc zzlcVarZzg = zzlcVar.zzg();
            return zzlcVarZzg != null && zzlcVarZzg.zzc[i7] == zzmaVar.zzq();
        }
        return true;
    }

    private final boolean zzT() {
        int i7 = this.zzd;
        return i7 == 2 || i7 == 4;
    }

    private static boolean zzU(zzma zzmaVar) {
        return zzmaVar.zzcU() != 0;
    }

    private final boolean zzV() {
        return this.zzd == 3;
    }

    private static zzz[] zzW(@Nullable zzyw zzywVar) {
        int iZzh = zzywVar != null ? zzywVar.zzh() : 0;
        zzz[] zzzVarArr = new zzz[iZzh];
        for (int i7 = 0; i7 < iZzh; i7++) {
            zzywVar.getClass();
            zzzVarArr[i7] = zzywVar.zza(i7);
        }
        return zzzVarArr;
    }

    private static final void zzX(zzma zzmaVar) {
        if (zzmaVar.zzcU() == 2) {
            zzmaVar.zzQ();
        }
    }

    private static final void zzY(zzma zzmaVar, long j) {
        zzmaVar.zzL();
        if (zzmaVar instanceof zzxo) {
            throw null;
        }
    }

    public final void zzA() throws zzin {
        zzma zzmaVar = this.zza;
        if (zzmaVar.zzcU() == 1 && this.zzd != 4) {
            zzmaVar.zzP();
            return;
        }
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 == null || zzmaVar2.zzcU() != 1 || this.zzd == 3) {
            return;
        }
        zzmaVar2.zzP();
    }

    public final void zzB() {
        int i7;
        zzdd.zzf(!zzI());
        if (zzU(this.zza)) {
            i7 = 3;
        } else {
            zzma zzmaVar = this.zzc;
            i7 = (zzmaVar == null || !zzU(zzmaVar)) ? 2 : 4;
        }
        this.zzd = i7;
    }

    public final void zzC() {
        zzma zzmaVar = this.zza;
        if (zzU(zzmaVar)) {
            zzX(zzmaVar);
        }
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 == null || !zzU(zzmaVar2)) {
            return;
        }
        zzX(zzmaVar2);
    }

    public final boolean zzD(zzlc zzlcVar) {
        zzma zzmaVarZzN = zzN(zzlcVar);
        return zzmaVarZzN == null || zzmaVarZzN.zzR() || zzmaVarZzN.zzY() || zzmaVarZzN.zzX();
    }

    public final boolean zzE(zzlc zzlcVar) {
        return zzS(zzlcVar, this.zza) && zzS(zzlcVar, this.zzc);
    }

    public final boolean zzF(zzlc zzlcVar) {
        zzma zzmaVarZzN = zzN(zzlcVar);
        zzmaVarZzN.getClass();
        return zzmaVarZzN.zzR();
    }

    public final boolean zzG() {
        return this.zzc != null;
    }

    public final boolean zzH() {
        zzma zzmaVar = this.zza;
        boolean zZzX = zzU(zzmaVar) ? zzmaVar.zzX() : true;
        zzma zzmaVar2 = this.zzc;
        return (zzmaVar2 == null || !zzU(zzmaVar2)) ? zZzX : zZzX & zzmaVar2.zzX();
    }

    public final boolean zzI() {
        return zzT() || zzV();
    }

    public final boolean zzJ(zzlc zzlcVar) {
        return (zzT() && zzN(zzlcVar) == this.zza) || (zzV() && zzN(zzlcVar) == this.zzc);
    }

    public final boolean zzK(@Nullable zzlc zzlcVar) {
        return zzN(zzlcVar) != null;
    }

    public final boolean zzL() {
        int i7 = this.zzd;
        if (i7 == 0 || i7 == 2 || i7 == 4) {
            return zzU(this.zza);
        }
        zzma zzmaVar = this.zzc;
        zzmaVar.getClass();
        return zzU(zzmaVar);
    }

    public final int zza() {
        zzma zzmaVar = this.zzc;
        boolean zZzU = zzU(this.zza);
        int i7 = 0;
        if (zzmaVar != null && zzU(zzmaVar)) {
            i7 = 1;
        }
        return (zZzU ? 1 : 0) + i7;
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final int zzc(zzlc zzlcVar, zzze zzzeVar, zzil zzilVar) throws zzin {
        int iZzM = zzM(this.zza, zzlcVar, zzzeVar, zzilVar);
        return iZzM == 1 ? zzM(this.zzc, zzlcVar, zzzeVar, zzilVar) : iZzM;
    }

    public final long zzd(long j, long j9) {
        zzma zzmaVar = this.zza;
        long jZzf = zzU(zzmaVar) ? zzmaVar.zzf(j, j9) : Long.MAX_VALUE;
        zzma zzmaVar2 = this.zzc;
        return (zzmaVar2 == null || !zzU(zzmaVar2)) ? jZzf : Math.min(jZzf, zzmaVar2.zzf(j, j9));
    }

    public final long zze(@Nullable zzlc zzlcVar) {
        zzma zzmaVarZzN = zzN(zzlcVar);
        Objects.requireNonNull(zzmaVarZzN);
        return zzmaVarZzN.zzh();
    }

    public final void zzf(zzil zzilVar) throws zzin {
        zzO(this.zza, zzilVar);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            boolean z3 = zzU(zzmaVar) && this.zzd != 3;
            zzO(zzmaVar, zzilVar);
            zzQ(false);
            if (z3) {
                zzR(true);
            }
        }
        this.zzd = 0;
    }

    public final void zzg(zzil zzilVar) {
        boolean z3;
        zzma zzmaVar;
        if (zzI()) {
            int i7 = this.zzd;
            if (i7 == 4) {
                z3 = true;
            } else if (i7 == 2) {
                i7 = 2;
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                zzmaVar = this.zza;
            } else {
                zzmaVar = this.zzc;
                zzmaVar.getClass();
            }
            zzO(zzmaVar, zzilVar);
            zzQ(z3);
            this.zzd = i7 == 4 ? 1 : 0;
        }
    }

    public final void zzh(zzme zzmeVar, zzyw zzywVar, zzwz zzwzVar, long j, boolean z3, boolean z7, long j9, long j10, zzvh zzvhVar, zzil zzilVar) throws zzin {
        zzz[] zzzVarArrZzW = zzW(zzywVar);
        int i7 = this.zzd;
        if (i7 == 0 || i7 == 2 || i7 == 4) {
            this.zze = true;
            zzma zzmaVar = this.zza;
            zzmaVar.zzt(zzmeVar, zzzVarArrZzW, zzwzVar, j, z3, z7, j9, j10, zzvhVar);
            zzilVar.zze(zzmaVar);
            return;
        }
        this.zzf = true;
        zzma zzmaVar2 = this.zzc;
        zzmaVar2.getClass();
        zzmaVar2.zzt(zzmeVar, zzzVarArrZzW, zzwzVar, j, z3, z7, j9, j10, zzvhVar);
        zzilVar.zze(zzmaVar2);
    }

    public final void zzi() {
        zzma zzmaVar = this.zza;
        if (zzU(zzmaVar)) {
            zzmaVar.zzu();
            return;
        }
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 == null || !zzU(zzmaVar2)) {
            return;
        }
        zzmaVar2.zzu();
    }

    public final void zzj(int i7, @Nullable Object obj, zzlc zzlcVar) throws zzin {
        zzma zzmaVarZzN = zzN(zzlcVar);
        zzmaVarZzN.getClass();
        zzmaVarZzN.zzv(11, obj);
    }

    public final void zzk(zzwz zzwzVar, zzil zzilVar, long j, boolean z3) throws zzin {
        zzP(this.zza, zzwzVar, zzilVar, j, z3);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzP(zzmaVar, zzwzVar, zzilVar, j, z3);
        }
    }

    public final void zzl() throws zzin {
        int i7 = this.zzd;
        if (i7 == 3 || i7 == 4) {
            zzR(i7 == 4);
            this.zzd = this.zzd != 4 ? 1 : 0;
        } else if (i7 == 2) {
            this.zzd = 0;
        }
    }

    public final void zzm(zzze zzzeVar, zzze zzzeVar2, long j) {
        int i7;
        int i9 = this.zzb;
        boolean zZzb = zzzeVar.zzb(i9);
        boolean zZzb2 = zzzeVar2.zzb(i9);
        zzma zzmaVar = this.zzc;
        if (zzmaVar == null || (i7 = this.zzd) == 3 || (i7 == 0 && zzU(this.zza))) {
            zzmaVar = this.zza;
        }
        if (!zZzb || zzmaVar.zzS()) {
            return;
        }
        zzb();
        zzme zzmeVar = zzzeVar.zzb[i9];
        zzme zzmeVar2 = zzzeVar2.zzb[i9];
        if (zZzb2 && Objects.equals(zzmeVar2, zzmeVar) && !zzI()) {
            return;
        }
        zzY(zzmaVar, j);
    }

    public final void zzn(zzlc zzlcVar) throws IOException {
        zzma zzmaVarZzN = zzN(zzlcVar);
        zzmaVarZzN.getClass();
        zzmaVarZzN.zzx();
    }

    public final void zzo() {
        this.zza.zzH();
        this.zze = false;
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzmaVar.zzH();
            this.zzf = false;
        }
    }

    public final void zzp(long j, long j9) throws zzin {
        zzma zzmaVar = this.zza;
        if (zzU(zzmaVar)) {
            zzmaVar.zzW(j, j9);
        }
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 == null || !zzU(zzmaVar2)) {
            return;
        }
        zzmaVar2.zzW(j, j9);
    }

    public final void zzq() {
        if (!zzU(this.zza)) {
            zzQ(true);
        }
        zzma zzmaVar = this.zzc;
        if (zzmaVar == null || zzU(zzmaVar)) {
            return;
        }
        zzQ(false);
    }

    public final void zzr(zzlc zzlcVar, long j) throws zzin {
        zzma zzmaVarZzN = zzN(zzlcVar);
        if (zzmaVarZzN != null) {
            zzmaVarZzN.zzK(j);
        }
    }

    public final void zzs(long j) {
        int i7;
        zzma zzmaVar = this.zza;
        if (zzU(zzmaVar) && (i7 = this.zzd) != 4 && i7 != 2) {
            zzY(zzmaVar, j);
        }
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 == null || !zzU(zzmaVar2) || this.zzd == 3) {
            return;
        }
        zzY(zzmaVar2, j);
    }

    public final void zzt(zzlc zzlcVar, long j) {
        zzma zzmaVarZzN = zzN(zzlcVar);
        zzmaVarZzN.getClass();
        zzY(zzmaVarZzN, j);
    }

    public final void zzu(float f5, float f10) throws zzin {
        this.zza.zzN(f5, f10);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzmaVar.zzN(f5, f10);
        }
    }

    public final void zzv(@Nullable zzmh zzmhVar) throws zzin {
        this.zza.zzv(18, zzmhVar);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzmaVar.zzv(18, zzmhVar);
        }
    }

    public final void zzw(zzbl zzblVar) {
        this.zza.zzO(zzblVar);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzmaVar.zzO(zzblVar);
        }
    }

    public final void zzx(zzabp zzabpVar) throws zzin {
        if (zzb() != 2) {
            return;
        }
        this.zza.zzv(7, zzabpVar);
        zzma zzmaVar = this.zzc;
        if (zzmaVar != null) {
            zzmaVar.zzv(7, zzabpVar);
        }
    }

    public final void zzy(@Nullable Object obj) throws zzin {
        if (zzb() != 2) {
            return;
        }
        int i7 = this.zzd;
        if (i7 != 4 && i7 != 1) {
            this.zza.zzv(1, obj);
            return;
        }
        zzma zzmaVar = this.zzc;
        zzmaVar.getClass();
        zzmaVar.zzv(1, obj);
    }

    public final void zzz(float f5) throws zzin {
        if (zzb() != 1) {
            return;
        }
        zzma zzmaVar = this.zza;
        Float fValueOf = Float.valueOf(f5);
        zzmaVar.zzv(2, fValueOf);
        zzma zzmaVar2 = this.zzc;
        if (zzmaVar2 != null) {
            zzmaVar2.zzv(2, fValueOf);
        }
    }
}
