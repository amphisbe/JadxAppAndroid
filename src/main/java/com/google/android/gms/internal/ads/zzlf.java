package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzlf {
    private final zzmo zzc;
    private final zzdt zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzix zzh;

    @Nullable
    private zzlc zzi;

    @Nullable
    private zzlc zzj;

    @Nullable
    private zzlc zzk;

    @Nullable
    private zzlc zzl;

    @Nullable
    private zzlc zzm;
    private int zzn;

    @Nullable
    private Object zzo;
    private long zzp;
    private final zzkk zzr;
    private final zzbj zza = new zzbj();
    private final zzbk zzb = new zzbk();
    private List zzq = new ArrayList();

    public zzlf(zzmo zzmoVar, zzdt zzdtVar, zzkk zzkkVar, zzix zzixVar) {
        this.zzc = zzmoVar;
        this.zzd = zzdtVar;
        this.zzr = zzkkVar;
        this.zzh = zzixVar;
    }

    private final int zzA(zzbl zzblVar) {
        zzlc zzlcVarZzg = this.zzi;
        if (zzlcVarZzg == null) {
            return 0;
        }
        int iZza = zzblVar.zza(zzlcVarZzg.zzb);
        while (true) {
            iZza = zzblVar.zzi(iZza, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzlcVarZzg.getClass();
                if (zzlcVarZzg.zzg() == null || zzlcVarZzg.zzg.zzh) {
                    break;
                }
                zzlcVarZzg = zzlcVarZzg.zzg();
            }
            zzlc zzlcVarZzg2 = zzlcVarZzg.zzg();
            if (iZza == -1 || zzlcVarZzg2 == null || zzblVar.zza(zzlcVarZzg2.zzb) != iZza) {
                break;
            }
            zzlcVarZzg = zzlcVarZzg2;
        }
        int iZza2 = zza(zzlcVarZzg);
        zzlcVarZzg.zzg = zzp(zzblVar, zzlcVarZzg.zzg);
        return iZza2;
    }

    private final long zzB(zzbl zzblVar, Object obj, int i7) {
        zzbj zzbjVar = this.zza;
        zzblVar.zzn(obj, zzbjVar);
        zzbjVar.zzg(i7);
        long j = zzbjVar.zzg.zza(i7).zzh;
        return 0L;
    }

    private final long zzC(Object obj) {
        for (int i7 = 0; i7 < this.zzq.size(); i7++) {
            zzlc zzlcVar = (zzlc) this.zzq.get(i7);
            if (zzlcVar.zzb.equals(obj)) {
                return zzlcVar.zzg.zza.zzd;
            }
        }
        return -1L;
    }

    @Nullable
    private final zzld zzD(zzbl zzblVar, zzlc zzlcVar, long j) {
        Object obj;
        int i7;
        long j9;
        long j10;
        long j11;
        zzld zzldVar = zzlcVar.zzg;
        long jZze = zzlcVar.zze();
        long j12 = zzldVar.zze;
        long j13 = (jZze + j12) - j;
        if (zzldVar.zzh) {
            zzvh zzvhVar = zzldVar.zza;
            Object obj2 = zzvhVar.zza;
            int iZza = zzblVar.zza(obj2);
            int i9 = this.zzf;
            boolean z3 = this.zzg;
            zzbk zzbkVar = this.zzb;
            zzbj zzbjVar = this.zza;
            int iZzi = zzblVar.zzi(iZza, zzbjVar, zzbkVar, i9, z3);
            if (iZzi != -1) {
                int i10 = zzblVar.zzd(iZzi, zzbjVar, true).zzc;
                Object obj3 = zzbjVar.zzb;
                obj3.getClass();
                long jZzC = zzvhVar.zzd;
                if (zzblVar.zze(i10, zzbkVar, 0L).zzn == iZzi) {
                    Pair pairZzm = zzblVar.zzm(zzbkVar, zzbjVar, i10, -9223372036854775807L, Math.max(0L, j13));
                    if (pairZzm != null) {
                        obj3 = pairZzm.first;
                        long jLongValue = ((Long) pairZzm.second).longValue();
                        zzlc zzlcVarZzg = zzlcVar.zzg();
                        if (zzlcVarZzg == null || !zzlcVarZzg.zzb.equals(obj3)) {
                            jZzC = zzC(obj3);
                            if (jZzC == -1) {
                                jZzC = this.zze;
                                this.zze = 1 + jZzC;
                            }
                        } else {
                            jZzC = zzlcVarZzg.zzg.zza.zzd;
                        }
                        j11 = jLongValue;
                        j10 = -9223372036854775807L;
                    }
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                zzvh zzvhVarZzH = zzH(zzblVar, obj3, j11, jZzC, zzbkVar, zzbjVar);
                if (j10 != -9223372036854775807L && zzldVar.zzc != -9223372036854775807L) {
                    zzblVar.zzn(obj2, zzbjVar).zzb();
                    int i11 = zzbjVar.zzg.zzd;
                }
                return zzE(zzblVar, zzvhVarZzH, j10, j11);
            }
        } else {
            zzvh zzvhVar2 = zzldVar.zza;
            Object obj4 = zzvhVar2.zza;
            zzbj zzbjVar2 = this.zza;
            zzblVar.zzn(obj4, zzbjVar2);
            if (!zzvhVar2.zzb()) {
                int i12 = zzvhVar2.zze;
                if (i12 != -1) {
                    zzbjVar2.zzj(i12);
                }
                int iZze = zzbjVar2.zze(i12);
                zzbjVar2.zzk(i12);
                if (iZze != zzbjVar2.zza(i12)) {
                    return zzF(zzblVar, obj4, i12, iZze, j12, zzvhVar2.zzd, false);
                }
                zzB(zzblVar, obj4, i12);
                return zzG(zzblVar, obj4, 0L, j12, zzvhVar2.zzd, false);
            }
            int i13 = zzvhVar2.zzb;
            if (zzbjVar2.zza(i13) != -1) {
                int iZza2 = zzbjVar2.zzg.zza(i13).zza(zzvhVar2.zzc);
                if (iZza2 < 0) {
                    return zzF(zzblVar, obj4, i13, iZza2, zzldVar.zzc, zzvhVar2.zzd, false);
                }
                long jLongValue2 = zzldVar.zzc;
                if (jLongValue2 == -9223372036854775807L) {
                    obj = obj4;
                    i7 = i13;
                    Pair pairZzm2 = zzblVar.zzm(this.zzb, zzbjVar2, zzbjVar2.zzc, -9223372036854775807L, Math.max(0L, j13));
                    if (pairZzm2 != null) {
                        jLongValue2 = ((Long) pairZzm2.second).longValue();
                        j9 = -9223372036854775807L;
                    }
                } else {
                    obj = obj4;
                    i7 = i13;
                    j9 = jLongValue2;
                }
                zzB(zzblVar, obj, i7);
                return zzG(zzblVar, obj, Math.max(0L, jLongValue2), j9, zzvhVar2.zzd, false);
            }
        }
        return null;
    }

    private final zzld zzE(zzbl zzblVar, zzvh zzvhVar, long j, long j9) {
        Object obj = zzvhVar.zza;
        zzblVar.zzn(obj, this.zza);
        return zzvhVar.zzb() ? zzF(zzblVar, obj, zzvhVar.zzb, zzvhVar.zzc, j, zzvhVar.zzd, false) : zzG(zzblVar, obj, j9, j, zzvhVar.zzd, false);
    }

    private final zzld zzF(zzbl zzblVar, Object obj, int i7, int i9, long j, long j9, boolean z3) {
        zzvh zzvhVar = new zzvh(obj, i7, i9, j9);
        Object obj2 = zzvhVar.zza;
        int i10 = zzvhVar.zzb;
        int i11 = zzvhVar.zzc;
        zzbj zzbjVar = this.zza;
        long jZzf = zzblVar.zzn(obj2, zzbjVar).zzf(i10, i11);
        if (i9 == zzbjVar.zze(i7)) {
            zzbjVar.zzh();
        }
        zzbjVar.zzk(i10);
        return new zzld(zzvhVar, (jZzf == -9223372036854775807L || jZzf > 0) ? 0L : Math.max(0L, (-1) + jZzf), j, -9223372036854775807L, jZzf, false, false, false, false, false);
    }

    private final zzld zzG(zzbl zzblVar, Object obj, long j, long j9, long j10, boolean z3) {
        long j11;
        long j12;
        long j13;
        long jMax = j;
        zzbj zzbjVar = this.zza;
        zzblVar.zzn(obj, zzbjVar);
        int iZzc = zzbjVar.zzc(jMax);
        if (iZzc == -1) {
            zzbjVar.zzb();
        } else {
            zzbjVar.zzk(iZzc);
        }
        zzvh zzvhVar = new zzvh(obj, j10, iZzc);
        boolean zZzL = zzL(zzvhVar);
        boolean zZzK = zzK(zzblVar, zzvhVar);
        boolean zZzJ = zzJ(zzblVar, zzvhVar, zZzL);
        if (iZzc != -1) {
            zzbjVar.zzk(iZzc);
        }
        if (iZzc != -1) {
            zzbjVar.zzj(iZzc);
        }
        if (iZzc != -1) {
            zzbjVar.zzg(iZzc);
            j11 = 0;
        } else {
            j11 = -9223372036854775807L;
        }
        if (j11 != -9223372036854775807L) {
            j13 = j11;
            j12 = j13;
        } else {
            j12 = zzbjVar.zzd;
            j13 = -9223372036854775807L;
        }
        if (j12 != -9223372036854775807L && jMax >= j12) {
            jMax = Math.max(0L, j12 - 1);
        }
        return new zzld(zzvhVar, jMax, j9, j13, j12, false, false, zZzL, zZzK, zZzJ);
    }

    private static zzvh zzH(zzbl zzblVar, Object obj, long j, long j9, zzbk zzbkVar, zzbj zzbjVar) {
        zzblVar.zzn(obj, zzbjVar);
        zzblVar.zze(zzbjVar.zzc, zzbkVar, 0L);
        zzblVar.zza(obj);
        zzbjVar.zzb();
        zzblVar.zzn(obj, zzbjVar);
        int iZzd = zzbjVar.zzd(j);
        return iZzd == -1 ? new zzvh(obj, j9, zzbjVar.zzc(j)) : new zzvh(obj, iZzd, zzbjVar.zze(iZzd), j9);
    }

    private final void zzI() {
        int i7 = zzfyq.zzd;
        final zzfyn zzfynVar = new zzfyn();
        for (zzlc zzlcVarZzg = this.zzi; zzlcVarZzg != null; zzlcVarZzg = zzlcVarZzg.zzg()) {
            zzfynVar.zzf(zzlcVarZzg.zzg.zza);
        }
        zzlc zzlcVar = this.zzj;
        final zzvh zzvhVar = zzlcVar == null ? null : zzlcVar.zzg.zza;
        this.zzd.zzi(new Runnable() { // from class: com.google.android.gms.internal.ads.zzle
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc.zzU(zzfynVar.zzi(), zzvhVar);
            }
        });
    }

    private final boolean zzJ(zzbl zzblVar, zzvh zzvhVar, boolean z3) {
        int iZza = zzblVar.zza(zzvhVar.zza);
        zzbj zzbjVar = this.zza;
        int i7 = zzblVar.zzd(iZza, zzbjVar, false).zzc;
        zzbk zzbkVar = this.zzb;
        return !zzblVar.zze(i7, zzbkVar, 0L).zzi && zzblVar.zzi(iZza, zzbjVar, zzbkVar, this.zzf, this.zzg) == -1 && z3;
    }

    private final boolean zzK(zzbl zzblVar, zzvh zzvhVar) {
        if (!zzL(zzvhVar)) {
            return false;
        }
        Object obj = zzvhVar.zza;
        return zzblVar.zze(zzblVar.zzn(obj, this.zza).zzc, this.zzb, 0L).zzo == zzblVar.zza(obj);
    }

    private static final boolean zzL(zzvh zzvhVar) {
        return !zzvhVar.zzb() && zzvhVar.zze == -1;
    }

    public final int zza(zzlc zzlcVar) {
        zzdd.zzb(zzlcVar);
        int i7 = 0;
        if (zzlcVar.equals(this.zzl)) {
            return 0;
        }
        this.zzl = zzlcVar;
        while (zzlcVar.zzg() != null) {
            zzlcVar = zzlcVar.zzg();
            zzlcVar.getClass();
            if (zzlcVar == this.zzj) {
                zzlc zzlcVar2 = this.zzi;
                this.zzj = zzlcVar2;
                this.zzk = zzlcVar2;
                i7 = 3;
            }
            if (zzlcVar == this.zzk) {
                this.zzk = this.zzj;
                i7 |= 2;
            }
            zzlcVar.zzo();
            this.zzn--;
        }
        zzlc zzlcVar3 = this.zzl;
        zzlcVar3.getClass();
        zzlcVar3.zzp(null);
        zzI();
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a2, code lost:
    
        return zza(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(com.google.android.gms.internal.ads.zzbl r16, long r17, long r19, long r21) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            com.google.android.gms.internal.ads.zzlc r2 = r0.zzi
            r3 = 0
        L6:
            r4 = 0
            if (r2 == 0) goto La3
            com.google.android.gms.internal.ads.zzld r5 = r2.zzg
            if (r3 != 0) goto L14
            com.google.android.gms.internal.ads.zzld r3 = r15.zzp(r1, r5)
            r6 = r17
            goto L2f
        L14:
            r6 = r17
            com.google.android.gms.internal.ads.zzld r8 = r15.zzD(r1, r3, r6)
            if (r8 == 0) goto L9e
            long r9 = r5.zzb
            long r11 = r8.zzb
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L9e
            com.google.android.gms.internal.ads.zzvh r9 = r5.zza
            com.google.android.gms.internal.ads.zzvh r10 = r8.zza
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L9e
            r3 = r8
        L2f:
            long r8 = r5.zzc
            com.google.android.gms.internal.ads.zzld r8 = r3.zza(r8)
            r2.zzg = r8
            long r8 = r5.zze
            long r10 = r3.zze
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L95
            r2.zzr()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 != 0) goto L51
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L56
        L51:
            long r12 = r2.zze()
            long r10 = r10 + r12
        L56:
            com.google.android.gms.internal.ads.zzlc r1 = r0.zzj
            r12 = -9223372036854775808
            r3 = 1
            if (r2 != r1) goto L6b
            com.google.android.gms.internal.ads.zzld r1 = r2.zzg
            boolean r1 = r1.zzg
            int r1 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r1 == 0) goto L69
            int r1 = (r19 > r10 ? 1 : (r19 == r10 ? 0 : -1))
            if (r1 < 0) goto L6b
        L69:
            r1 = r3
            goto L6c
        L6b:
            r1 = r4
        L6c:
            com.google.android.gms.internal.ads.zzlc r7 = r0.zzk
            if (r2 != r7) goto L7a
            int r7 = (r21 > r12 ? 1 : (r21 == r12 ? 0 : -1))
            if (r7 == 0) goto L78
            int r7 = (r21 > r10 ? 1 : (r21 == r10 ? 0 : -1))
            if (r7 < 0) goto L7a
        L78:
            r7 = r3
            goto L7b
        L7a:
            r7 = r4
        L7b:
            int r2 = r15.zza(r2)
            if (r2 == 0) goto L82
            return r2
        L82:
            int r2 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r2 != 0) goto L87
            r8 = r5
        L87:
            if (r1 == 0) goto L8f
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 != 0) goto L8e
            goto L8f
        L8e:
            r4 = r3
        L8f:
            if (r7 == 0) goto L94
            r1 = r4 | 2
            return r1
        L94:
            return r4
        L95:
            com.google.android.gms.internal.ads.zzlc r3 = r2.zzg()
            r14 = r3
            r3 = r2
            r2 = r14
            goto L6
        L9e:
            int r1 = r15.zza(r3)
            return r1
        La3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlf.zzb(com.google.android.gms.internal.ads.zzbl, long, long, long):int");
    }

    public final int zzc(zzbl zzblVar, int i7) {
        this.zzf = i7;
        return zzA(zzblVar);
    }

    public final int zzd(zzbl zzblVar, boolean z3) {
        this.zzg = z3;
        return zzA(zzblVar);
    }

    @Nullable
    public final zzlc zze() {
        zzlc zzlcVar = this.zzi;
        if (zzlcVar == null) {
            return null;
        }
        if (zzlcVar == this.zzj) {
            this.zzj = zzlcVar.zzg();
        }
        if (zzlcVar == this.zzk) {
            this.zzk = zzlcVar.zzg();
        }
        zzlcVar.zzo();
        int i7 = this.zzn - 1;
        this.zzn = i7;
        if (i7 == 0) {
            this.zzl = null;
            zzlc zzlcVar2 = this.zzi;
            this.zzo = zzlcVar2.zzb;
            this.zzp = zzlcVar2.zzg.zza.zzd;
        }
        this.zzi = this.zzi.zzg();
        zzI();
        return this.zzi;
    }

    public final zzlc zzf() {
        zzlc zzlcVar = this.zzk;
        zzdd.zzb(zzlcVar);
        this.zzk = zzlcVar.zzg();
        zzI();
        zzlc zzlcVar2 = this.zzk;
        zzdd.zzb(zzlcVar2);
        return zzlcVar2;
    }

    public final zzlc zzg() {
        zzlc zzlcVar = this.zzk;
        zzlc zzlcVar2 = this.zzj;
        if (zzlcVar == zzlcVar2) {
            zzdd.zzb(zzlcVar2);
            this.zzk = zzlcVar2.zzg();
        }
        zzlc zzlcVar3 = this.zzj;
        zzdd.zzb(zzlcVar3);
        this.zzj = zzlcVar3.zzg();
        zzI();
        zzlc zzlcVar4 = this.zzj;
        zzdd.zzb(zzlcVar4);
        return zzlcVar4;
    }

    public final zzlc zzh(zzld zzldVar) {
        zzlc zzlcVarZzg;
        zzlc zzlcVar = this.zzl;
        long jZze = zzlcVar == null ? 1000000000000L : (zzlcVar.zze() + zzlcVar.zzg.zze) - zzldVar.zzb;
        int i7 = 0;
        while (true) {
            if (i7 >= this.zzq.size()) {
                zzlcVarZzg = null;
                break;
            }
            zzld zzldVar2 = ((zzlc) this.zzq.get(i7)).zzg;
            long j = zzldVar2.zze;
            long j9 = zzldVar.zze;
            if ((j == -9223372036854775807L || j == j9) && zzldVar2.zzb == zzldVar.zzb && zzldVar2.zza.equals(zzldVar.zza)) {
                zzlcVarZzg = (zzlc) this.zzq.remove(i7);
                break;
            }
            i7++;
        }
        if (zzlcVarZzg == null) {
            zzlcVarZzg = zzkt.zzg(this.zzr.zza, zzldVar, jZze);
        } else {
            zzlcVarZzg.zzg = zzldVar;
            zzlcVarZzg.zzq(jZze);
        }
        zzlc zzlcVar2 = this.zzl;
        if (zzlcVar2 != null) {
            zzlcVar2.zzp(zzlcVarZzg);
        } else {
            this.zzi = zzlcVarZzg;
            this.zzj = zzlcVarZzg;
            this.zzk = zzlcVarZzg;
        }
        this.zzo = null;
        this.zzl = zzlcVarZzg;
        this.zzn++;
        zzI();
        return zzlcVarZzg;
    }

    @Nullable
    public final zzlc zzi() {
        return this.zzl;
    }

    @Nullable
    public final zzlc zzj() {
        return this.zzi;
    }

    @Nullable
    public final zzlc zzk(zzvf zzvfVar) {
        for (int i7 = 0; i7 < this.zzq.size(); i7++) {
            zzlc zzlcVar = (zzlc) this.zzq.get(i7);
            if (zzlcVar.zza == zzvfVar) {
                return zzlcVar;
            }
        }
        return null;
    }

    @Nullable
    public final zzlc zzl() {
        return this.zzm;
    }

    @Nullable
    public final zzlc zzm() {
        return this.zzk;
    }

    @Nullable
    public final zzlc zzn() {
        return this.zzj;
    }

    @Nullable
    public final zzld zzo(long j, zzls zzlsVar) {
        zzlc zzlcVar = this.zzl;
        return zzlcVar == null ? zzE(zzlsVar.zza, zzlsVar.zzb, zzlsVar.zzc, zzlsVar.zzs) : zzD(zzlsVar.zza, zzlcVar, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzld zzp(com.google.android.gms.internal.ads.zzbl r22, com.google.android.gms.internal.ads.zzld r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            com.google.android.gms.internal.ads.zzvh r3 = r2.zza
            boolean r13 = zzL(r3)
            boolean r14 = r0.zzK(r1, r3)
            boolean r15 = r0.zzJ(r1, r3, r13)
            java.lang.Object r4 = r3.zza
            com.google.android.gms.internal.ads.zzbj r5 = r0.zza
            r1.zzn(r4, r5)
            boolean r1 = r3.zzb()
            r4 = -1
            r6 = 0
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L2d
            int r1 = r3.zze
            if (r1 != r4) goto L2f
        L2d:
            r10 = r8
            goto L33
        L2f:
            r5.zzg(r1)
            r10 = r6
        L33:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L47
            int r1 = r3.zzb
            int r6 = r3.zzc
            long r6 = r5.zzf(r1, r6)
        L41:
            r19 = r6
            r7 = r10
            r9 = r19
            goto L51
        L47:
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L4e
            r9 = r6
            r7 = r9
            goto L51
        L4e:
            long r6 = r5.zzd
            goto L41
        L51:
            boolean r1 = r3.zzb()
            if (r1 == 0) goto L5d
            int r1 = r3.zzb
            r5.zzk(r1)
            goto L64
        L5d:
            int r1 = r3.zze
            if (r1 == r4) goto L64
            r5.zzk(r1)
        L64:
            com.google.android.gms.internal.ads.zzld r16 = new com.google.android.gms.internal.ads.zzld
            long r4 = r2.zzb
            long r11 = r2.zzc
            r17 = 0
            r18 = 0
            r1 = r16
            r2 = r3
            r3 = r4
            r5 = r11
            r11 = r17
            r12 = r18
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14, r15)
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlf.zzp(com.google.android.gms.internal.ads.zzbl, com.google.android.gms.internal.ads.zzld):com.google.android.gms.internal.ads.zzld");
    }

    public final zzvh zzq(zzbl zzblVar, Object obj, long j) {
        long jZzC;
        int iZza;
        zzbj zzbjVar = this.zza;
        int i7 = zzblVar.zzn(obj, zzbjVar).zzc;
        Object obj2 = this.zzo;
        if (obj2 == null || (iZza = zzblVar.zza(obj2)) == -1 || zzblVar.zzd(iZza, zzbjVar, false).zzc != i7) {
            zzlc zzlcVarZzg = this.zzi;
            while (true) {
                if (zzlcVarZzg == null) {
                    zzlc zzlcVarZzg2 = this.zzi;
                    while (true) {
                        if (zzlcVarZzg2 != null) {
                            int iZza2 = zzblVar.zza(zzlcVarZzg2.zzb);
                            if (iZza2 != -1 && zzblVar.zzd(iZza2, zzbjVar, false).zzc == i7) {
                                jZzC = zzlcVarZzg2.zzg.zza.zzd;
                                break;
                            }
                            zzlcVarZzg2 = zzlcVarZzg2.zzg();
                        } else {
                            jZzC = zzC(obj);
                            if (jZzC == -1) {
                                jZzC = this.zze;
                                this.zze = 1 + jZzC;
                                if (this.zzi == null) {
                                    this.zzo = obj;
                                    this.zzp = jZzC;
                                }
                            }
                        }
                    }
                } else {
                    if (zzlcVarZzg.zzb.equals(obj)) {
                        jZzC = zzlcVarZzg.zzg.zza.zzd;
                        break;
                    }
                    zzlcVarZzg = zzlcVarZzg.zzg();
                }
            }
        } else {
            jZzC = this.zzp;
        }
        long j9 = jZzC;
        zzblVar.zzn(obj, zzbjVar);
        int i9 = zzbjVar.zzc;
        zzbk zzbkVar = this.zzb;
        zzblVar.zze(i9, zzbkVar, 0L);
        Object obj3 = obj;
        for (int iZza3 = zzblVar.zza(obj); iZza3 >= zzbkVar.zzn; iZza3--) {
            zzblVar.zzd(iZza3, zzbjVar, true);
            zzbjVar.zzb();
            if (zzbjVar.zzd(zzbjVar.zzd) != -1) {
                Object obj4 = zzbjVar.zzb;
                obj4.getClass();
                obj3 = obj4;
            }
        }
        return zzH(zzblVar, obj3, j, j9, zzbkVar, zzbjVar);
    }

    public final void zzs() {
        if (this.zzn == 0) {
            return;
        }
        zzlc zzlcVarZzg = this.zzi;
        zzdd.zzb(zzlcVarZzg);
        this.zzo = zzlcVarZzg.zzb;
        this.zzp = zzlcVarZzg.zzg.zza.zzd;
        while (zzlcVarZzg != null) {
            zzlcVarZzg.zzo();
            zzlcVarZzg = zzlcVarZzg.zzg();
        }
        this.zzi = null;
        this.zzl = null;
        this.zzj = null;
        this.zzk = null;
        this.zzn = 0;
        zzI();
    }

    public final void zzt() {
        zzlc zzlcVar = this.zzm;
        if (zzlcVar == null || zzlcVar.zzt()) {
            this.zzm = null;
            for (int i7 = 0; i7 < this.zzq.size(); i7++) {
                zzlc zzlcVar2 = (zzlc) this.zzq.get(i7);
                if (!zzlcVar2.zzt()) {
                    this.zzm = zzlcVar2;
                    return;
                }
            }
        }
    }

    public final void zzu(long j) {
        zzlc zzlcVar = this.zzl;
        if (zzlcVar != null) {
            zzlcVar.zzn(j);
        }
    }

    public final void zzv() {
        if (this.zzq.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.zzq.size(); i7++) {
            ((zzlc) this.zzq.get(i7)).zzo();
        }
        this.zzq = arrayList;
        this.zzm = null;
        zzt();
    }

    public final void zzw(zzbl zzblVar, zzix zzixVar) {
        this.zzh = zzixVar;
        long j = zzixVar.zzb;
        zzv();
    }

    public final boolean zzx(zzvf zzvfVar) {
        zzlc zzlcVar = this.zzl;
        return zzlcVar != null && zzlcVar.zza == zzvfVar;
    }

    public final boolean zzy(zzvf zzvfVar) {
        zzlc zzlcVar = this.zzm;
        return zzlcVar != null && zzlcVar.zza == zzvfVar;
    }

    public final boolean zzz() {
        zzlc zzlcVar = this.zzl;
        if (zzlcVar == null) {
            return true;
        }
        if (zzlcVar.zzg.zzj || !zzlcVar.zzs() || this.zzl.zzg.zze == -9223372036854775807L) {
            return false;
        }
        return this.zzn < 100;
    }
}
