package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzlc {
    public final zzvf zza;
    public final Object zzb;
    public final zzwz[] zzc;
    public boolean zzd;
    public boolean zze;
    public boolean zzf;
    public zzld zzg;
    public boolean zzh;
    private final boolean[] zzi;
    private final zzmd[] zzj;
    private final zzzd zzk;
    private final zzlr zzl;

    @Nullable
    private zzlc zzm;
    private zzxk zzn;
    private zzze zzo;
    private long zzp;

    public zzlc(zzmd[] zzmdVarArr, long j, zzzd zzzdVar, zzzm zzzmVar, zzlr zzlrVar, zzld zzldVar, zzze zzzeVar, long j9) {
        this.zzj = zzmdVarArr;
        this.zzp = j;
        this.zzk = zzzdVar;
        this.zzl = zzlrVar;
        zzvh zzvhVar = zzldVar.zza;
        this.zzb = zzvhVar.zza;
        this.zzg = zzldVar;
        this.zzn = zzxk.zza;
        this.zzo = zzzeVar;
        this.zzc = new zzwz[2];
        this.zzi = new boolean[2];
        long j10 = zzldVar.zzb;
        long j11 = zzldVar.zzd;
        zzvf zzvfVarZzp = zzlrVar.zzp(zzvhVar, zzzmVar, j10);
        this.zza = j11 != -9223372036854775807L ? new zzul(zzvfVarZzp, true, 0L, j11) : zzvfVarZzp;
    }

    private final void zzu() {
        if (!zzw()) {
            return;
        }
        int i7 = 0;
        while (true) {
            zzze zzzeVar = this.zzo;
            if (i7 >= zzzeVar.zza) {
                return;
            }
            zzzeVar.zzb(i7);
            zzyw zzywVar = this.zzo.zzc[i7];
            i7++;
        }
    }

    private final void zzv() {
        if (!zzw()) {
            return;
        }
        int i7 = 0;
        while (true) {
            zzze zzzeVar = this.zzo;
            if (i7 >= zzzeVar.zza) {
                return;
            }
            zzzeVar.zzb(i7);
            zzyw zzywVar = this.zzo.zzc[i7];
            i7++;
        }
    }

    private final boolean zzw() {
        return this.zzm == null;
    }

    public final long zza(zzze zzzeVar, long j, boolean z3) {
        return zzb(zzzeVar, j, false, new boolean[2]);
    }

    public final long zzb(zzze zzzeVar, long j, boolean z3, boolean[] zArr) {
        zzmd[] zzmdVarArr;
        int i7 = 0;
        while (true) {
            boolean z7 = true;
            if (i7 >= zzzeVar.zza) {
                break;
            }
            boolean[] zArr2 = this.zzi;
            if (z3 || !zzzeVar.zza(this.zzo, i7)) {
                z7 = false;
            }
            zArr2[i7] = z7;
            i7++;
        }
        int i9 = 0;
        while (true) {
            zzmdVarArr = this.zzj;
            if (i9 >= 2) {
                break;
            }
            zzmdVarArr[i9].zzb();
            i9++;
        }
        zzu();
        this.zzo = zzzeVar;
        zzv();
        zzvf zzvfVar = this.zza;
        zzyw[] zzywVarArr = zzzeVar.zzc;
        boolean[] zArr3 = this.zzi;
        zzwz[] zzwzVarArr = this.zzc;
        long jZzf = zzvfVar.zzf(zzywVarArr, zArr3, zzwzVarArr, zArr, j);
        for (int i10 = 0; i10 < 2; i10++) {
            zzmdVarArr[i10].zzb();
        }
        this.zzf = false;
        for (int i11 = 0; i11 < 2; i11++) {
            if (zzwzVarArr[i11] != null) {
                zzdd.zzf(zzzeVar.zzb(i11));
                zzmdVarArr[i11].zzb();
                this.zzf = true;
            } else {
                zzdd.zzf(zzywVarArr[i11] == null);
            }
        }
        return jZzf;
    }

    public final long zzc() {
        if (!this.zze) {
            return this.zzg.zzb;
        }
        long jZzb = this.zzf ? this.zza.zzb() : Long.MIN_VALUE;
        return jZzb == Long.MIN_VALUE ? this.zzg.zze : jZzb;
    }

    public final long zzd() {
        if (this.zze) {
            return this.zza.zzc();
        }
        return 0L;
    }

    public final long zze() {
        return this.zzp;
    }

    public final long zzf() {
        return this.zzg.zzb + this.zzp;
    }

    @Nullable
    public final zzlc zzg() {
        return this.zzm;
    }

    public final zzxk zzh() {
        return this.zzn;
    }

    public final zzze zzi() {
        return this.zzo;
    }

    public final zzze zzj(float f5, zzbl zzblVar, boolean z3) throws zzin {
        zzxk zzxkVar = this.zzn;
        zzvh zzvhVar = this.zzg.zza;
        zzzd zzzdVar = this.zzk;
        zzmd[] zzmdVarArr = this.zzj;
        zzze zzzeVarZzo = zzzdVar.zzo(zzmdVarArr, zzxkVar, zzvhVar, zzblVar);
        for (int i7 = 0; i7 < zzzeVarZzo.zza; i7++) {
            if (zzzeVarZzo.zzb(i7)) {
                if (zzzeVarZzo.zzc[i7] == null) {
                    zzmdVarArr[i7].zzb();
                    z = false;
                }
                zzdd.zzf(z);
            } else {
                zzdd.zzf(zzzeVarZzo.zzc[i7] == null);
            }
        }
        for (zzyw zzywVar : zzzeVarZzo.zzc) {
        }
        return zzzeVarZzo;
    }

    public final void zzk(zzla zzlaVar) {
        zzdd.zzf(zzw());
        this.zza.zzo(zzlaVar);
    }

    public final void zzl(float f5, zzbl zzblVar, boolean z3) throws zzin {
        this.zze = true;
        this.zzn = this.zza.zzg();
        zzze zzzeVarZzj = zzj(f5, zzblVar, z3);
        zzld zzldVar = this.zzg;
        long jMax = zzldVar.zzb;
        long j = zzldVar.zze;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jZza = zza(zzzeVarZzj, jMax, false);
        long j9 = this.zzp;
        zzld zzldVar2 = this.zzg;
        this.zzp = (zzldVar2.zzb - jZza) + j9;
        this.zzg = zzldVar2.zzb(jZza);
    }

    public final void zzm(zzve zzveVar, long j) {
        this.zzd = true;
        this.zza.zzk(zzveVar, j);
    }

    public final void zzn(long j) {
        zzdd.zzf(zzw());
        if (this.zze) {
            this.zza.zzm(j - this.zzp);
        }
    }

    public final void zzo() {
        zzu();
        zzvf zzvfVar = this.zza;
        try {
            boolean z3 = zzvfVar instanceof zzul;
            zzlr zzlrVar = this.zzl;
            if (z3) {
                zzlrVar.zzi(((zzul) zzvfVar).zza);
            } else {
                zzlrVar.zzi(zzvfVar);
            }
        } catch (RuntimeException e2) {
            zzea.zzd("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    public final void zzp(@Nullable zzlc zzlcVar) {
        if (zzlcVar == this.zzm) {
            return;
        }
        zzu();
        this.zzm = zzlcVar;
        zzv();
    }

    public final void zzq(long j) {
        this.zzp = j;
    }

    public final void zzr() {
        zzvf zzvfVar = this.zza;
        if (zzvfVar instanceof zzul) {
            long j = this.zzg.zzd;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((zzul) zzvfVar).zzn(0L, j);
        }
    }

    public final boolean zzs() {
        if (this.zze) {
            return !this.zzf || this.zza.zzb() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean zzt() {
        if (this.zze) {
            return zzs() || zzc() - this.zzg.zzb >= -9223372036854775807L;
        }
        return false;
    }
}
