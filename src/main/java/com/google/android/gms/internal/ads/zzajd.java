package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajd implements zzadv {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzz zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzajc zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzady zzI;
    private zzafb[] zzJ;
    private zzafb[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzakr zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzen zzg;
    private final zzen zzh;
    private final zzen zzi;
    private final byte[] zzj;
    private final zzen zzk;
    private final zzags zzl;
    private final zzen zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfz zzp;
    private final zzadj zzq;
    private zzfyq zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzen zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        zzx zzxVar = new zzx();
        zzxVar.zzah(MimeTypes.APPLICATION_EMSG);
        zzb = zzxVar.zzan();
    }

    @Deprecated
    public zzajd() {
        this(zzakr.zza, 32, null, null, zzfyq.zzn(), null);
    }

    private static int zzg(int i7) throws zzaz {
        if (i7 >= 0) {
            return i7;
        }
        throw zzaz.zza("Unexpected negative value: " + i7, null);
    }

    private static Pair zzh(zzen zzenVar, long j) throws zzaz {
        long jZzw;
        long jZzw2;
        zzenVar.zzL(8);
        int iZza = zzaix.zza(zzenVar.zzg());
        zzenVar.zzM(4);
        long jZzu = zzenVar.zzu();
        if (iZza == 0) {
            jZzw = zzenVar.zzu();
            jZzw2 = zzenVar.zzu();
        } else {
            jZzw = zzenVar.zzw();
            jZzw2 = zzenVar.zzw();
        }
        long j9 = jZzw;
        long j10 = jZzw2 + j;
        long jZzu2 = zzex.zzu(j9, 1000000L, jZzu, RoundingMode.DOWN);
        zzenVar.zzM(2);
        int iZzq = zzenVar.zzq();
        int[] iArr = new int[iZzq];
        long[] jArr = new long[iZzq];
        long[] jArr2 = new long[iZzq];
        long[] jArr3 = new long[iZzq];
        long j11 = jZzu2;
        int i7 = 0;
        long j12 = j9;
        while (i7 < iZzq) {
            int iZzg = zzenVar.zzg();
            if ((Integer.MIN_VALUE & iZzg) != 0) {
                throw zzaz.zza("Unhandled indirect reference", null);
            }
            long jZzu3 = zzenVar.zzu();
            iArr[i7] = iZzg & Integer.MAX_VALUE;
            jArr[i7] = j10;
            jArr3[i7] = j11;
            long j13 = j12 + jZzu3;
            long[] jArr4 = jArr3;
            long[] jArr5 = jArr2;
            int i9 = iZzq;
            int[] iArr2 = iArr;
            long jZzu4 = zzex.zzu(j13, 1000000L, jZzu, RoundingMode.DOWN);
            jArr5[i7] = jZzu4 - jArr4[i7];
            zzenVar.zzM(4);
            j10 += (long) iArr2[i7];
            i7++;
            iArr = iArr2;
            jArr2 = jArr5;
            jArr = jArr;
            iZzq = i9;
            jArr3 = jArr4;
            j12 = j13;
            j11 = jZzu4;
        }
        return Pair.create(Long.valueOf(jZzu2), new zzadi(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzs zzj(java.util.List r18) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzj(java.util.List):com.google.android.gms.internal.ads.zzs");
    }

    private final void zzk() {
        this.zzs = 0;
        this.zzv = 0;
    }

    private static void zzl(zzen zzenVar, int i7, zzajr zzajrVar) throws zzaz {
        zzenVar.zzL(i7 + 8);
        int iZzg = zzenVar.zzg();
        int i9 = zzaix.zza;
        if ((iZzg & 1) != 0) {
            throw zzaz.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z3 = (iZzg & 2) != 0;
        int iZzp = zzenVar.zzp();
        if (iZzp == 0) {
            Arrays.fill(zzajrVar.zzl, 0, zzajrVar.zze, false);
            return;
        }
        int i10 = zzajrVar.zze;
        if (iZzp != i10) {
            throw zzaz.zza("Senc sample count " + iZzp + " is different from fragment sample count" + i10, null);
        }
        Arrays.fill(zzajrVar.zzl, 0, iZzp, z3);
        zzajrVar.zza(zzenVar.zza());
        zzen zzenVar2 = zzajrVar.zzn;
        zzenVar.zzH(zzenVar2.zzN(), 0, zzenVar2.zzd());
        zzenVar2.zzL(0);
        zzajrVar.zzo = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x073c, code lost:
    
        zzk();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0740, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzm(long r55) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 1857
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzm(long):void");
    }

    private static final zzaiy zzn(SparseArray sparseArray, int i7) {
        if (sparseArray.size() == 1) {
            return (zzaiy) sparseArray.valueAt(0);
        }
        zzaiy zzaiyVar = (zzaiy) sparseArray.get(i7);
        zzaiyVar.getClass();
        return zzaiyVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f5, code lost:
    
        if (com.google.android.gms.internal.ads.zzay.zzg(r11.zzk, "video/hevc") == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f8, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0200, code lost:
    
        if (((r19 & 126) >> 1) != 39) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0202, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0204, code lost:
    
        r21 = r10;
        r20 = r14;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x020a, code lost:
    
        r27.zzH = r9;
        r8.zzr(r4, r5);
        r27.zzE += r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0214, code lost:
    
        if (r5 <= 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0218, code lost:
    
        if (r27.zzG != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0221, code lost:
    
        if (com.google.android.gms.internal.ads.zzfv.zzj(r7, 4, r5, r3.zzg) == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0223, code lost:
    
        r27.zzG = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0226, code lost:
    
        r14 = r20;
        r10 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0235, code lost:
    
        throw com.google.android.gms.internal.ads.zzaz.zza("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0236, code lost:
    
        r21 = r10;
        r20 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023d, code lost:
    
        if (r27.zzH == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x023f, code lost:
    
        r9 = r27.zzi;
        r9.zzI(r5);
        r28.zzi(r9.zzN(), 0, r27.zzF);
        r8.zzr(r9, r27.zzF);
        r5 = r27.zzF;
        r10 = com.google.android.gms.internal.ads.zzfv.zzc(r9.zzN(), r9.zzd());
        r9.zzL(0);
        r9.zzK(r10);
        r10 = r3.zzg.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x026c, code lost:
    
        if (r10 != (-1)) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x026e, code lost:
    
        r10 = r27.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0274, code lost:
    
        if (r10.zza() == 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0276, code lost:
    
        r10.zze(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x027a, code lost:
    
        r11 = r27.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0280, code lost:
    
        if (r11.zza() == r10) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0282, code lost:
    
        r11.zze(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0285, code lost:
    
        r10 = r27.zzp;
        r10.zzb(r12, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0290, code lost:
    
        if ((r2.zza() & 4) == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0292, code lost:
    
        r10.zzd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0296, code lost:
    
        r5 = r8.zzf(r28, r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029c, code lost:
    
        r27.zzE += r5;
        r27.zzF -= r5;
        r14 = r20;
        r10 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02ad, code lost:
    
        r1 = r2.zza();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02b3, code lost:
    
        if (r27.zzG != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02b5, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02b8, code lost:
    
        r21 = r1;
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02be, code lost:
    
        if (r1 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02c0, code lost:
    
        r24 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02c5, code lost:
    
        r24 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02c7, code lost:
    
        r8.zzt(r12, r21, r27.zzD, 0, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02d4, code lost:
    
        r1 = r27.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02da, code lost:
    
        if (r1.isEmpty() != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02dc, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzajb) r1.removeFirst();
        r3 = r27.zzy;
        r11 = r1.zzc;
        r27.zzy = r3 - r11;
        r3 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02ed, code lost:
    
        if (r1.zzb == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ef, code lost:
    
        r3 = r3 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f0, code lost:
    
        r14 = r3;
        r1 = r27.zzJ;
        r3 = r1.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f5, code lost:
    
        if (r10 >= r3) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02f7, code lost:
    
        r1[r10].zzt(r14, 1, r11, r27.zzy, null);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x030e, code lost:
    
        if (r2.zzl() != false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0310, code lost:
    
        r27.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0313, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0314, code lost:
    
        r27.zzs = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0317, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        r10 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
    
        if (r27.zzs != 3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        r27.zzD = r2.zzb();
        r3 = r2.zzd.zza.zzg.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        if (java.util.Objects.equals(r3, "video/avc") != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        java.util.Objects.equals(r3, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
    
        r27.zzG = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bb, code lost:
    
        if (r2.zzf >= r2.zzi) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bd, code lost:
    
        r28.zzk(r27.zzD);
        r1 = r2.zzf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        if (r1 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c9, code lost:
    
        r3 = r2.zzb;
        r6 = r3.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cf, code lost:
    
        if (r1 == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        r6.zzM(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00da, code lost:
    
        if (r3.zzb(r2.zzf) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dc, code lost:
    
        r6.zzM(r6.zzq() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e8, code lost:
    
        if (r2.zzl() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
    
        r27.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ec, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f5, code lost:
    
        if (r2.zzd.zza.zzh != 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f7, code lost:
    
        r27.zzD -= 8;
        r28.zzk(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010e, code lost:
    
        if ("audio/ac4".equals(r2.zzd.zza.zzg.zzo) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0110, code lost:
    
        r27.zzE = r2.zzc(r27.zzD, 7);
        r3 = r27.zzD;
        r12 = r27.zzk;
        com.google.android.gms.internal.ads.zzacy.zzc(r3, r12);
        r2.zza.zzr(r12, 7);
        r3 = r27.zzE + 7;
        r27.zzE = r3;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012c, code lost:
    
        r8 = 0;
        r3 = r2.zzc(r27.zzD, 0);
        r27.zzE = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0135, code lost:
    
        r27.zzD += r3;
        r27.zzs = 4;
        r27.zzF = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013e, code lost:
    
        r3 = r2.zzd.zza;
        r8 = r2.zza;
        r12 = r2.zze();
        r14 = r3.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014a, code lost:
    
        if (r14 != 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014c, code lost:
    
        r3 = r27.zzE;
        r5 = r27.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0150, code lost:
    
        if (r3 >= r5) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0152, code lost:
    
        r27.zzE += r8.zzf(r28, r5 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015e, code lost:
    
        r4 = r27.zzh;
        r7 = r4.zzN();
        r7[0] = 0;
        r7[1] = 0;
        r7[2] = 0;
        r15 = 4 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0173, code lost:
    
        if (r27.zzE >= r27.zzD) goto L441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0175, code lost:
    
        r5 = r27.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0177, code lost:
    
        if (r5 != 0) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017c, code lost:
    
        if (r27.zzK.length > 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0180, code lost:
    
        if (r27.zzG != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0183, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0185, code lost:
    
        r5 = com.google.android.gms.internal.ads.zzfv.zzb(r3.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if ((r14 + r5) <= (r27.zzD - r27.zzE)) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0197, code lost:
    
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0199, code lost:
    
        r28.zzi(r7, r15, r14 + r5);
        r4.zzL(0);
        r11 = r4.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a6, code lost:
    
        if (r11 < 0) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a8, code lost:
    
        r27.zzF = r11 - r5;
        r11 = r27.zzg;
        r11.zzL(0);
        r8.zzr(r11, 4);
        r27.zzE += 4;
        r27.zzD += r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c1, code lost:
    
        if (r27.zzK.length <= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c3, code lost:
    
        if (r5 <= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c5, code lost:
    
        r11 = r3.zzg;
        r19 = r7[4];
        r9 = r11.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cf, code lost:
    
        if (java.util.Objects.equals(r9, r10) != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d1, code lost:
    
        r20 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d9, code lost:
    
        if (com.google.android.gms.internal.ads.zzay.zzg(r11.zzk, r10) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01dc, code lost:
    
        r21 = r10;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e0, code lost:
    
        r20 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e2, code lost:
    
        r21 = r10;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e7, code lost:
    
        if ((r19 & 31) == 6) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ed, code lost:
    
        if (java.util.Objects.equals(r9, "video/hevc") != false) goto L104;
     */
    @Override // com.google.android.gms.internal.ads.zzadv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r28, com.google.android.gms.internal.ads.zzaer r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1900
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajd.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ List zzd() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zze(zzady zzadyVar) {
        int i7;
        int i9 = this.zzd;
        if ((i9 & 32) == 0) {
            zzadyVar = new zzaku(zzadyVar, this.zzc);
        }
        this.zzI = zzadyVar;
        zzk();
        zzafb[] zzafbVarArr = new zzafb[2];
        this.zzJ = zzafbVarArr;
        int i10 = 100;
        int i11 = 0;
        if ((i9 & 4) != 0) {
            zzafbVarArr[0] = this.zzI.zzw(100, 5);
            i7 = 1;
            i10 = 101;
        } else {
            i7 = 0;
        }
        zzafb[] zzafbVarArr2 = (zzafb[]) zzex.zzQ(this.zzJ, i7);
        this.zzJ = zzafbVarArr2;
        for (zzafb zzafbVar : zzafbVarArr2) {
            zzafbVar.zzm(zzb);
        }
        List list = this.zze;
        this.zzK = new zzafb[list.size()];
        while (i11 < this.zzK.length) {
            zzafb zzafbVarZzw = this.zzI.zzw(i10, 3);
            zzafbVarZzw.zzm((zzz) list.get(i11));
            this.zzK[i11] = zzafbVarZzw;
            i11++;
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((zzajc) sparseArray.valueAt(i7)).zzi();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzc();
        this.zzz = j9;
        this.zzn.clear();
        zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        zzaey zzaeyVarZza = zzajo.zza(zzadwVar);
        this.zzr = zzaeyVarZza != null ? zzfyq.zzo(zzaeyVarZza) : zzfyq.zzn();
        return zzaeyVarZza == null;
    }

    public zzajd(zzakr zzakrVar, int i7, @Nullable zzeu zzeuVar, @Nullable zzajp zzajpVar, List list, @Nullable zzafb zzafbVar) {
        this.zzc = zzakrVar;
        this.zzd = i7;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzags();
        this.zzm = new zzen(16);
        this.zzg = new zzen(zzfv.zza);
        this.zzh = new zzen(6);
        this.zzi = new zzen();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzen(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzfyq.zzn();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzady.zza;
        this.zzJ = new zzafb[0];
        this.zzK = new zzafb[0];
        this.zzp = new zzfz(new zzfy() { // from class: com.google.android.gms.internal.ads.zzaja
            @Override // com.google.android.gms.internal.ads.zzfy
            public final void zza(long j, zzen zzenVar) {
                zzadh.zza(j, zzenVar, this.zza.zzK);
            }
        });
        this.zzq = new zzadj();
        this.zzM = -1L;
    }
}
