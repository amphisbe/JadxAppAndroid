package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ss.ttm.player.C;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwy implements zzafb {
    private boolean zzA;

    @Nullable
    private zzsi zzB;
    private final zzws zza;

    @Nullable
    private final zzsh zzd;

    @Nullable
    private final zzsc zze;

    @Nullable
    private zzww zzf;

    @Nullable
    private zzz zzg;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private boolean zzv;

    @Nullable
    private zzz zzy;
    private final zzwu zzb = new zzwu();
    private int zzh = 1000;
    private long[] zzi = new long[1000];
    private long[] zzj = new long[1000];
    private long[] zzm = new long[1000];
    private int[] zzl = new int[1000];
    private int[] zzk = new int[1000];
    private zzafa[] zzn = new zzafa[1000];
    private final zzxf zzc = new zzxf(new zzdn() { // from class: com.google.android.gms.internal.ads.zzwt
        @Override // com.google.android.gms.internal.ads.zzdn
        public final void zza(Object obj) {
            zzsg zzsgVar = ((zzwv) obj).zzb;
        }
    });
    private long zzs = Long.MIN_VALUE;
    private long zzt = Long.MIN_VALUE;
    private long zzu = Long.MIN_VALUE;
    private boolean zzx = true;
    private boolean zzw = true;
    private boolean zzz = true;

    public zzwy(zzzm zzzmVar, @Nullable zzsh zzshVar, @Nullable zzsc zzscVar) {
        this.zzd = zzshVar;
        this.zze = zzscVar;
        this.zza = new zzws(zzzmVar);
    }

    private final int zzB(int i7, int i9, long j, boolean z3) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9; i11++) {
            long j9 = this.zzm[i7];
            if (j9 > j) {
                break;
            }
            if (!z3 || (this.zzl[i7] & 1) != 0) {
                i10 = i11;
                if (j9 == j) {
                    break;
                }
            }
            i7++;
            if (i7 == this.zzh) {
                i7 = 0;
            }
        }
        return i10;
    }

    private final int zzC(int i7) {
        int i9 = this.zzq + i7;
        int i10 = this.zzh;
        return i9 < i10 ? i9 : i9 - i10;
    }

    private final synchronized int zzD(zzkv zzkvVar, zzhs zzhsVar, boolean z3, boolean z7, zzwu zzwuVar) {
        try {
            zzhsVar.zzd = false;
            if (!zzL()) {
                if (!z7 && !this.zzv) {
                    zzz zzzVar = this.zzy;
                    if (zzzVar == null || (!z3 && zzzVar == this.zzg)) {
                        return -3;
                    }
                    zzI(zzzVar, zzkvVar);
                    return -5;
                }
                zzhsVar.zzc(4);
                zzhsVar.zze = Long.MIN_VALUE;
                return -4;
            }
            zzz zzzVar2 = ((zzwv) this.zzc.zza(this.zzp + this.zzr)).zza;
            if (!z3 && zzzVar2 == this.zzg) {
                int iZzC = zzC(this.zzr);
                if (!zzM(iZzC)) {
                    zzhsVar.zzd = true;
                    return -3;
                }
                zzhsVar.zzc(this.zzl[iZzC]);
                if (this.zzr == this.zzo - 1 && (z7 || this.zzv)) {
                    zzhsVar.zza(C.ENCODING_PCM_A_LAW);
                }
                zzhsVar.zze = this.zzm[iZzC];
                zzwuVar.zza = this.zzk[iZzC];
                zzwuVar.zzb = this.zzj[iZzC];
                zzwuVar.zzc = this.zzn[iZzC];
                return -4;
            }
            zzI(zzzVar2, zzkvVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized long zzE(long j, boolean z3, boolean z7) {
        int i7;
        try {
            int i9 = this.zzo;
            if (i9 != 0) {
                long[] jArr = this.zzm;
                int i10 = this.zzq;
                if (j >= jArr[i10]) {
                    if (z7 && (i7 = this.zzr) != i9) {
                        i9 = i7 + 1;
                    }
                    int iZzB = zzB(i10, i9, j, false);
                    if (iZzB != -1) {
                        return zzG(iZzB);
                    }
                }
            }
            return -1L;
        } finally {
        }
    }

    private final synchronized long zzF() {
        int i7 = this.zzo;
        if (i7 == 0) {
            return -1L;
        }
        return zzG(i7);
    }

    private final long zzG(int i7) {
        long j = this.zzt;
        long jMax = Long.MIN_VALUE;
        if (i7 != 0) {
            int iZzC = zzC(i7 - 1);
            for (int i9 = 0; i9 < i7; i9++) {
                jMax = Math.max(jMax, this.zzm[iZzC]);
                if ((this.zzl[iZzC] & 1) != 0) {
                    break;
                }
                iZzC--;
                if (iZzC == -1) {
                    iZzC = this.zzh - 1;
                }
            }
        }
        this.zzt = Math.max(j, jMax);
        this.zzo -= i7;
        int i10 = this.zzp + i7;
        this.zzp = i10;
        int i11 = this.zzq + i7;
        this.zzq = i11;
        int i12 = this.zzh;
        if (i11 >= i12) {
            this.zzq = i11 - i12;
        }
        int i13 = this.zzr - i7;
        this.zzr = i13;
        if (i13 < 0) {
            this.zzr = 0;
        }
        this.zzc.zze(i10);
        if (this.zzo != 0) {
            return this.zzj[this.zzq];
        }
        int i14 = this.zzq;
        if (i14 == 0) {
            i14 = this.zzh;
        }
        int i15 = i14 - 1;
        return this.zzj[i15] + ((long) this.zzk[i15]);
    }

    private final synchronized void zzH(long j, int i7, long j9, int i9, @Nullable zzafa zzafaVar) {
        try {
            int i10 = this.zzo;
            if (i10 > 0) {
                int iZzC = zzC(i10 - 1);
                zzdd.zzd(this.zzj[iZzC] + ((long) this.zzk[iZzC]) <= j9);
            }
            this.zzv = (536870912 & i7) != 0;
            this.zzu = Math.max(this.zzu, j);
            int iZzC2 = zzC(this.zzo);
            this.zzm[iZzC2] = j;
            this.zzj[iZzC2] = j9;
            this.zzk[iZzC2] = i9;
            this.zzl[iZzC2] = i7;
            this.zzn[iZzC2] = zzafaVar;
            this.zzi[iZzC2] = 0;
            zzxf zzxfVar = this.zzc;
            if (zzxfVar.zzf() || !((zzwv) zzxfVar.zzb()).zza.equals(this.zzy)) {
                zzz zzzVar = this.zzy;
                if (zzzVar == null) {
                    throw null;
                }
                zzxfVar.zzc(this.zzp + this.zzo, new zzwv(zzzVar, this.zzd.zzb(this.zze, zzzVar), null));
            }
            int i11 = this.zzo + 1;
            this.zzo = i11;
            int i12 = this.zzh;
            if (i11 == i12) {
                int i13 = i12 + 1000;
                long[] jArr = new long[i13];
                long[] jArr2 = new long[i13];
                long[] jArr3 = new long[i13];
                int[] iArr = new int[i13];
                int[] iArr2 = new int[i13];
                zzafa[] zzafaVarArr = new zzafa[i13];
                int i14 = this.zzq;
                int i15 = i12 - i14;
                System.arraycopy(this.zzj, i14, jArr2, 0, i15);
                System.arraycopy(this.zzm, this.zzq, jArr3, 0, i15);
                System.arraycopy(this.zzl, this.zzq, iArr, 0, i15);
                System.arraycopy(this.zzk, this.zzq, iArr2, 0, i15);
                System.arraycopy(this.zzn, this.zzq, zzafaVarArr, 0, i15);
                System.arraycopy(this.zzi, this.zzq, jArr, 0, i15);
                int i16 = this.zzq;
                System.arraycopy(this.zzj, 0, jArr2, i15, i16);
                System.arraycopy(this.zzm, 0, jArr3, i15, i16);
                System.arraycopy(this.zzl, 0, iArr, i15, i16);
                System.arraycopy(this.zzk, 0, iArr2, i15, i16);
                System.arraycopy(this.zzn, 0, zzafaVarArr, i15, i16);
                System.arraycopy(this.zzi, 0, jArr, i15, i16);
                this.zzj = jArr2;
                this.zzm = jArr3;
                this.zzl = iArr;
                this.zzk = iArr2;
                this.zzn = zzafaVarArr;
                this.zzi = jArr;
                this.zzq = 0;
                this.zzh = i13;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zzI(zzz zzzVar, zzkv zzkvVar) {
        zzz zzzVar2 = this.zzg;
        zzs zzsVar = zzzVar2 == null ? null : zzzVar2.zzs;
        this.zzg = zzzVar;
        zzs zzsVar2 = zzzVar.zzs;
        zzsh zzshVar = this.zzd;
        zzkvVar.zza = zzzVar.zzc(zzshVar.zza(zzzVar));
        zzkvVar.zzb = this.zzB;
        if (zzzVar2 == null || !Objects.equals(zzsVar, zzsVar2)) {
            zzsi zzsiVarZzc = zzshVar.zzc(this.zze, zzzVar);
            this.zzB = zzsiVarZzc;
            zzkvVar.zzb = zzsiVarZzc;
        }
    }

    private final void zzJ() {
        if (this.zzB != null) {
            this.zzB = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzK() {
        this.zzr = 0;
        this.zza.zzg();
    }

    private final boolean zzL() {
        return this.zzr != this.zzo;
    }

    private final boolean zzM(int i7) {
        if (this.zzB != null) {
            return (this.zzl[i7] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final synchronized boolean zzN(zzz zzzVar) {
        try {
            this.zzx = false;
            if (Objects.equals(zzzVar, this.zzy)) {
                return false;
            }
            zzxf zzxfVar = this.zzc;
            if (zzxfVar.zzf() || !((zzwv) zzxfVar.zzb()).zza.equals(zzzVar)) {
                this.zzy = zzzVar;
            } else {
                this.zzy = ((zzwv) zzxfVar.zzb()).zza;
            }
            boolean z3 = this.zzz;
            zzz zzzVar2 = this.zzy;
            this.zzz = z3 & zzay.zzf(zzzVar2.zzo, zzzVar2.zzk);
            this.zzA = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean zzA(long r11, boolean r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            r10.zzK()     // Catch: java.lang.Throwable -> L40
            int r0 = r10.zzr     // Catch: java.lang.Throwable -> L40
            int r2 = r10.zzC(r0)     // Catch: java.lang.Throwable -> L40
            boolean r1 = r10.zzL()     // Catch: java.lang.Throwable -> L40
            r7 = 0
            if (r1 == 0) goto L60
            long[] r1 = r10.zzm     // Catch: java.lang.Throwable -> L40
            r3 = r1[r2]     // Catch: java.lang.Throwable -> L40
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r1 < 0) goto L60
            long r3 = r10.zzu     // Catch: java.lang.Throwable -> L40
            int r1 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            r8 = 1
            if (r1 <= 0) goto L23
            if (r13 == 0) goto L60
            r13 = r8
        L23:
            boolean r1 = r10.zzz     // Catch: java.lang.Throwable -> L40
            r9 = -1
            if (r1 == 0) goto L49
            int r1 = r10.zzo     // Catch: java.lang.Throwable -> L40
            int r1 = r1 - r0
            r0 = r7
        L2c:
            if (r0 >= r1) goto L44
            long[] r3 = r10.zzm     // Catch: java.lang.Throwable -> L40
            r4 = r3[r2]     // Catch: java.lang.Throwable -> L40
            int r3 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r3 >= 0) goto L42
            int r2 = r2 + 1
            int r3 = r10.zzh     // Catch: java.lang.Throwable -> L40
            if (r2 != r3) goto L3d
            r2 = r7
        L3d:
            int r0 = r0 + 1
            goto L2c
        L40:
            r11 = move-exception
            goto L62
        L42:
            r1 = r0
            goto L54
        L44:
            if (r13 == 0) goto L47
            goto L54
        L47:
            r1 = r9
            goto L54
        L49:
            int r13 = r10.zzo     // Catch: java.lang.Throwable -> L40
            int r3 = r13 - r0
            r6 = 1
            r1 = r10
            r4 = r11
            int r1 = r1.zzB(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L40
        L54:
            if (r1 != r9) goto L57
            goto L60
        L57:
            r10.zzs = r11     // Catch: java.lang.Throwable -> L40
            int r11 = r10.zzr     // Catch: java.lang.Throwable -> L40
            int r11 = r11 + r1
            r10.zzr = r11     // Catch: java.lang.Throwable -> L40
            monitor-exit(r10)
            return r8
        L60:
            monitor-exit(r10)
            return r7
        L62:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L40
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwy.zzA(long, boolean):boolean");
    }

    public final int zza() {
        return this.zzp;
    }

    public final int zzb() {
        return this.zzp + this.zzr;
    }

    public final synchronized int zzc(long j, boolean z3) {
        int i7 = this.zzr;
        int iZzC = zzC(i7);
        if (zzL() && j >= this.zzm[iZzC]) {
            if (j > this.zzu && z3) {
                return this.zzo - i7;
            }
            int iZzB = zzB(iZzC, this.zzo - i7, j, true);
            if (iZzB == -1) {
                return 0;
            }
            return iZzB;
        }
        return 0;
    }

    public final int zzd() {
        return this.zzp + this.zzo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r9 != 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zze(com.google.android.gms.internal.ads.zzkv r9, com.google.android.gms.internal.ads.zzhs r10, int r11, boolean r12) {
        /*
            r8 = this;
            r0 = r11 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r5 = r1
            goto L9
        L7:
            r0 = 0
            r5 = r0
        L9:
            com.google.android.gms.internal.ads.zzwu r0 = r8.zzb
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r0
            int r9 = r2.zzD(r3, r4, r5, r6, r7)
            r12 = -4
            if (r9 != r12) goto L3b
            boolean r9 = r10.zzf()
            if (r9 != 0) goto L2a
            r9 = r11 & 1
            r11 = r11 & 4
            if (r11 != 0) goto L32
            if (r9 == 0) goto L2c
            com.google.android.gms.internal.ads.zzws r9 = r8.zza
            r9.zzd(r10, r0)
        L2a:
            r9 = r12
            goto L3b
        L2c:
            com.google.android.gms.internal.ads.zzws r9 = r8.zza
            r9.zze(r10, r0)
            goto L35
        L32:
            if (r9 == 0) goto L35
            goto L2a
        L35:
            int r9 = r8.zzr
            int r9 = r9 + r1
            r8.zzr = r9
            return r12
        L3b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwy.zze(com.google.android.gms.internal.ads.zzkv, com.google.android.gms.internal.ads.zzhs, int, boolean):int");
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ int zzf(zzl zzlVar, int i7, boolean z3) {
        return zzaez.zza(this, zzlVar, i7, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final int zzg(zzl zzlVar, int i7, boolean z3, int i9) throws IOException {
        return this.zza.zza(zzlVar, i7, z3);
    }

    public final synchronized long zzh() {
        return this.zzu;
    }

    @Nullable
    public final synchronized zzz zzi() {
        if (this.zzx) {
            return null;
        }
        return this.zzy;
    }

    public final void zzj(long j, boolean z3, boolean z7) {
        this.zza.zzc(zzE(j, false, z7));
    }

    public final void zzk() {
        this.zza.zzc(zzF());
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzl(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzm(zzz zzzVar) {
        boolean zZzN = zzN(zzzVar);
        zzww zzwwVar = this.zzf;
        if (zzwwVar == null || !zZzN) {
            return;
        }
        zzwwVar.zzN(zzzVar);
    }

    public final void zzn() throws IOException {
        zzsi zzsiVar = this.zzB;
        if (zzsiVar != null) {
            throw zzsiVar.zza();
        }
    }

    public final void zzo() {
        zzk();
        zzJ();
    }

    public final void zzp() {
        zzq(true);
        zzJ();
    }

    public final void zzq(boolean z3) {
        this.zza.zzf();
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzw = true;
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = false;
        this.zzc.zzd();
        if (z3) {
            this.zzy = null;
            this.zzx = true;
            this.zzz = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzr(zzen zzenVar, int i7) {
        zzaez.zzb(this, zzenVar, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzs(zzen zzenVar, int i7, int i9) {
        this.zza.zzh(zzenVar, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzt(long j, int i7, int i9, int i10, @Nullable zzafa zzafaVar) {
        if (this.zzw) {
            if ((i7 & 1) == 0) {
                return;
            } else {
                this.zzw = false;
            }
        }
        if (this.zzz) {
            if (j < this.zzs) {
                return;
            }
            if ((i7 & 1) == 0) {
                if (!this.zzA) {
                    zzea.zzf("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzy)));
                    this.zzA = true;
                }
                i7 |= 1;
            }
        }
        int i11 = i7;
        zzH(j, i11, (this.zza.zzb() - ((long) i9)) - ((long) i10), i9, zzafaVar);
    }

    public final void zzu(long j) {
        this.zzs = j;
    }

    public final void zzv(@Nullable zzww zzwwVar) {
        this.zzf = zzwwVar;
    }

    public final synchronized void zzw(int i7) {
        boolean z3 = false;
        if (i7 >= 0) {
            try {
                if (this.zzr + i7 <= this.zzo) {
                    z3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzdd.zzd(z3);
        this.zzr += i7;
    }

    public final synchronized boolean zzx() {
        return this.zzv;
    }

    public final synchronized boolean zzy(boolean z3) {
        boolean z7 = true;
        if (zzL()) {
            if (((zzwv) this.zzc.zza(this.zzp + this.zzr)).zza != this.zzg) {
                return true;
            }
            return zzM(zzC(this.zzr));
        }
        if (!z3 && !this.zzv) {
            zzz zzzVar = this.zzy;
            if (zzzVar == null) {
                z7 = false;
            } else if (zzzVar == this.zzg) {
                return false;
            }
        }
        return z7;
    }

    public final synchronized boolean zzz(int i7) {
        zzK();
        int i9 = this.zzp;
        if (i7 >= i9 && i7 <= this.zzo + i9) {
            this.zzs = Long.MIN_VALUE;
            this.zzr = i7 - i9;
            return true;
        }
        return false;
    }
}
