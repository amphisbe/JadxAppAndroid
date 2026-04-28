package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkt implements Handler.Callback, zzve, zzzc, zzlq, zzik, zzlu, zzia, zzabp {
    private static final long zza = zzex.zzv(10000);
    private boolean zzB;
    private boolean zzC;

    @Nullable
    private zzkr zzD;
    private zzls zzE;
    private zzkq zzF;
    private boolean zzG;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzL;
    private boolean zzO;
    private int zzP;

    @Nullable
    private zzkr zzQ;
    private long zzR;
    private long zzS;
    private int zzT;
    private boolean zzU;

    @Nullable
    private zzin zzV;
    private zzix zzX;
    private boolean zzZ;
    private final zzjj zzab;
    private final zzig zzac;
    private final zzmf[] zzb;
    private final zzmd[] zzc;
    private final boolean[] zzd;
    private final zzzd zze;
    private final zzze zzf;
    private final zzkx zzg;
    private final zzzl zzh;
    private final zzdt zzi;
    private final zzlt zzj;
    private final Looper zzk;
    private final zzbk zzl;
    private final zzbj zzm;
    private final long zzn;
    private final zzil zzo;
    private final ArrayList zzp;
    private final zzdj zzq;
    private final zzlf zzr;
    private final zzlr zzs;
    private final long zzt;
    private final zzph zzu;
    private final zzmo zzv;
    private final zzdt zzw;
    private final boolean zzx;
    private final zzib zzy;
    private zzmi zzz;
    private long zzY = -9223372036854775807L;
    private int zzM = 0;
    private boolean zzN = false;
    private boolean zzH = false;
    private float zzaa = 1.0f;
    private zzmh zzA = zzmh.zza;
    private long zzW = -9223372036854775807L;
    private long zzK = -9223372036854775807L;

    public zzkt(Context context, zzma[] zzmaVarArr, zzma[] zzmaVarArr2, zzzd zzzdVar, zzze zzzeVar, zzkx zzkxVar, zzzl zzzlVar, int i7, boolean z3, zzmo zzmoVar, zzmi zzmiVar, zzig zzigVar, long j, boolean z7, boolean z10, Looper looper, zzdj zzdjVar, zzjj zzjjVar, zzph zzphVar, @Nullable zzlt zzltVar, zzix zzixVar, final zzabp zzabpVar) {
        this.zzab = zzjjVar;
        this.zze = zzzdVar;
        this.zzf = zzzeVar;
        this.zzg = zzkxVar;
        this.zzh = zzzlVar;
        int i9 = 0;
        this.zzz = zzmiVar;
        this.zzac = zzigVar;
        this.zzt = j;
        this.zzq = zzdjVar;
        this.zzu = zzphVar;
        this.zzX = zzixVar;
        this.zzv = zzmoVar;
        this.zzn = zzkxVar.zzb(zzphVar);
        zzkxVar.zzg(zzphVar);
        zzbl zzblVar = zzbl.zza;
        zzls zzlsVarZzh = zzls.zzh(zzzeVar);
        this.zzE = zzlsVarZzh;
        this.zzF = new zzkq(zzlsVarZzh);
        int length = zzmaVarArr.length;
        this.zzc = new zzmd[2];
        this.zzd = new boolean[2];
        zzmc zzmcVarZze = zzzdVar.zze();
        this.zzb = new zzmf[2];
        boolean z11 = false;
        for (int i10 = 2; i9 < i10; i10 = 2) {
            zzmaVarArr[i9].zzw(i9, zzphVar, zzdjVar);
            this.zzc[i9] = zzmaVarArr[i9].zzn();
            this.zzc[i9].zzM(zzmcVarZze);
            zzma zzmaVar = zzmaVarArr2[i9];
            if (zzmaVar != null) {
                zzmaVar.zzw(i9, zzphVar, zzdjVar);
                z11 = true;
            }
            this.zzb[i9] = new zzmf(zzmaVarArr[i9], zzmaVarArr2[i9], i9);
            i9++;
        }
        this.zzx = z11;
        this.zzo = new zzil(this, zzdjVar);
        this.zzp = new ArrayList();
        this.zzl = new zzbk();
        this.zzm = new zzbj();
        zzzdVar.zzr(this, zzzlVar);
        this.zzU = true;
        zzdt zzdtVarZzd = zzdjVar.zzd(looper, null);
        this.zzw = zzdtVarZzd;
        this.zzr = new zzlf(zzmoVar, zzdtVarZzd, new zzkk(this), zzixVar);
        this.zzs = new zzlr(this, zzmoVar, zzdtVarZzd, zzphVar);
        zzlt zzltVar2 = new zzlt(null);
        this.zzj = zzltVar2;
        Looper looperZza = zzltVar2.zza();
        this.zzk = looperZza;
        zzdt zzdtVarZzd2 = zzdjVar.zzd(looperZza, this);
        this.zzi = zzdtVarZzd2;
        this.zzy = new zzib(context, looperZza, this);
        zzdtVarZzd2.zzc(35, new zzabp() { // from class: com.google.android.gms.internal.ads.zzkl
            @Override // com.google.android.gms.internal.ads.zzabp
            public final void zzcT(long j9, long j10, zzz zzzVar, MediaFormat mediaFormat) {
                this.zza.zzcT(j9, j10, zzzVar, mediaFormat);
            }
        }).zza();
    }

    private final long zzA(zzlc zzlcVar) {
        if (zzlcVar == null) {
            return 0L;
        }
        long jZze = zzlcVar.zze();
        if (zzlcVar.zze) {
            int i7 = 0;
            while (true) {
                zzmf[] zzmfVarArr = this.zzb;
                if (i7 >= 2) {
                    break;
                }
                if (zzmfVarArr[i7].zzK(zzlcVar)) {
                    long jZze2 = zzmfVarArr[i7].zze(zzlcVar);
                    if (jZze2 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jZze = Math.max(jZze2, jZze);
                }
                i7++;
            }
        }
        return jZze;
    }

    private final long zzB() {
        return zzC(this.zzE.zzq);
    }

    private final long zzC(long j) {
        zzlc zzlcVarZzi = this.zzr.zzi();
        if (zzlcVarZzi == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzR - zzlcVarZzi.zze()));
    }

    private final long zzD(zzvh zzvhVar, long j, boolean z3) throws zzin {
        zzlf zzlfVar = this.zzr;
        return zzE(zzvhVar, j, zzlfVar.zzj() != zzlfVar.zzn(), z3);
    }

    private final long zzE(zzvh zzvhVar, long j, boolean z3, boolean z7) throws zzin {
        zzan();
        zzav(false, true);
        if (z7 || this.zzE.zze == 3) {
            zzaj(2);
        }
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzj = zzlfVar.zzj();
        zzlc zzlcVarZzg = zzlcVarZzj;
        while (zzlcVarZzg != null && !zzvhVar.equals(zzlcVarZzg.zzg.zza)) {
            zzlcVarZzg = zzlcVarZzg.zzg();
        }
        if (z3 || zzlcVarZzj != zzlcVarZzg || (zzlcVarZzg != null && zzlcVarZzg.zze() + j < 0)) {
            zzK();
            if (zzlcVarZzg != null) {
                while (zzlfVar.zzj() != zzlcVarZzg) {
                    zzlfVar.zze();
                }
                zzlfVar.zza(zzlcVarZzg);
                zzlcVarZzg.zzq(1000000000000L);
                zzM();
                zzlcVarZzg.zzh = true;
            }
        }
        zzJ();
        if (zzlcVarZzg != null) {
            zzlfVar.zza(zzlcVarZzg);
            if (!zzlcVarZzg.zze) {
                zzlcVarZzg.zzg = zzlcVarZzg.zzg.zzb(j);
            } else if (zzlcVarZzg.zzf) {
                zzvf zzvfVar = zzlcVarZzg.zza;
                j = zzvfVar.zze(j);
                zzvfVar.zzh(j - this.zzn, false);
            }
            zzac(j);
            zzT();
        } else {
            zzlfVar.zzs();
            zzac(j);
        }
        zzP(false);
        this.zzi.zzj(2);
        return j;
    }

    private final Pair zzF(zzbl zzblVar) {
        long j = 0;
        if (zzblVar.zzo()) {
            return Pair.create(zzls.zzi(), 0L);
        }
        int iZzg = zzblVar.zzg(this.zzN);
        zzbk zzbkVar = this.zzl;
        zzbj zzbjVar = this.zzm;
        Pair pairZzl = zzblVar.zzl(zzbkVar, zzbjVar, iZzg, -9223372036854775807L);
        zzvh zzvhVarZzq = this.zzr.zzq(zzblVar, pairZzl.first, 0L);
        long jLongValue = ((Long) pairZzl.second).longValue();
        if (zzvhVarZzq.zzb()) {
            zzblVar.zzn(zzvhVarZzq.zza, zzbjVar);
            if (zzvhVarZzq.zzc == zzbjVar.zze(zzvhVarZzq.zzb)) {
                zzbjVar.zzh();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzvhVarZzq, Long.valueOf(j));
    }

    @Nullable
    private static Pair zzG(zzbl zzblVar, zzkr zzkrVar, boolean z3, int i7, boolean z7, zzbk zzbkVar, zzbj zzbjVar) {
        Pair pairZzl;
        zzbl zzblVar2 = zzkrVar.zza;
        if (zzblVar.zzo()) {
            return null;
        }
        zzbl zzblVar3 = true == zzblVar2.zzo() ? zzblVar : zzblVar2;
        try {
            pairZzl = zzblVar3.zzl(zzbkVar, zzbjVar, zzkrVar.zzb, zzkrVar.zzc);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (zzblVar.equals(zzblVar3)) {
            return pairZzl;
        }
        if (zzblVar.zza(pairZzl.first) != -1) {
            return (zzblVar3.zzn(pairZzl.first, zzbjVar).zzf && zzblVar3.zze(zzbjVar.zzc, zzbkVar, 0L).zzn == zzblVar3.zza(pairZzl.first)) ? zzblVar.zzl(zzbkVar, zzbjVar, zzblVar.zzn(pairZzl.first, zzbjVar).zzc, zzkrVar.zzc) : pairZzl;
        }
        int iZzd = zzd(zzbkVar, zzbjVar, i7, z7, pairZzl.first, zzblVar3, zzblVar);
        if (iZzd != -1) {
            return zzblVar.zzl(zzbkVar, zzbjVar, iZzd, -9223372036854775807L);
        }
        return null;
    }

    @CheckResult
    private final zzls zzH(zzvh zzvhVar, long j, long j9, long j10, boolean z3, int i7) {
        List listZzn;
        zzxk zzxkVar;
        zzze zzzeVar;
        zzlc zzlcVarZzj;
        int i9 = 0;
        this.zzU = (!this.zzU && j == this.zzE.zzs && zzvhVar.equals(this.zzE.zzb)) ? false : true;
        zzab();
        zzls zzlsVar = this.zzE;
        zzxk zzxkVar2 = zzlsVar.zzh;
        zzze zzzeVar2 = zzlsVar.zzi;
        List list = zzlsVar.zzj;
        if (this.zzs.zzj()) {
            zzlf zzlfVar = this.zzr;
            zzlc zzlcVarZzj2 = zzlfVar.zzj();
            zzxk zzxkVarZzh = zzlcVarZzj2 == null ? zzxk.zza : zzlcVarZzj2.zzh();
            zzze zzzeVarZzi = zzlcVarZzj2 == null ? this.zzf : zzlcVarZzj2.zzi();
            zzyw[] zzywVarArr = zzzeVarZzi.zzc;
            zzfyn zzfynVar = new zzfyn();
            boolean z7 = false;
            for (zzyw zzywVar : zzywVarArr) {
                if (zzywVar != null) {
                    zzav zzavVar = zzywVar.zza(0).zzl;
                    if (zzavVar == null) {
                        zzfynVar.zzf(new zzav(-9223372036854775807L, new zzau[0]));
                    } else {
                        zzfynVar.zzf(zzavVar);
                        z7 = true;
                    }
                }
            }
            zzfyq zzfyqVarZzi = z7 ? zzfynVar.zzi() : zzfyq.zzn();
            if (zzlcVarZzj2 != null) {
                zzld zzldVar = zzlcVarZzj2.zzg;
                if (zzldVar.zzc != j9) {
                    zzlcVarZzj2.zzg = zzldVar.zza(j9);
                }
            }
            if (zzlfVar.zzj() == zzlfVar.zzn() && (zzlcVarZzj = zzlfVar.zzj()) != null) {
                zzze zzzeVarZzi2 = zzlcVarZzj.zzi();
                while (true) {
                    zzmf[] zzmfVarArr = this.zzb;
                    if (i9 >= 2) {
                        break;
                    }
                    if (zzzeVarZzi2.zzb(i9)) {
                        if (zzmfVarArr[i9].zzb() != 1) {
                            break;
                        }
                        int i10 = zzzeVarZzi2.zzb[i9].zzb;
                    }
                    i9++;
                }
            }
            listZzn = zzfyqVarZzi;
            zzxkVar = zzxkVarZzh;
            zzzeVar = zzzeVarZzi;
        } else if (zzvhVar.equals(this.zzE.zzb)) {
            listZzn = list;
            zzxkVar = zzxkVar2;
            zzzeVar = zzzeVar2;
        } else {
            zzzeVar = this.zzf;
            zzxkVar = zzxk.zza;
            listZzn = zzfyq.zzn();
        }
        if (z3) {
            this.zzF.zzc(i7);
        }
        return this.zzE.zzc(zzvhVar, j, j9, j10, zzB(), zzxkVar, zzzeVar, listZzn);
    }

    private final void zzI() throws zzin {
        int i7 = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                return;
            }
            zzmfVarArr[i7].zzv(this.zzB ? this.zzA : null);
            i7++;
        }
    }

    private final void zzJ() {
        if (this.zzx && zzaw()) {
            zzmf[] zzmfVarArr = this.zzb;
            for (int i7 = 0; i7 < 2; i7++) {
                zzmf zzmfVar = zzmfVarArr[i7];
                int iZza = zzmfVar.zza();
                zzmfVar.zzg(this.zzo);
                this.zzP -= iZza - zzmfVar.zza();
            }
            this.zzY = -9223372036854775807L;
        }
    }

    private final void zzK() throws zzin {
        int i7 = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                this.zzY = -9223372036854775807L;
                return;
            }
            int iZza = zzmfVarArr[i7].zza();
            zzmfVarArr[i7].zzf(this.zzo);
            zzX(i7, false);
            this.zzP -= iZza;
            i7++;
        }
    }

    private final void zzL(zzlc zzlcVar, int i7, boolean z3, long j) throws zzin {
        zzmf zzmfVar = this.zzb[i7];
        if (zzmfVar.zzL()) {
            return;
        }
        boolean z7 = zzlcVar == this.zzr.zzj();
        zzze zzzeVarZzi = zzlcVar.zzi();
        zzme zzmeVar = zzzeVarZzi.zzb[i7];
        zzyw zzywVar = zzzeVarZzi.zzc[i7];
        boolean z10 = zzaA() && this.zzE.zze == 3;
        boolean z11 = !z3 && z10;
        this.zzP++;
        zzmfVar.zzh(zzmeVar, zzywVar, zzlcVar.zzc[i7], this.zzR, z11, z7, j, zzlcVar.zze(), zzlcVar.zzg.zza, this.zzo);
        zzmfVar.zzj(11, new zzkm(this), zzlcVar);
        if (z10 && z7) {
            zzmfVar.zzA();
        }
    }

    private final void zzM() throws zzin {
        zzN(new boolean[2], this.zzr.zzn().zzf());
    }

    private final void zzN(boolean[] zArr, long j) throws zzin {
        zzmf[] zzmfVarArr;
        zzlc zzlcVarZzn = this.zzr.zzn();
        zzze zzzeVarZzi = zzlcVarZzn.zzi();
        int i7 = 0;
        while (true) {
            zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                break;
            }
            if (!zzzeVarZzi.zzb(i7)) {
                zzmfVarArr[i7].zzq();
            }
            i7++;
        }
        for (int i9 = 0; i9 < 2; i9++) {
            if (zzzeVarZzi.zzb(i9) && !zzmfVarArr[i9].zzK(zzlcVarZzn)) {
                zzL(zzlcVarZzn, i9, zArr[i9], j);
            }
        }
    }

    private final void zzO(IOException iOException, int i7) {
        zzlf zzlfVar = this.zzr;
        zzin zzinVarZzc = zzin.zzc(iOException, i7);
        zzlc zzlcVarZzj = zzlfVar.zzj();
        if (zzlcVarZzj != null) {
            zzinVarZzc = zzinVarZzc.zza(zzlcVarZzj.zzg.zza);
        }
        zzea.zzd("ExoPlayerImplInternal", "Playback error", zzinVarZzc);
        zzam(false, false);
        this.zzE = this.zzE.zze(zzinVarZzc);
    }

    private final void zzP(boolean z3) {
        zzlc zzlcVarZzi = this.zzr.zzi();
        zzvh zzvhVar = zzlcVarZzi == null ? this.zzE.zzb : zzlcVarZzi.zzg.zza;
        boolean zEquals = this.zzE.zzk.equals(zzvhVar);
        if (!zEquals) {
            this.zzE = this.zzE.zzb(zzvhVar);
        }
        zzls zzlsVar = this.zzE;
        zzlsVar.zzq = zzlcVarZzi == null ? zzlsVar.zzs : zzlcVarZzi.zzc();
        this.zzE.zzr = zzB();
        if ((!zEquals || z3) && zzlcVarZzi != null && zzlcVarZzi.zze) {
            zzap(zzlcVarZzi.zzg.zza, zzlcVarZzi.zzh(), zzlcVarZzi.zzi());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ca  */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67, types: [int] */
    /* JADX WARN: Type inference failed for: r1v80 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzQ(com.google.android.gms.internal.ads.zzbl r32, boolean r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1013
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzQ(com.google.android.gms.internal.ads.zzbl, boolean):void");
    }

    private final void zzR(zzbb zzbbVar, boolean z3) throws zzin {
        zzS(zzbbVar, zzbbVar.zzb, true, z3);
    }

    private final void zzS(zzbb zzbbVar, float f5, boolean z3, boolean z7) throws zzin {
        int i7;
        if (z3) {
            if (z7) {
                this.zzF.zza(1);
            }
            zzls zzlsVar = this.zzE;
            this.zzE = new zzls(zzlsVar.zza, zzlsVar.zzb, zzlsVar.zzc, zzlsVar.zzd, zzlsVar.zze, zzlsVar.zzf, zzlsVar.zzg, zzlsVar.zzh, zzlsVar.zzi, zzlsVar.zzj, zzlsVar.zzk, zzlsVar.zzl, zzlsVar.zzm, zzlsVar.zzn, zzbbVar, zzlsVar.zzq, zzlsVar.zzr, zzlsVar.zzs, zzlsVar.zzt, false);
        }
        float f10 = zzbbVar.zzb;
        zzlc zzlcVarZzj = this.zzr.zzj();
        while (true) {
            i7 = 0;
            if (zzlcVarZzj == null) {
                break;
            }
            zzyw[] zzywVarArr = zzlcVarZzj.zzi().zzc;
            int length = zzywVarArr.length;
            while (i7 < length) {
                zzyw zzywVar = zzywVarArr[i7];
                i7++;
            }
            zzlcVarZzj = zzlcVarZzj.zzg();
        }
        zzmf[] zzmfVarArr = this.zzb;
        while (i7 < 2) {
            zzmfVarArr[i7].zzu(f5, f10);
            i7++;
        }
    }

    private final void zzT() {
        long jZze;
        long jZze2;
        zzlf zzlfVar;
        boolean zZzh;
        zzlf zzlfVar2 = this.zzr;
        if (zzaC(zzlfVar2.zzi())) {
            zzlc zzlcVarZzi = zzlfVar2.zzi();
            long jZzC = zzC(zzlcVarZzi.zzd());
            if (zzlcVarZzi == zzlfVar2.zzj()) {
                jZze = this.zzR;
                jZze2 = zzlcVarZzi.zze();
            } else {
                jZze = this.zzR - zzlcVarZzi.zze();
                jZze2 = zzlcVarZzi.zzg.zzb;
            }
            zzlfVar = zzlfVar2;
            zzkw zzkwVar = new zzkw(this.zzu, this.zzE.zza, zzlcVarZzi.zzg.zza, jZze - jZze2, jZzC, this.zzo.zzc().zzb, this.zzE.zzl, this.zzJ, zzaB(this.zzE.zza, zzlcVarZzi.zzg.zza) ? this.zzac.zzb() : -9223372036854775807L, this.zzK);
            zzkx zzkxVar = this.zzg;
            zZzh = zzkxVar.zzh(zzkwVar);
            zzlc zzlcVarZzj = zzlfVar.zzj();
            if (!zZzh && zzlcVarZzj.zze && jZzC < 500000 && this.zzn > 0) {
                zzlcVarZzj.zza.zzh(this.zzE.zzs, false);
                zZzh = zzkxVar.zzh(zzkwVar);
            }
        } else {
            zzlfVar = zzlfVar2;
            zZzh = false;
        }
        this.zzL = zZzh;
        if (zZzh) {
            zzlc zzlcVarZzi2 = zzlfVar.zzi();
            zzlcVarZzi2.getClass();
            zzky zzkyVar = new zzky();
            zzkyVar.zze(this.zzR - zzlcVarZzi2.zze());
            zzkyVar.zzf(this.zzo.zzc().zzb);
            zzkyVar.zzd(this.zzK);
            zzlcVarZzi2.zzk(new zzla(zzkyVar, null));
        }
        zzao();
    }

    private final void zzU() {
        zzlf zzlfVar = this.zzr;
        zzlfVar.zzt();
        zzlc zzlcVarZzl = zzlfVar.zzl();
        if (zzlcVarZzl != null) {
            if (!zzlcVarZzl.zzd || zzlcVarZzl.zze) {
                zzvf zzvfVar = zzlcVarZzl.zza;
                if (zzvfVar.zzp()) {
                    return;
                }
                if (this.zzg.zzi(this.zzE.zza, zzlcVarZzl.zzg.zza, zzlcVarZzl.zze ? zzvfVar.zzb() : 0L)) {
                    if (!zzlcVarZzl.zzd) {
                        zzlcVarZzl.zzm(this, zzlcVarZzl.zzg.zzb);
                        return;
                    }
                    zzky zzkyVar = new zzky();
                    zzkyVar.zze(this.zzR - zzlcVarZzl.zze());
                    zzkyVar.zzf(this.zzo.zzc().zzb);
                    zzkyVar.zzd(this.zzK);
                    zzlcVarZzl.zzk(new zzla(zzkyVar, null));
                }
            }
        }
    }

    private final void zzV() {
        this.zzF.zzb(this.zzE);
        if (this.zzF.zze) {
            zzjj zzjjVar = this.zzab;
            zzjjVar.zza.zzab(this.zzF);
            this.zzF = new zzkq(this.zzE);
        }
    }

    private final void zzW(int i7) throws Throwable {
        zzmf zzmfVar = this.zzb[i7];
        try {
            zzlc zzlcVarZzj = this.zzr.zzj();
            if (zzlcVarZzj == null) {
                throw null;
            }
            zzmfVar.zzn(zzlcVarZzj);
        } catch (IOException e2) {
            e = e2;
            zzmfVar.zzb();
            throw e;
        } catch (RuntimeException e10) {
            e = e10;
            zzmfVar.zzb();
            throw e;
        }
    }

    private final void zzX(final int i7, final boolean z3) {
        boolean[] zArr = this.zzd;
        if (zArr[i7] != z3) {
            zArr[i7] = z3;
            this.zzw.zzi(new Runnable() { // from class: com.google.android.gms.internal.ads.zzki
                @Override // java.lang.Runnable
                public final void run() {
                    zzkt zzktVar = this.zza;
                    int i9 = i7;
                    zzktVar.zzv.zzJ(i9, zzktVar.zzb[i9].zzb(), z3);
                }
            });
        }
    }

    private final void zzY() throws zzin {
        int i7;
        boolean z3;
        zzil zzilVar = this.zzo;
        float f5 = zzilVar.zzc().zzb;
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzj = zzlfVar.zzj();
        zzlc zzlcVarZzn = zzlfVar.zzn();
        zzze zzzeVar = null;
        boolean z7 = true;
        while (zzlcVarZzj != null && zzlcVarZzj.zze) {
            zzls zzlsVar = this.zzE;
            zzze zzzeVarZzj = zzlcVarZzj.zzj(f5, zzlsVar.zza, zzlsVar.zzl);
            zzze zzzeVar2 = zzlcVarZzj == zzlfVar.zzj() ? zzzeVarZzj : zzzeVar;
            zzze zzzeVarZzi = zzlcVarZzj.zzi();
            boolean z10 = false;
            if (zzzeVarZzi != null) {
                zzyw[] zzywVarArr = zzzeVarZzj.zzc;
                if (zzzeVarZzi.zzc.length == zzywVarArr.length) {
                    for (int i9 = 0; i9 < zzywVarArr.length; i9++) {
                        if (zzzeVarZzj.zza(zzzeVarZzi, i9)) {
                        }
                    }
                    if (zzlcVarZzj != zzlcVarZzn) {
                        z10 = true;
                    }
                    z7 &= z10;
                    zzlcVarZzj = zzlcVarZzj.zzg();
                    zzzeVar = zzzeVar2;
                }
            }
            if (z7) {
                zzlc zzlcVarZzj2 = zzlfVar.zzj();
                int iZza = zzlfVar.zza(zzlcVarZzj2) & 1;
                zzmf[] zzmfVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzzeVar2.getClass();
                long jZzb = zzlcVarZzj2.zzb(zzzeVar2, this.zzE.zzs, 1 == iZza, zArr);
                zzls zzlsVar2 = this.zzE;
                boolean z11 = (zzlsVar2.zze == 4 || jZzb == zzlsVar2.zzs) ? false : true;
                zzls zzlsVar3 = this.zzE;
                zzlc zzlcVar = zzlcVarZzj2;
                i7 = 2;
                this.zzE = zzH(zzlsVar3.zzb, jZzb, zzlsVar3.zzc, zzlsVar3.zzd, z11, 5);
                if (z11) {
                    zzac(jZzb);
                }
                zzJ();
                boolean[] zArr2 = new boolean[2];
                int i10 = 0;
                while (i10 < 2) {
                    int iZza2 = zzmfVarArr[i10].zza();
                    zArr2[i10] = zzmfVarArr[i10].zzL();
                    zzlc zzlcVar2 = zzlcVar;
                    zzmfVarArr[i10].zzk(zzlcVar2.zzc[i10], zzilVar, this.zzR, zArr[i10]);
                    if (iZza2 - zzmfVarArr[i10].zza() > 0) {
                        zzX(i10, false);
                    }
                    this.zzP -= iZza2 - zzmfVarArr[i10].zza();
                    i10++;
                    zzlcVar = zzlcVar2;
                }
                zzN(zArr2, this.zzR);
                z3 = true;
                zzlcVar.zzh = true;
            } else {
                i7 = 2;
                zzlfVar.zza(zzlcVarZzj);
                if (zzlcVarZzj.zze) {
                    long jMax = Math.max(zzlcVarZzj.zzg.zzb, this.zzR - zzlcVarZzj.zze());
                    if (this.zzx && zzaw() && zzlfVar.zzm() == zzlcVarZzj) {
                        zzJ();
                    }
                    zzlcVarZzj.zza(zzzeVarZzj, jMax, false);
                }
                z3 = true;
            }
            zzP(z3);
            if (this.zzE.zze != 4) {
                zzT();
                zzat();
                this.zzi.zzj(i7);
                return;
            }
            return;
        }
    }

    private final void zzZ() throws zzin {
        zzY();
        zzaf(true);
    }

    private final boolean zzaA() {
        zzls zzlsVar = this.zzE;
        return zzlsVar.zzl && zzlsVar.zzn == 0;
    }

    private final boolean zzaB(zzbl zzblVar, zzvh zzvhVar) {
        if (!zzvhVar.zzb() && !zzblVar.zzo()) {
            int i7 = zzblVar.zzn(zzvhVar.zza, this.zzm).zzc;
            zzbk zzbkVar = this.zzl;
            zzblVar.zze(i7, zzbkVar, 0L);
            if (zzbkVar.zzb() && zzbkVar.zzi && zzbkVar.zzf != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    private static final boolean zzaC(@Nullable zzlc zzlcVar) {
        if (zzlcVar != null) {
            try {
                if (zzlcVar.zze) {
                    zzwz[] zzwzVarArr = zzlcVar.zzc;
                    for (int i7 = 0; i7 < 2; i7++) {
                        zzwz zzwzVar = zzwzVarArr[i7];
                        if (zzwzVar != null) {
                            zzwzVar.zzd();
                        }
                    }
                } else {
                    zzlcVar.zza.zzi();
                }
                if (zzlcVar.zzd() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private static final void zzaD(zzlw zzlwVar) throws zzin {
        zzlwVar.zzi();
        try {
            zzlwVar.zzc().zzv(zzlwVar.zza(), zzlwVar.zzg());
        } finally {
            zzlwVar.zzh(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[PHI: r2 r7 r9
  0x0096: PHI (r2v2 com.google.android.gms.internal.ads.zzvh) = (r2v1 com.google.android.gms.internal.ads.zzvh), (r2v6 com.google.android.gms.internal.ads.zzvh) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r9v2 long) = (r9v1 long), (r9v5 long) binds: [B:25:0x006b, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db A[PHI: r3
  0x00db: PHI (r3v3 com.google.android.gms.internal.ads.zzbl) = 
  (r3v2 com.google.android.gms.internal.ads.zzbl)
  (r3v2 com.google.android.gms.internal.ads.zzbl)
  (r3v11 com.google.android.gms.internal.ads.zzbl)
  (r3v11 com.google.android.gms.internal.ads.zzbl)
 binds: [B:31:0x00a3, B:33:0x00a7, B:35:0x00b8, B:37:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzaa(boolean r35, boolean r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzaa(boolean, boolean, boolean, boolean):void");
    }

    private final void zzab() {
        zzlc zzlcVarZzj = this.zzr.zzj();
        boolean z3 = false;
        if (zzlcVarZzj != null && zzlcVarZzj.zzg.zzi && this.zzH) {
            z3 = true;
        }
        this.zzI = z3;
    }

    private final void zzac(long j) throws zzin {
        zzlc zzlcVarZzj = this.zzr.zzj();
        long jZze = j + (zzlcVarZzj == null ? 1000000000000L : zzlcVarZzj.zze());
        this.zzR = jZze;
        this.zzo.zzf(jZze);
        zzmf[] zzmfVarArr = this.zzb;
        for (int i7 = 0; i7 < 2; i7++) {
            zzmfVarArr[i7].zzr(zzlcVarZzj, this.zzR);
        }
        for (zzlc zzlcVarZzj2 = r0.zzj(); zzlcVarZzj2 != null; zzlcVarZzj2 = zzlcVarZzj2.zzg()) {
            for (zzyw zzywVar : zzlcVarZzj2.zzi().zzc) {
            }
        }
    }

    private final void zzad(zzbl zzblVar, zzbl zzblVar2) {
        if (zzblVar.zzo() && zzblVar2.zzo()) {
            return;
        }
        ArrayList arrayList = this.zzp;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzkp) arrayList.get(size)).zzb;
            String str = zzex.zza;
            throw null;
        }
    }

    private final void zzae(long j) {
        if (zzax()) {
            jMin = this.zzE.zze != 3 ? zza : 1000L;
            if (zzaA()) {
                zzmf[] zzmfVarArr = this.zzb;
                for (int i7 = 0; i7 < 2; i7++) {
                    jMin = Math.min(jMin, zzex.zzv(zzmfVarArr[i7].zzd(this.zzR, this.zzS)));
                }
                zzlf zzlfVar = this.zzr;
                if ((zzlfVar.zzj() != null ? zzlfVar.zzj().zzg() : null) != null) {
                    if (this.zzR + (zzex.zzs(jMin) * this.zzE.zzo.zzb) >= r0.zzf()) {
                        jMin = Math.min(jMin, zza);
                    }
                }
            }
        } else if (this.zzE.zze != 3 || zzaA()) {
            jMin = zza;
        }
        this.zzi.zzk(2, j + jMin);
    }

    private final void zzaf(boolean z3) throws zzin {
        zzvh zzvhVar = this.zzr.zzj().zzg.zza;
        long jZzE = zzE(zzvhVar, this.zzE.zzs, true, false);
        if (jZzE != this.zzE.zzs) {
            zzls zzlsVar = this.zzE;
            this.zzE = zzH(zzvhVar, jZzE, zzlsVar.zzc, zzlsVar.zzd, z3, 5);
        }
    }

    private final void zzag(zzkr zzkrVar, boolean z3) throws Throwable {
        long jLongValue;
        long j;
        boolean z7;
        zzvh zzvhVar;
        long j9;
        long jZza;
        long jZzD;
        long j10;
        zzls zzlsVar;
        int i7;
        this.zzF.zza(z3 ? 1 : 0);
        if (this.zzC) {
            this.zzD = zzkrVar;
            return;
        }
        zzbl zzblVar = this.zzE.zza;
        int i9 = this.zzM;
        boolean z10 = this.zzN;
        zzbk zzbkVar = this.zzl;
        zzbj zzbjVar = this.zzm;
        Pair pairZzG = zzG(zzblVar, zzkrVar, true, i9, z10, zzbkVar, zzbjVar);
        if (pairZzG == null) {
            Pair pairZzF = zzF(this.zzE.zza);
            zzvhVar = (zzvh) pairZzF.first;
            jLongValue = ((Long) pairZzF.second).longValue();
            z7 = !this.zzE.zza.zzo();
            j = -9223372036854775807L;
        } else {
            Object obj = pairZzG.first;
            jLongValue = ((Long) pairZzG.second).longValue();
            long j11 = zzkrVar.zzc;
            j = j11 == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            zzvh zzvhVarZzq = this.zzr.zzq(this.zzE.zza, obj, jLongValue);
            if (zzvhVarZzq.zzb()) {
                this.zzE.zza.zzn(zzvhVarZzq.zza, zzbjVar);
                if (zzbjVar.zze(zzvhVarZzq.zzb) == zzvhVarZzq.zzc) {
                    zzbjVar.zzh();
                }
                jLongValue = 0;
                zzvhVar = zzvhVarZzq;
                z7 = true;
            } else {
                z7 = j11 == -9223372036854775807L;
                zzvhVar = zzvhVarZzq;
            }
        }
        try {
            if (this.zzE.zza.zzo()) {
                this.zzQ = zzkrVar;
            } else if (pairZzG == null) {
                if (this.zzE.zze != 1) {
                    zzaj(4);
                }
                zzaa(false, true, false, true);
            } else {
                try {
                    if (zzvhVar.equals(this.zzE.zzb)) {
                        zzlc zzlcVarZzj = this.zzr.zzj();
                        if (zzlcVarZzj == null || !zzlcVarZzj.zze || jLongValue == 0) {
                            jZza = jLongValue;
                        } else {
                            zzvf zzvfVar = zzlcVarZzj.zza;
                            long j12 = zzbkVar.zzm;
                            if (this.zzB && j12 != -9223372036854775807L) {
                                Double d9 = this.zzA.zzc;
                            }
                            jZza = zzvfVar.zza(jLongValue, this.zzz);
                        }
                        if (zzex.zzv(jZza) == zzex.zzv(this.zzE.zzs) && ((i7 = (zzlsVar = this.zzE).zze) == 2 || i7 == 3)) {
                            j10 = zzlsVar.zzs;
                        }
                        this.zzE = zzH(zzvhVar, j10, j, j10, z7, 2);
                    }
                    jZza = jLongValue;
                    zzls zzlsVar2 = this.zzE;
                    zzbl zzblVar2 = zzlsVar2.zza;
                    zzau(zzblVar2, zzvhVar, zzblVar2, zzlsVar2.zzb, j, true);
                    j10 = jZzD;
                    this.zzE = zzH(zzvhVar, j10, j, j10, z7, 2);
                } catch (Throwable th) {
                    th = th;
                    j9 = jZzD;
                    this.zzE = zzH(zzvhVar, j9, j, j9, z7, 2);
                    throw th;
                }
                this.zzC = this.zzB;
                jZzD = zzD(zzvhVar, jZza, this.zzE.zze == 4);
                z7 |= jLongValue != jZzD;
            }
            j10 = jLongValue;
            this.zzE = zzH(zzvhVar, j10, j, j10, z7, 2);
        } catch (Throwable th2) {
            th = th2;
            j9 = jLongValue;
        }
    }

    private final void zzah(zzbb zzbbVar) {
        this.zzi.zzg(16);
        this.zzo.zzg(zzbbVar);
    }

    private final void zzai(boolean z3, int i7, boolean z7, int i9) throws zzin {
        this.zzF.zza(z7 ? 1 : 0);
        zzar(z3, i7, i9);
    }

    private final void zzaj(int i7) {
        zzls zzlsVar = this.zzE;
        if (zzlsVar.zze != i7) {
            if (i7 != 2) {
                this.zzW = -9223372036854775807L;
            }
            this.zzE = zzlsVar.zzf(i7);
        }
    }

    private final void zzak(float f5) throws zzin {
        this.zzaa = f5;
        float fZza = f5 * this.zzy.zza();
        int i7 = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                return;
            }
            zzmfVarArr[i7].zzz(fZza);
            i7++;
        }
    }

    private final void zzal() throws zzin {
        zzlc zzlcVarZzj = this.zzr.zzj();
        if (zzlcVarZzj == null) {
            return;
        }
        zzze zzzeVarZzi = zzlcVarZzj.zzi();
        int i7 = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                return;
            }
            if (zzzeVarZzi.zzb(i7)) {
                zzmfVarArr[i7].zzA();
            }
            i7++;
        }
    }

    private final void zzam(boolean z3, boolean z7) {
        zzaa(z3 || !this.zzO, false, true, false);
        this.zzF.zza(z7 ? 1 : 0);
        this.zzg.zze(this.zzu);
        this.zzy.zzb(this.zzE.zzl, 1);
        zzaj(1);
    }

    private final void zzan() throws zzin {
        this.zzo.zzi();
        int i7 = 0;
        while (true) {
            zzmf[] zzmfVarArr = this.zzb;
            if (i7 >= 2) {
                return;
            }
            zzmfVarArr[i7].zzC();
            i7++;
        }
    }

    private final void zzao() {
        zzlc zzlcVarZzi = this.zzr.zzi();
        boolean z3 = true;
        if (!this.zzL && (zzlcVarZzi == null || !zzlcVarZzi.zza.zzp())) {
            z3 = false;
        }
        zzls zzlsVar = this.zzE;
        if (z3 != zzlsVar.zzg) {
            this.zzE = zzlsVar.zza(z3);
        }
    }

    private final void zzap(zzvh zzvhVar, zzxk zzxkVar, zzze zzzeVar) {
        long jZze;
        long jZze2;
        zzlf zzlfVar = this.zzr;
        zzlc zzlcVarZzi = zzlfVar.zzi();
        zzlcVarZzi.getClass();
        if (zzlcVarZzi == zzlfVar.zzj()) {
            jZze = this.zzR;
            jZze2 = zzlcVarZzi.zze();
        } else {
            jZze = this.zzR - zzlcVarZzi.zze();
            jZze2 = zzlcVarZzi.zzg.zzb;
        }
        this.zzg.zzf(new zzkw(this.zzu, this.zzE.zza, zzvhVar, jZze - jZze2, zzC(zzlcVarZzi.zzc()), this.zzo.zzc().zzb, this.zzE.zzl, this.zzJ, zzaB(this.zzE.zza, zzlcVarZzi.zzg.zza) ? this.zzac.zzb() : -9223372036854775807L, this.zzK), zzxkVar, zzzeVar.zzc);
    }

    private final void zzaq() throws zzin {
        zzls zzlsVar = this.zzE;
        zzar(zzlsVar.zzl, zzlsVar.zzn, zzlsVar.zzm);
    }

    private final void zzar(boolean z3, int i7, int i9) throws zzin {
        zzas(z3, this.zzy.zzb(z3, this.zzE.zze), i7, i9);
    }

    private final void zzas(boolean z3, int i7, int i9, int i10) throws zzin {
        boolean z7;
        if (!z3) {
            z7 = false;
        } else if (i7 != -1) {
            z7 = true;
        } else {
            i7 = -1;
            z7 = false;
        }
        if (i7 == -1) {
            i10 = 2;
        } else if (i10 == 2) {
            i10 = 1;
        }
        if (i7 == 0) {
            i9 = 1;
        } else if (i9 == 1) {
            i9 = 0;
        }
        zzls zzlsVar = this.zzE;
        if (zzlsVar.zzl == z7 && zzlsVar.zzn == i9 && zzlsVar.zzm == i10) {
            return;
        }
        this.zzE = zzlsVar.zzd(z7, i10, i9);
        zzav(false, false);
        zzlf zzlfVar = this.zzr;
        for (zzlc zzlcVarZzj = zzlfVar.zzj(); zzlcVarZzj != null; zzlcVarZzj = zzlcVarZzj.zzg()) {
            for (zzyw zzywVar : zzlcVarZzj.zzi().zzc) {
            }
        }
        if (!zzaA()) {
            zzan();
            zzat();
            boolean z10 = this.zzE.zzp;
            zzlfVar.zzu(this.zzR);
            return;
        }
        int i11 = this.zzE.zze;
        if (i11 == 3) {
            this.zzo.zzh();
            zzal();
            this.zzi.zzj(2);
        } else if (i11 == 2) {
            this.zzi.zzj(2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        r13 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzat() throws com.google.android.gms.internal.ads.zzin {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.zzat():void");
    }

    private final void zzau(zzbl zzblVar, zzvh zzvhVar, zzbl zzblVar2, zzvh zzvhVar2, long j, boolean z3) throws zzin {
        if (!zzaB(zzblVar, zzvhVar)) {
            zzbb zzbbVar = zzvhVar.zzb() ? zzbb.zza : this.zzE.zzo;
            if (this.zzo.zzc().equals(zzbbVar)) {
                return;
            }
            zzah(zzbbVar);
            zzS(this.zzE.zzo, zzbbVar.zzb, false, false);
            return;
        }
        Object obj = zzvhVar.zza;
        zzbj zzbjVar = this.zzm;
        int i7 = zzblVar.zzn(obj, zzbjVar).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i7, zzbkVar, 0L);
        zzig zzigVar = this.zzac;
        zzaj zzajVar = zzbkVar.zzj;
        String str = zzex.zza;
        zzigVar.zzd(zzajVar);
        if (j != -9223372036854775807L) {
            zzigVar.zze(zzz(zzblVar, obj, j));
            return;
        }
        if (!Objects.equals(!zzblVar2.zzo() ? zzblVar2.zze(zzblVar2.zzn(zzvhVar2.zza, zzbjVar).zzc, zzbkVar, 0L).zzb : null, zzbkVar.zzb) || z3) {
            zzigVar.zze(-9223372036854775807L);
        }
    }

    private final void zzav(boolean z3, boolean z7) {
        this.zzJ = z3;
        long jElapsedRealtime = -9223372036854775807L;
        if (z3 && !z7) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzK = jElapsedRealtime;
    }

    private final boolean zzaw() {
        if (!this.zzx) {
            return false;
        }
        zzmf[] zzmfVarArr = this.zzb;
        for (int i7 = 0; i7 < 2; i7++) {
            if (zzmfVarArr[i7].zzI()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzax() {
        if (!this.zzB) {
            return false;
        }
        boolean z3 = this.zzA.zzg;
        return true;
    }

    private final boolean zzay() {
        zzlc zzlcVarZzj = this.zzr.zzj();
        long j = zzlcVarZzj.zzg.zze;
        if (!zzlcVarZzj.zze) {
            return false;
        }
        if (j == -9223372036854775807L || this.zzE.zzs < j) {
            return true;
        }
        return !zzaA();
    }

    private static boolean zzaz(zzls zzlsVar, zzbj zzbjVar) {
        zzvh zzvhVar = zzlsVar.zzb;
        zzbl zzblVar = zzlsVar.zza;
        return zzblVar.zzo() || zzblVar.zzn(zzvhVar.zza, zzbjVar).zzf;
    }

    public static int zzd(zzbk zzbkVar, zzbj zzbjVar, int i7, boolean z3, Object obj, zzbl zzblVar, zzbl zzblVar2) {
        Object obj2 = zzblVar.zze(zzblVar.zzn(obj, zzbjVar).zzc, zzbkVar, 0L).zzb;
        for (int i9 = 0; i9 < zzblVar2.zzc(); i9++) {
            if (zzblVar2.zze(i9, zzbkVar, 0L).zzb.equals(obj2)) {
                return i9;
            }
        }
        int iZza = zzblVar.zza(obj);
        int iZzb = zzblVar.zzb();
        int iZzi = iZza;
        int i10 = 0;
        int iZza2 = -1;
        while (true) {
            if (i10 >= iZzb || iZza2 != -1) {
                break;
            }
            iZzi = zzblVar.zzi(iZzi, zzbjVar, zzbkVar, i7, z3);
            if (iZzi == -1) {
                iZza2 = -1;
                break;
            }
            iZza2 = zzblVar2.zza(zzblVar.zzf(iZzi));
            i10++;
        }
        if (iZza2 == -1) {
            return -1;
        }
        return zzblVar2.zzd(iZza2, zzbjVar, false).zzc;
    }

    public static /* synthetic */ zzlc zzg(zzkt zzktVar, zzld zzldVar, long j) {
        zzzm zzzmVarZzk = zzktVar.zzg.zzk();
        long j9 = zzktVar.zzX.zzb;
        zzze zzzeVar = zzktVar.zzf;
        zzlr zzlrVar = zzktVar.zzs;
        return new zzlc(zzktVar.zzc, j, zzktVar.zze, zzzmVarZzk, zzlrVar, zzldVar, zzzeVar, -9223372036854775807L);
    }

    public static /* synthetic */ void zzh(zzkt zzktVar, zzlw zzlwVar) {
        try {
            zzaD(zzlwVar);
        } catch (zzin e2) {
            zzea.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    private final long zzz(zzbl zzblVar, Object obj, long j) {
        int i7 = zzblVar.zzn(obj, this.zzm).zzc;
        zzbk zzbkVar = this.zzl;
        zzblVar.zze(i7, zzbkVar, 0L);
        if (zzbkVar.zzf == -9223372036854775807L || !zzbkVar.zzb() || !zzbkVar.zzi) {
            return -9223372036854775807L;
        }
        long j9 = zzbkVar.zzg;
        String str = zzex.zza;
        return zzex.zzs((j9 == -9223372036854775807L ? System.currentTimeMillis() : j9 + SystemClock.elapsedRealtime()) - zzbkVar.zzf) - j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:353:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0811 A[Catch: IOException -> 0x002a, zzuh -> 0x002e, zzgk -> 0x0032, zzaz -> 0x0036, zzsa -> 0x003a, RuntimeException -> 0x0629, zzin -> 0x0760, LOOP:10: B:408:0x080f->B:409:0x0811, LOOP_END, TryCatch #18 {zzin -> 0x0760, blocks: (B:363:0x0745, B:365:0x074b, B:367:0x0753, B:370:0x0768, B:371:0x076b, B:375:0x0777, B:423:0x0848, B:427:0x0856, B:432:0x0863, B:434:0x086b, B:435:0x0871, B:437:0x087f, B:438:0x0899, B:440:0x089d, B:442:0x08a5, B:457:0x08cf, B:443:0x08a9, B:445:0x08b2, B:449:0x08bb, B:455:0x08cb, B:459:0x08dc, B:461:0x08e2, B:465:0x08ef, B:467:0x08f7, B:469:0x08fb, B:470:0x0906, B:472:0x090c, B:525:0x0a27, B:528:0x0a2e, B:530:0x0a32, B:532:0x0a3a, B:533:0x0a3d, B:534:0x0a40, B:536:0x0a46, B:538:0x0a4f, B:540:0x0a59, B:542:0x0a5f, B:544:0x0a6a, B:551:0x0a8e, B:553:0x0a94, B:557:0x0a9e, B:567:0x0ab8, B:564:0x0aaf, B:566:0x0ab3, B:545:0x0a71, B:548:0x0a7f, B:549:0x0a86, B:550:0x0a87, B:473:0x0917, B:475:0x091d, B:477:0x0921, B:504:0x09c9, B:506:0x09d5, B:507:0x09e2, B:509:0x09e9, B:511:0x09ed, B:515:0x09f6, B:517:0x0a05, B:519:0x0a0b, B:521:0x0a15, B:522:0x0a1a, B:523:0x0a1f, B:524:0x0a24, B:480:0x092f, B:482:0x0933, B:484:0x0945, B:486:0x0953, B:488:0x095d, B:492:0x0966, B:494:0x0970, B:500:0x097b, B:458:0x08d5, B:378:0x0781, B:380:0x0785, B:382:0x078b, B:384:0x0791, B:386:0x079b, B:389:0x07a1, B:390:0x07a4, B:392:0x07ad, B:394:0x07bf, B:396:0x07c8, B:398:0x07d0, B:403:0x07dc, B:405:0x0806, B:407:0x080c, B:409:0x0811, B:410:0x0819, B:412:0x0820, B:413:0x0823, B:414:0x082c, B:416:0x0830, B:418:0x0836, B:419:0x083b, B:422:0x0847, B:569:0x0ac0, B:573:0x0acc), top: B:653:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0820 A[Catch: IOException -> 0x002a, zzuh -> 0x002e, zzgk -> 0x0032, zzaz -> 0x0036, zzsa -> 0x003a, RuntimeException -> 0x0629, zzin -> 0x0760, TryCatch #18 {zzin -> 0x0760, blocks: (B:363:0x0745, B:365:0x074b, B:367:0x0753, B:370:0x0768, B:371:0x076b, B:375:0x0777, B:423:0x0848, B:427:0x0856, B:432:0x0863, B:434:0x086b, B:435:0x0871, B:437:0x087f, B:438:0x0899, B:440:0x089d, B:442:0x08a5, B:457:0x08cf, B:443:0x08a9, B:445:0x08b2, B:449:0x08bb, B:455:0x08cb, B:459:0x08dc, B:461:0x08e2, B:465:0x08ef, B:467:0x08f7, B:469:0x08fb, B:470:0x0906, B:472:0x090c, B:525:0x0a27, B:528:0x0a2e, B:530:0x0a32, B:532:0x0a3a, B:533:0x0a3d, B:534:0x0a40, B:536:0x0a46, B:538:0x0a4f, B:540:0x0a59, B:542:0x0a5f, B:544:0x0a6a, B:551:0x0a8e, B:553:0x0a94, B:557:0x0a9e, B:567:0x0ab8, B:564:0x0aaf, B:566:0x0ab3, B:545:0x0a71, B:548:0x0a7f, B:549:0x0a86, B:550:0x0a87, B:473:0x0917, B:475:0x091d, B:477:0x0921, B:504:0x09c9, B:506:0x09d5, B:507:0x09e2, B:509:0x09e9, B:511:0x09ed, B:515:0x09f6, B:517:0x0a05, B:519:0x0a0b, B:521:0x0a15, B:522:0x0a1a, B:523:0x0a1f, B:524:0x0a24, B:480:0x092f, B:482:0x0933, B:484:0x0945, B:486:0x0953, B:488:0x095d, B:492:0x0966, B:494:0x0970, B:500:0x097b, B:458:0x08d5, B:378:0x0781, B:380:0x0785, B:382:0x078b, B:384:0x0791, B:386:0x079b, B:389:0x07a1, B:390:0x07a4, B:392:0x07ad, B:394:0x07bf, B:396:0x07c8, B:398:0x07d0, B:403:0x07dc, B:405:0x0806, B:407:0x080c, B:409:0x0811, B:410:0x0819, B:412:0x0820, B:413:0x0823, B:414:0x082c, B:416:0x0830, B:418:0x0836, B:419:0x083b, B:422:0x0847, B:569:0x0ac0, B:573:0x0acc), top: B:653:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0830 A[Catch: IOException -> 0x002a, zzuh -> 0x002e, zzgk -> 0x0032, zzaz -> 0x0036, zzsa -> 0x003a, RuntimeException -> 0x0629, zzin -> 0x0760, TryCatch #18 {zzin -> 0x0760, blocks: (B:363:0x0745, B:365:0x074b, B:367:0x0753, B:370:0x0768, B:371:0x076b, B:375:0x0777, B:423:0x0848, B:427:0x0856, B:432:0x0863, B:434:0x086b, B:435:0x0871, B:437:0x087f, B:438:0x0899, B:440:0x089d, B:442:0x08a5, B:457:0x08cf, B:443:0x08a9, B:445:0x08b2, B:449:0x08bb, B:455:0x08cb, B:459:0x08dc, B:461:0x08e2, B:465:0x08ef, B:467:0x08f7, B:469:0x08fb, B:470:0x0906, B:472:0x090c, B:525:0x0a27, B:528:0x0a2e, B:530:0x0a32, B:532:0x0a3a, B:533:0x0a3d, B:534:0x0a40, B:536:0x0a46, B:538:0x0a4f, B:540:0x0a59, B:542:0x0a5f, B:544:0x0a6a, B:551:0x0a8e, B:553:0x0a94, B:557:0x0a9e, B:567:0x0ab8, B:564:0x0aaf, B:566:0x0ab3, B:545:0x0a71, B:548:0x0a7f, B:549:0x0a86, B:550:0x0a87, B:473:0x0917, B:475:0x091d, B:477:0x0921, B:504:0x09c9, B:506:0x09d5, B:507:0x09e2, B:509:0x09e9, B:511:0x09ed, B:515:0x09f6, B:517:0x0a05, B:519:0x0a0b, B:521:0x0a15, B:522:0x0a1a, B:523:0x0a1f, B:524:0x0a24, B:480:0x092f, B:482:0x0933, B:484:0x0945, B:486:0x0953, B:488:0x095d, B:492:0x0966, B:494:0x0970, B:500:0x097b, B:458:0x08d5, B:378:0x0781, B:380:0x0785, B:382:0x078b, B:384:0x0791, B:386:0x079b, B:389:0x07a1, B:390:0x07a4, B:392:0x07ad, B:394:0x07bf, B:396:0x07c8, B:398:0x07d0, B:403:0x07dc, B:405:0x0806, B:407:0x080c, B:409:0x0811, B:410:0x0819, B:412:0x0820, B:413:0x0823, B:414:0x082c, B:416:0x0830, B:418:0x0836, B:419:0x083b, B:422:0x0847, B:569:0x0ac0, B:573:0x0acc), top: B:653:0x0012 }] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19, types: [long] */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r41v0, types: [com.google.android.gms.internal.ads.zzkt, com.google.android.gms.internal.ads.zzve] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:376:0x077b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r42) {
        /*
            Method dump skipped, instruction units count: 3208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkt.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzia
    public final void zza(int i7) {
        this.zzi.zzd(33, i7, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzia
    public final void zzb(float f5) {
        this.zzi.zzj(34);
    }

    @Override // com.google.android.gms.internal.ads.zzik
    public final void zzc(zzbb zzbbVar) {
        this.zzi.zzc(16, zzbbVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final void zzcT(long j, long j9, zzz zzzVar, @Nullable MediaFormat mediaFormat) {
        if (this.zzC) {
            this.zzi.zzb(37).zza();
        }
    }

    public final Looper zze() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ void zzj(zzxb zzxbVar) {
        this.zzi.zzc(9, (zzvf) zzxbVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final void zzk() {
        zzdt zzdtVar = this.zzi;
        zzdtVar.zzg(2);
        zzdtVar.zzj(22);
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void zzl(zzvf zzvfVar) {
        this.zzi.zzc(8, zzvfVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzzc
    public final void zzm() {
        this.zzi.zzj(10);
    }

    public final void zzn() {
        this.zzi.zzb(29).zza();
    }

    public final void zzo(zzbl zzblVar, int i7, long j) {
        this.zzi.zzc(3, new zzkr(zzblVar, i7, j)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final void zzp(zzlw zzlwVar) {
        if (!this.zzG && this.zzk.getThread().isAlive()) {
            this.zzi.zzc(14, zzlwVar).zza();
        } else {
            zzea.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzlwVar.zzh(false);
        }
    }

    public final void zzq(zze zzeVar, boolean z3) {
        this.zzi.zze(31, 0, 0, zzeVar).zza();
    }

    public final void zzr(boolean z3, int i7, int i9) {
        this.zzi.zzd(1, z3 ? 1 : 0, (i9 << 4) | 1).zza();
    }

    public final void zzs(zzmh zzmhVar) {
        this.zzi.zzc(38, zzmhVar).zza();
    }

    public final void zzt(float f5) {
        this.zzi.zzc(32, Float.valueOf(f5)).zza();
    }

    public final void zzu() {
        this.zzi.zzb(6).zza();
    }

    public final boolean zzw() {
        if (this.zzG || !this.zzk.getThread().isAlive()) {
            return true;
        }
        this.zzG = true;
        zzdm zzdmVar = new zzdm(this.zzq);
        this.zzi.zzc(7, zzdmVar).zza();
        return zzdmVar.zzc(this.zzt);
    }

    public final boolean zzx(@Nullable Object obj, long j) {
        if (this.zzG || !this.zzk.getThread().isAlive()) {
            return true;
        }
        zzdm zzdmVar = new zzdm(this.zzq);
        this.zzi.zzc(30, new Pair(obj, zzdmVar)).zza();
        if (j != -9223372036854775807L) {
            return zzdmVar.zzc(j);
        }
        return true;
    }

    public final void zzy(List list, int i7, long j, zzxc zzxcVar) {
        this.zzi.zzc(17, new zzkn(list, zzxcVar, i7, j, null)).zza();
    }
}
