package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzwl implements zzvf, zzady, zzzs, zzzw, zzww {
    private static final Map zzb;
    private static final zzz zzc;
    private zzaeu zzA;
    private long zzB;
    private boolean zzC;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private int zzH;
    private boolean zzI;
    private long zzJ;
    private boolean zzL;
    private int zzM;
    private boolean zzN;
    private boolean zzO;
    private final zzzm zzP;
    private final Uri zzd;
    private final zzgj zze;
    private final zzsh zzf;
    private final zzvr zzg;
    private final zzsc zzh;
    private final zzwh zzi;
    private final long zzj;
    private final long zzk;
    private final zzwa zzm;

    @Nullable
    private zzve zzr;

    @Nullable
    private zzagv zzs;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private zzwk zzz;
    private final zzaaa zzl = new zzaaa("ProgressiveMediaPeriod");
    private final zzdm zzn = new zzdm(zzdj.zza);
    private final Runnable zzo = new Runnable() { // from class: com.google.android.gms.internal.ads.zzwc
        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzV();
        }
    };
    private final Runnable zzp = new Runnable() { // from class: com.google.android.gms.internal.ads.zzwd
        @Override // java.lang.Runnable
        public final void run() {
            zzwl.zzA(this.zza);
        }
    };
    private final Handler zzq = zzex.zzy(null);
    private zzwj[] zzu = new zzwj[0];
    private zzwy[] zzt = new zzwy[0];
    private long zzK = -9223372036854775807L;
    private int zzD = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(map);
        zzx zzxVar = new zzx();
        zzxVar.zzS("icy");
        zzxVar.zzah("application/x-icy");
        zzc = zzxVar.zzan();
    }

    public zzwl(Uri uri, zzgj zzgjVar, zzwa zzwaVar, zzsh zzshVar, zzsc zzscVar, zzzq zzzqVar, zzvr zzvrVar, zzwh zzwhVar, zzzm zzzmVar, @Nullable String str, int i7, int i9, @Nullable zzz zzzVar, long j, @Nullable zzaai zzaaiVar) {
        this.zzd = uri;
        this.zze = zzgjVar;
        this.zzf = zzshVar;
        this.zzh = zzscVar;
        this.zzg = zzvrVar;
        this.zzi = zzwhVar;
        this.zzP = zzzmVar;
        this.zzj = i7;
        this.zzm = zzwaVar;
        this.zzk = j;
    }

    public static /* synthetic */ void zzA(zzwl zzwlVar) {
        if (zzwlVar.zzO) {
            return;
        }
        zzve zzveVar = zzwlVar.zzr;
        zzveVar.getClass();
        zzveVar.zzj(zzwlVar);
    }

    public static /* synthetic */ void zzC(zzwl zzwlVar, zzaeu zzaeuVar) {
        zzwlVar.zzA = zzwlVar.zzs == null ? zzaeuVar : new zzaet(-9223372036854775807L, 0L);
        zzwlVar.zzB = zzaeuVar.zza();
        boolean z3 = false;
        if (!zzwlVar.zzI && zzaeuVar.zza() == -9223372036854775807L) {
            z3 = true;
        }
        zzwlVar.zzC = z3;
        zzwlVar.zzD = true == z3 ? 7 : 1;
        if (zzwlVar.zzw) {
            zzwlVar.zzi.zza(zzwlVar.zzB, zzaeuVar, z3);
        } else {
            zzwlVar.zzV();
        }
    }

    public static /* bridge */ /* synthetic */ void zzF(final zzwl zzwlVar) {
        zzwlVar.zzq.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzwb
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzI = true;
            }
        });
    }

    private final int zzR() {
        int iZzd = 0;
        for (zzwy zzwyVar : this.zzt) {
            iZzd += zzwyVar.zzd();
        }
        return iZzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long zzS(boolean r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = -9223372036854775808
        L3:
            com.google.android.gms.internal.ads.zzwy[] r3 = r5.zzt
            int r4 = r3.length
            if (r0 >= r4) goto L22
            if (r6 != 0) goto L15
            com.google.android.gms.internal.ads.zzwk r4 = r5.zzz
            r4.getClass()
            boolean[] r4 = r4.zzc
            boolean r4 = r4[r0]
            if (r4 == 0) goto L1f
        L15:
            r3 = r3[r0]
            long r3 = r3.zzh()
            long r1 = java.lang.Math.max(r1, r3)
        L1f:
            int r0 = r0 + 1
            goto L3
        L22:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwl.zzS(boolean):long");
    }

    private final zzafb zzT(zzwj zzwjVar) {
        int length = this.zzt.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (zzwjVar.equals(this.zzu[i7])) {
                return this.zzt[i7];
            }
        }
        if (this.zzv) {
            zzea.zzf("ProgressiveMediaPeriod", "Extractor added new track (id=" + zzwjVar.zza + ") after finishing tracks.");
            return new zzadr();
        }
        zzwy zzwyVar = new zzwy(this.zzP, this.zzf, this.zzh);
        zzwyVar.zzv(this);
        int i9 = length + 1;
        zzwj[] zzwjVarArr = (zzwj[]) Arrays.copyOf(this.zzu, i9);
        zzwjVarArr[length] = zzwjVar;
        String str = zzex.zza;
        this.zzu = zzwjVarArr;
        zzwy[] zzwyVarArr = (zzwy[]) Arrays.copyOf(this.zzt, i9);
        zzwyVarArr[length] = zzwyVar;
        this.zzt = zzwyVarArr;
        return zzwyVar;
    }

    private final void zzU() {
        zzdd.zzf(this.zzw);
        this.zzz.getClass();
        this.zzA.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzV() {
        int i7;
        if (this.zzO || this.zzw || !this.zzv || this.zzA == null) {
            return;
        }
        for (zzwy zzwyVar : this.zzt) {
            if (zzwyVar.zzi() == null) {
                return;
            }
        }
        this.zzn.zzd();
        int length = this.zzt.length;
        zzbm[] zzbmVarArr = new zzbm[length];
        boolean[] zArr = new boolean[length];
        for (int i9 = 0; i9 < length; i9++) {
            zzz zzzVarZzi = this.zzt[i9].zzi();
            zzzVarZzi.getClass();
            String str = zzzVarZzi.zzo;
            boolean zZzh = zzay.zzh(str);
            boolean z3 = zZzh || zzay.zzj(str);
            zArr[i9] = z3;
            this.zzx = z3 | this.zzx;
            this.zzy = this.zzk != -9223372036854775807L && length == 1 && zzay.zzi(str);
            zzagv zzagvVar = this.zzs;
            if (zzagvVar != null) {
                if (zZzh || this.zzu[i9].zzb) {
                    zzav zzavVar = zzzVarZzi.zzl;
                    zzav zzavVar2 = zzavVar == null ? new zzav(-9223372036854775807L, zzagvVar) : zzavVar.zzc(zzagvVar);
                    zzx zzxVarZzb = zzzVarZzi.zzb();
                    zzxVarZzb.zzaa(zzavVar2);
                    zzzVarZzi = zzxVarZzb.zzan();
                }
                if (zZzh && zzzVarZzi.zzh == -1 && zzzVarZzi.zzi == -1 && (i7 = zzagvVar.zza) != -1) {
                    zzx zzxVarZzb2 = zzzVarZzi.zzb();
                    zzxVarZzb2.zzC(i7);
                    zzzVarZzi = zzxVarZzb2.zzan();
                }
            }
            zzz zzzVarZzc = zzzVarZzi.zzc(this.zzf.zza(zzzVarZzi));
            zzbmVarArr[i9] = new zzbm(Integer.toString(i9), zzzVarZzc);
            this.zzG = zzzVarZzc.zzu | this.zzG;
        }
        this.zzz = new zzwk(new zzxk(zzbmVarArr), zArr);
        if (this.zzy && this.zzB == -9223372036854775807L) {
            this.zzB = this.zzk;
            this.zzA = new zzwf(this, this.zzA);
        }
        this.zzi.zza(this.zzB, this.zzA, this.zzC);
        this.zzw = true;
        zzve zzveVar = this.zzr;
        zzveVar.getClass();
        zzveVar.zzl(this);
    }

    private final void zzW(int i7) {
        zzU();
        zzwk zzwkVar = this.zzz;
        boolean[] zArr = zzwkVar.zzd;
        if (zArr[i7]) {
            return;
        }
        zzz zzzVarZzb = zzwkVar.zza.zzb(i7).zzb(0);
        this.zzg.zzd(new zzvd(1, zzay.zzb(zzzVarZzb.zzo), zzzVarZzb, 0, null, zzex.zzv(this.zzJ), -9223372036854775807L));
        zArr[i7] = true;
    }

    private final void zzX(int i7) {
        zzU();
        if (this.zzL) {
            if ((!this.zzx || this.zzz.zzb[i7]) && !this.zzt[i7].zzy(false)) {
                this.zzK = 0L;
                this.zzL = false;
                this.zzF = true;
                this.zzJ = 0L;
                this.zzM = 0;
                for (zzwy zzwyVar : this.zzt) {
                    zzwyVar.zzq(false);
                }
                zzve zzveVar = this.zzr;
                zzveVar.getClass();
                zzveVar.zzj(this);
            }
        }
    }

    private final void zzY() {
        zzwg zzwgVar = new zzwg(this, this.zzd, this.zze, this.zzm, this, this.zzn);
        if (this.zzw) {
            zzdd.zzf(zzZ());
            long j = this.zzB;
            if (j != -9223372036854775807L && this.zzK > j) {
                this.zzN = true;
                this.zzK = -9223372036854775807L;
                return;
            }
            zzaeu zzaeuVar = this.zzA;
            zzaeuVar.getClass();
            zzwg.zzf(zzwgVar, zzaeuVar.zzg(this.zzK).zza.zzc, this.zzK);
            for (zzwy zzwyVar : this.zzt) {
                zzwyVar.zzu(this.zzK);
            }
            this.zzK = -9223372036854775807L;
        }
        this.zzM = zzR();
        this.zzl.zza(zzwgVar, this, zzzq.zza(this.zzD));
    }

    private final boolean zzZ() {
        return this.zzK != -9223372036854775807L;
    }

    private final boolean zzaa() {
        return this.zzF || zzZ();
    }

    public static /* bridge */ /* synthetic */ long zzr(zzwl zzwlVar, boolean z3) {
        return zzwlVar.zzS(true);
    }

    @Override // com.google.android.gms.internal.ads.zzady
    public final void zzG() {
        this.zzv = true;
        this.zzq.post(this.zzo);
    }

    public final void zzH() throws IOException {
        this.zzl.zzi(zzzq.zza(this.zzD));
    }

    public final void zzI(int i7) throws IOException {
        this.zzt[i7].zzn();
        zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ void zzJ(zzzv zzzvVar, long j, long j9, boolean z3) {
        zzwg zzwgVar = (zzwg) zzzvVar;
        zzhi zzhiVar = zzwgVar.zzd;
        zzuy zzuyVar = new zzuy(zzwgVar.zzb, zzwgVar.zzl, zzhiVar.zzh(), zzhiVar.zzi(), j, j9, zzhiVar.zzg());
        long unused = zzwgVar.zzb;
        this.zzg.zze(zzuyVar, new zzvd(1, -1, null, 0, null, zzex.zzv(zzwgVar.zzk), zzex.zzv(this.zzB)));
        if (z3) {
            return;
        }
        for (zzwy zzwyVar : this.zzt) {
            zzwyVar.zzq(false);
        }
        if (this.zzH > 0) {
            zzve zzveVar = this.zzr;
            zzveVar.getClass();
            zzveVar.zzj(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ void zzK(zzzv zzzvVar, long j, long j9) {
        zzwg zzwgVar = (zzwg) zzzvVar;
        if (this.zzB == -9223372036854775807L && this.zzA != null) {
            long jZzS = zzS(true);
            long j10 = jZzS == Long.MIN_VALUE ? 0L : jZzS + 10000;
            this.zzB = j10;
            this.zzi.zza(j10, this.zzA, this.zzC);
        }
        zzhi zzhiVar = zzwgVar.zzd;
        zzuy zzuyVar = new zzuy(zzwgVar.zzb, zzwgVar.zzl, zzhiVar.zzh(), zzhiVar.zzi(), j, j9, zzhiVar.zzg());
        long unused = zzwgVar.zzb;
        this.zzg.zzf(zzuyVar, new zzvd(1, -1, null, 0, null, zzex.zzv(zzwgVar.zzk), zzex.zzv(this.zzB)));
        this.zzN = true;
        zzve zzveVar = this.zzr;
        zzveVar.getClass();
        zzveVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ void zzL(zzzv zzzvVar, long j, long j9, int i7) {
        zzwg zzwgVar = (zzwg) zzzvVar;
        zzhi zzhiVar = zzwgVar.zzd;
        this.zzg.zzh(i7 == 0 ? new zzuy(zzwgVar.zzb, zzwgVar.zzl, j) : new zzuy(zzwgVar.zzb, zzwgVar.zzl, zzhiVar.zzh(), zzhiVar.zzi(), j, j9, zzhiVar.zzg()), new zzvd(1, -1, null, 0, null, zzex.zzv(zzwgVar.zzk), zzex.zzv(this.zzB)), i7);
    }

    @Override // com.google.android.gms.internal.ads.zzzw
    public final void zzM() {
        for (zzwy zzwyVar : this.zzt) {
            zzwyVar.zzp();
        }
        this.zzm.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final void zzN(zzz zzzVar) {
        this.zzq.post(this.zzo);
    }

    public final void zzO() {
        if (this.zzw) {
            for (zzwy zzwyVar : this.zzt) {
                zzwyVar.zzo();
            }
        }
        this.zzl.zzj(this);
        this.zzq.removeCallbacksAndMessages(null);
        this.zzr = null;
        this.zzO = true;
    }

    @Override // com.google.android.gms.internal.ads.zzady
    public final void zzP(final zzaeu zzaeuVar) {
        this.zzq.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzwe
            @Override // java.lang.Runnable
            public final void run() {
                zzwl.zzC(this.zza, zzaeuVar);
            }
        });
    }

    public final boolean zzQ(int i7) {
        return !zzaa() && this.zzt[i7].zzy(this.zzN);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zza(long j, zzmi zzmiVar) {
        zzU();
        if (!this.zzA.zzh()) {
            return 0L;
        }
        zzaes zzaesVarZzg = this.zzA.zzg(j);
        zzaev zzaevVar = zzaesVarZzg.zza;
        zzaev zzaevVar2 = zzaesVarZzg.zzb;
        long j9 = zzmiVar.zzc;
        if (j9 == 0) {
            if (zzmiVar.zzd == 0) {
                return j;
            }
            j9 = 0;
        }
        long j10 = zzaevVar.zzb;
        String str = zzex.zza;
        long j11 = j - j9;
        long j12 = zzmiVar.zzd;
        long j13 = j + j12;
        long j14 = j ^ j13;
        long j15 = j12 ^ j13;
        if (((j ^ j9) & (j ^ j11)) < 0) {
            j11 = Long.MIN_VALUE;
        }
        if ((j14 & j15) < 0) {
            j13 = Long.MAX_VALUE;
        }
        boolean z3 = j11 <= j10 && j10 <= j13;
        long j16 = zzaevVar2.zzb;
        boolean z7 = j11 <= j16 && j16 <= j13;
        if (z3 && z7) {
            if (Math.abs(j10 - j) > Math.abs(j16 - j)) {
                return j16;
            }
        } else if (!z3) {
            return z7 ? j16 : j11;
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzb() {
        long jZzS;
        zzU();
        if (this.zzN || this.zzH == 0) {
            return Long.MIN_VALUE;
        }
        if (zzZ()) {
            return this.zzK;
        }
        if (this.zzx) {
            int length = this.zzt.length;
            jZzS = Long.MAX_VALUE;
            for (int i7 = 0; i7 < length; i7++) {
                zzwk zzwkVar = this.zzz;
                if (zzwkVar.zzb[i7] && zzwkVar.zzc[i7] && !this.zzt[i7].zzx()) {
                    jZzS = Math.min(jZzS, this.zzt[i7].zzh());
                }
            }
        } else {
            jZzS = Long.MAX_VALUE;
        }
        if (jZzS == Long.MAX_VALUE) {
            jZzS = zzS(false);
        }
        return jZzS == Long.MIN_VALUE ? this.zzJ : jZzS;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzd() {
        if (this.zzG) {
            this.zzG = false;
        } else {
            if (!this.zzF) {
                return -9223372036854775807L;
            }
            if (!this.zzN && zzR() <= this.zzM) {
                return -9223372036854775807L;
            }
            this.zzF = false;
        }
        return this.zzJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    @Override // com.google.android.gms.internal.ads.zzvf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zze(long r9) {
        /*
            r8 = this;
            r8.zzU()
            com.google.android.gms.internal.ads.zzwk r0 = r8.zzz
            boolean[] r0 = r0.zzb
            com.google.android.gms.internal.ads.zzaeu r1 = r8.zzA
            boolean r1 = r1.zzh()
            r2 = 1
            if (r2 == r1) goto L12
            r9 = 0
        L12:
            r1 = 0
            r8.zzF = r1
            long r2 = r8.zzJ
            r8.zzJ = r9
            boolean r4 = r8.zzZ()
            if (r4 == 0) goto L22
            r8.zzK = r9
            return r9
        L22:
            int r4 = r8.zzD
            r5 = 7
            if (r4 == r5) goto L69
            boolean r4 = r8.zzN
            if (r4 != 0) goto L33
            com.google.android.gms.internal.ads.zzaaa r4 = r8.zzl
            boolean r4 = r4.zzl()
            if (r4 == 0) goto L69
        L33:
            com.google.android.gms.internal.ads.zzwy[] r4 = r8.zzt
            int r4 = r4.length
            r5 = r1
        L37:
            if (r5 >= r4) goto L9b
            com.google.android.gms.internal.ads.zzwy[] r6 = r8.zzt
            r6 = r6[r5]
            int r7 = r6.zzb()
            if (r7 != 0) goto L48
            int r7 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r7 != 0) goto L48
            goto L66
        L48:
            boolean r7 = r8.zzy
            if (r7 == 0) goto L55
            int r7 = r6.zza()
            boolean r6 = r6.zzz(r7)
            goto L5b
        L55:
            boolean r7 = r8.zzN
            boolean r6 = r6.zzA(r9, r7)
        L5b:
            if (r6 != 0) goto L66
            boolean r6 = r0[r5]
            if (r6 != 0) goto L69
            boolean r6 = r8.zzx
            if (r6 != 0) goto L66
            goto L69
        L66:
            int r5 = r5 + 1
            goto L37
        L69:
            r8.zzL = r1
            r8.zzK = r9
            r8.zzN = r1
            r8.zzG = r1
            com.google.android.gms.internal.ads.zzaaa r0 = r8.zzl
            boolean r2 = r0.zzl()
            if (r2 == 0) goto L8a
            com.google.android.gms.internal.ads.zzwy[] r2 = r8.zzt
            int r3 = r2.length
        L7c:
            if (r1 >= r3) goto L86
            r4 = r2[r1]
            r4.zzk()
            int r1 = r1 + 1
            goto L7c
        L86:
            r0.zzg()
            goto L9b
        L8a:
            r0.zzh()
            com.google.android.gms.internal.ads.zzwy[] r0 = r8.zzt
            int r2 = r0.length
            r3 = r1
        L91:
            if (r3 >= r2) goto L9b
            r4 = r0[r3]
            r4.zzq(r1)
            int r3 = r3 + 1
            goto L91
        L9b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwl.zze(long):long");
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzf(zzyw[] zzywVarArr, boolean[] zArr, zzwz[] zzwzVarArr, boolean[] zArr2, long j) {
        zzyw zzywVar;
        zzU();
        zzwk zzwkVar = this.zzz;
        zzxk zzxkVar = zzwkVar.zza;
        boolean[] zArr3 = zzwkVar.zzc;
        int i7 = this.zzH;
        int i9 = 0;
        for (int i10 = 0; i10 < zzywVarArr.length; i10++) {
            zzwz zzwzVar = zzwzVarArr[i10];
            if (zzwzVar != null && (zzywVarArr[i10] == null || !zArr[i10])) {
                int i11 = ((zzwi) zzwzVar).zzb;
                zzdd.zzf(zArr3[i11]);
                this.zzH--;
                zArr3[i11] = false;
                zzwzVarArr[i10] = null;
            }
        }
        boolean z3 = !this.zzE ? j == 0 || this.zzy : i7 != 0;
        for (int i12 = 0; i12 < zzywVarArr.length; i12++) {
            if (zzwzVarArr[i12] == null && (zzywVar = zzywVarArr[i12]) != null) {
                zzdd.zzf(zzywVar.zzh() == 1);
                zzdd.zzf(zzywVar.zze(0) == 0);
                int iZza = zzxkVar.zza(zzywVar.zzc());
                zzdd.zzf(!zArr3[iZza]);
                this.zzH++;
                zArr3[iZza] = true;
                this.zzG = zzywVar.zzb().zzu | this.zzG;
                zzwzVarArr[i12] = new zzwi(this, iZza);
                zArr2[i12] = true;
                if (!z3) {
                    zzwy zzwyVar = this.zzt[iZza];
                    z3 = (zzwyVar.zzb() == 0 || zzwyVar.zzA(j, true)) ? false : true;
                }
            }
        }
        if (this.zzH == 0) {
            this.zzL = false;
            this.zzF = false;
            this.zzG = false;
            zzaaa zzaaaVar = this.zzl;
            if (zzaaaVar.zzl()) {
                zzwy[] zzwyVarArr = this.zzt;
                int length = zzwyVarArr.length;
                while (i9 < length) {
                    zzwyVarArr[i9].zzk();
                    i9++;
                }
                zzaaaVar.zzg();
            } else {
                this.zzN = false;
                for (zzwy zzwyVar2 : this.zzt) {
                    zzwyVar2.zzq(false);
                }
            }
        } else if (z3) {
            j = zze(j);
            while (i9 < zzwzVarArr.length) {
                if (zzwzVarArr[i9] != null) {
                    zArr2[i9] = true;
                }
                i9++;
            }
        }
        this.zzE = true;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final zzxk zzg() {
        zzU();
        return this.zzz.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzh(long j, boolean z3) {
        if (this.zzy) {
            return;
        }
        zzU();
        if (zzZ()) {
            return;
        }
        boolean[] zArr = this.zzz.zzc;
        int length = this.zzt.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.zzt[i7].zzj(j, false, zArr[i7]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzi() throws IOException {
        zzH();
        if (this.zzN && !this.zzw) {
            throw zzaz.zza("Loading finished before preparation is complete.", null);
        }
    }

    public final int zzj(int i7, zzkv zzkvVar, zzhs zzhsVar, int i9) {
        if (zzaa()) {
            return -3;
        }
        zzW(i7);
        int iZze = this.zzt[i7].zze(zzkvVar, zzhsVar, i9, this.zzN);
        if (iZze == -3) {
            zzX(i7);
        }
        return iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzk(zzve zzveVar, long j) {
        this.zzr = zzveVar;
        this.zzn.zzf();
        zzY();
    }

    public final int zzl(int i7, long j) {
        if (zzaa()) {
            return 0;
        }
        zzW(i7);
        zzwy zzwyVar = this.zzt[i7];
        int iZzc = zzwyVar.zzc(j, this.zzN);
        zzwyVar.zzw(iZzc);
        if (iZzc != 0) {
            return iZzc;
        }
        zzX(i7);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final void zzm(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzo(zzla zzlaVar) {
        if (this.zzN) {
            return false;
        }
        zzaaa zzaaaVar = this.zzl;
        if (zzaaaVar.zzk() || this.zzL) {
            return false;
        }
        if (this.zzw && this.zzH == 0) {
            return false;
        }
        boolean zZzf = this.zzn.zzf();
        if (zzaaaVar.zzl()) {
            return zZzf;
        }
        zzY();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzp() {
        return this.zzl.zzl() && this.zzn.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ zzzt zzu(zzzv zzzvVar, long j, long j9, IOException iOException, int i7) {
        long jMin;
        zzzt zzztVarZzb;
        zzaeu zzaeuVar;
        zzwg zzwgVar = (zzwg) zzzvVar;
        zzhi zzhiVar = zzwgVar.zzd;
        zzuy zzuyVar = new zzuy(zzwgVar.zzb, zzwgVar.zzl, zzhiVar.zzh(), zzhiVar.zzi(), j, j9, zzhiVar.zzg());
        long unused = zzwgVar.zzk;
        String str = zzex.zza;
        if ((iOException instanceof zzaz) || (iOException instanceof FileNotFoundException) || (iOException instanceof zzgz) || (iOException instanceof zzzy)) {
            jMin = -9223372036854775807L;
            break;
        }
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof zzgk) && ((zzgk) cause).zza == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i7 - 1) * 1000, 5000);
        if (jMin == -9223372036854775807L) {
            zzztVarZzb = zzaaa.zzb;
        } else {
            int iZzR = zzR();
            boolean z3 = iZzR > this.zzM;
            if (this.zzI || !((zzaeuVar = this.zzA) == null || zzaeuVar.zza() == -9223372036854775807L)) {
                this.zzM = iZzR;
            } else {
                boolean z7 = this.zzw;
                if (!z7 || zzaa()) {
                    this.zzF = z7;
                    this.zzJ = 0L;
                    this.zzM = 0;
                    for (zzwy zzwyVar : this.zzt) {
                        zzwyVar.zzq(false);
                    }
                    zzwg.zzf(zzwgVar, 0L, 0L);
                } else {
                    this.zzL = true;
                    zzztVarZzb = zzaaa.zza;
                }
            }
            zzztVarZzb = zzaaa.zzb(z3, jMin);
        }
        boolean zZzc = zzztVarZzb.zzc();
        this.zzg.zzg(zzuyVar, new zzvd(1, -1, null, 0, null, zzex.zzv(zzwgVar.zzk), zzex.zzv(this.zzB)), iOException, true ^ zZzc);
        if (!zZzc) {
            long unused2 = zzwgVar.zzb;
        }
        return zzztVarZzb;
    }

    public final zzafb zzv() {
        return zzT(new zzwj(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzady
    public final zzafb zzw(int i7, int i9) {
        return zzT(new zzwj(i7, false));
    }
}
