package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.ss.ttm.player.C;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahy implements zzadv {
    private static final byte[] zza = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzb;
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final UUID zze;
    private static final Map zzf;
    private long zzA;
    private boolean zzB;

    @Nullable
    private zzahw zzC;
    private boolean zzD;
    private int zzE;
    private long zzF;
    private boolean zzG;
    private long zzH;
    private long zzI;
    private long zzJ;

    @Nullable
    private zzeb zzK;

    @Nullable
    private zzeb zzL;
    private boolean zzM;
    private boolean zzN;
    private int zzO;
    private long zzP;
    private long zzQ;
    private int zzR;
    private int zzS;
    private int[] zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private int zzX;
    private boolean zzY;
    private long zzZ;
    private int zzaa;
    private int zzab;
    private int zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private int zzag;
    private byte zzah;
    private boolean zzai;
    private zzady zzaj;
    private final zzaht zzak;
    private final zzaia zzg;
    private final SparseArray zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final zzakr zzk;
    private final zzen zzl;
    private final zzen zzm;
    private final zzen zzn;
    private final zzen zzo;
    private final zzen zzp;
    private final zzen zzq;
    private final zzen zzr;
    private final zzen zzs;
    private final zzen zzt;
    private final zzen zzu;
    private ByteBuffer zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        String str = zzex.zza;
        zzb = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzc = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zzd = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zze = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        AbstractC4549a.n(0, 90, "htc_video_rotA-000", "htc_video_rotA-090", map);
        AbstractC4549a.n(180, 270, "htc_video_rotA-180", "htc_video_rotA-270", map);
        zzf = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public zzahy() {
        this(new zzaht(), 2, zzakr.zza);
    }

    private final int zzp(zzadw zzadwVar, zzahw zzahwVar, int i7, boolean z3) throws IOException {
        int i9;
        if ("S_TEXT/UTF8".equals(zzahwVar.zzc)) {
            zzx(zzadwVar, zza, i7);
            int i10 = this.zzab;
            zzw();
            return i10;
        }
        if ("S_TEXT/ASS".equals(zzahwVar.zzc) || "S_TEXT/SSA".equals(zzahwVar.zzc)) {
            zzx(zzadwVar, zzc, i7);
            int i11 = this.zzab;
            zzw();
            return i11;
        }
        if ("S_TEXT/WEBVTT".equals(zzahwVar.zzc)) {
            zzx(zzadwVar, zzd, i7);
            int i12 = this.zzab;
            zzw();
            return i12;
        }
        zzafb zzafbVar = zzahwVar.zzX;
        if (!this.zzad) {
            if (zzahwVar.zzh) {
                this.zzW &= -1073741825;
                if (!this.zzae) {
                    zzen zzenVar = this.zzn;
                    zzadwVar.zzi(zzenVar.zzN(), 0, 1);
                    this.zzaa++;
                    if ((zzenVar.zzN()[0] & ByteCompanionObject.MIN_VALUE) == 128) {
                        throw zzaz.zza("Extension bit is set in signal byte", null);
                    }
                    this.zzah = zzenVar.zzN()[0];
                    this.zzae = true;
                }
                byte b8 = this.zzah;
                if ((b8 & 1) == 1) {
                    int i13 = b8 & 2;
                    this.zzW |= 1073741824;
                    if (!this.zzai) {
                        zzen zzenVar2 = this.zzs;
                        zzadwVar.zzi(zzenVar2.zzN(), 0, 8);
                        this.zzaa += 8;
                        this.zzai = true;
                        zzen zzenVar3 = this.zzn;
                        zzenVar3.zzN()[0] = (byte) ((i13 != 2 ? 0 : 128) | 8);
                        zzenVar3.zzL(0);
                        zzafbVar.zzs(zzenVar3, 1, 1);
                        this.zzab++;
                        zzenVar2.zzL(0);
                        zzafbVar.zzs(zzenVar2, 8, 1);
                        this.zzab += 8;
                    }
                    if (i13 == 2) {
                        if (!this.zzaf) {
                            zzen zzenVar4 = this.zzn;
                            zzadwVar.zzi(zzenVar4.zzN(), 0, 1);
                            this.zzaa++;
                            zzenVar4.zzL(0);
                            this.zzag = zzenVar4.zzm();
                            this.zzaf = true;
                        }
                        int i14 = this.zzag * 4;
                        zzen zzenVar5 = this.zzn;
                        zzenVar5.zzI(i14);
                        zzadwVar.zzi(zzenVar5.zzN(), 0, i14);
                        this.zzaa += i14;
                        int i15 = (this.zzag >> 1) + 1;
                        int i16 = (i15 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzv;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.zzv = ByteBuffer.allocate(i16);
                        }
                        this.zzv.position(0);
                        this.zzv.putShort((short) i15);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i9 = this.zzag;
                            if (i17 >= i9) {
                                break;
                            }
                            int iZzp = zzenVar5.zzp();
                            int i19 = iZzp - i18;
                            if (i17 % 2 == 0) {
                                this.zzv.putShort((short) i19);
                            } else {
                                this.zzv.putInt(i19);
                            }
                            i17++;
                            i18 = iZzp;
                        }
                        int i20 = (i7 - this.zzaa) - i18;
                        if ((i9 & 1) == 1) {
                            this.zzv.putInt(i20);
                        } else {
                            this.zzv.putShort((short) i20);
                            this.zzv.putInt(0);
                        }
                        zzen zzenVar6 = this.zzt;
                        zzenVar6.zzJ(this.zzv.array(), i16);
                        zzafbVar.zzs(zzenVar6, i16, 1);
                        this.zzab += i16;
                    }
                }
            } else {
                byte[] bArr = zzahwVar.zzi;
                if (bArr != null) {
                    this.zzq.zzJ(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(zzahwVar.zzc) ? zzahwVar.zzg > 0 : z3) {
                this.zzW |= C.ENCODING_PCM_MU_LAW;
                this.zzu.zzI(0);
                int iZzd = (this.zzq.zzd() + i7) - this.zzaa;
                zzen zzenVar7 = this.zzn;
                zzenVar7.zzI(4);
                zzenVar7.zzN()[0] = (byte) ((iZzd >> 24) & 255);
                zzenVar7.zzN()[1] = (byte) ((iZzd >> 16) & 255);
                zzenVar7.zzN()[2] = (byte) ((iZzd >> 8) & 255);
                zzenVar7.zzN()[3] = (byte) (iZzd & 255);
                zzafbVar.zzs(zzenVar7, 4, 2);
                this.zzab += 4;
            }
            this.zzad = true;
        }
        zzen zzenVar8 = this.zzq;
        int iZzd2 = zzenVar8.zzd() + i7;
        if (!"V_MPEG4/ISO/AVC".equals(zzahwVar.zzc) && !"V_MPEGH/ISO/HEVC".equals(zzahwVar.zzc)) {
            if (zzahwVar.zzU != null) {
                zzdd.zzf(zzenVar8.zzd() == 0);
                zzahwVar.zzU.zzd(zzadwVar);
            }
            while (true) {
                int i21 = this.zzaa;
                if (i21 >= iZzd2) {
                    break;
                }
                int iZzq = zzq(zzadwVar, zzafbVar, iZzd2 - i21);
                this.zzaa += iZzq;
                this.zzab += iZzq;
            }
        } else {
            zzen zzenVar9 = this.zzm;
            byte[] bArrZzN = zzenVar9.zzN();
            bArrZzN[0] = 0;
            bArrZzN[1] = 0;
            bArrZzN[2] = 0;
            int i22 = zzahwVar.zzY;
            int i23 = 4 - i22;
            while (this.zzaa < iZzd2) {
                int i24 = this.zzac;
                if (i24 == 0) {
                    int iMin = Math.min(i22, zzenVar8.zza());
                    zzadwVar.zzi(bArrZzN, i23 + iMin, i22 - iMin);
                    if (iMin > 0) {
                        zzenVar8.zzH(bArrZzN, i23, iMin);
                    }
                    this.zzaa += i22;
                    zzenVar9.zzL(0);
                    this.zzac = zzenVar9.zzp();
                    zzen zzenVar10 = this.zzl;
                    zzenVar10.zzL(0);
                    zzafbVar.zzr(zzenVar10, 4);
                    this.zzab += 4;
                } else {
                    int iZzq2 = zzq(zzadwVar, zzafbVar, i24);
                    this.zzaa += iZzq2;
                    this.zzab += iZzq2;
                    this.zzac -= iZzq2;
                }
            }
        }
        if ("A_VORBIS".equals(zzahwVar.zzc)) {
            zzen zzenVar11 = this.zzo;
            zzenVar11.zzL(0);
            zzafbVar.zzr(zzenVar11, 4);
            this.zzab += 4;
        }
        int i25 = this.zzab;
        zzw();
        return i25;
    }

    private final int zzq(zzadw zzadwVar, zzafb zzafbVar, int i7) throws IOException {
        zzen zzenVar = this.zzq;
        int iZza = zzenVar.zza();
        if (iZza <= 0) {
            return zzafbVar.zzf(zzadwVar, i7, false);
        }
        int iMin = Math.min(i7, iZza);
        zzafbVar.zzr(zzenVar, iMin);
        return iMin;
    }

    private final long zzr(long j) throws zzaz {
        long j9 = this.zzy;
        if (j9 != -9223372036854775807L) {
            return zzex.zzu(j, j9, 1000L, RoundingMode.DOWN);
        }
        throw zzaz.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private final void zzs(int i7) throws zzaz {
        if (this.zzK == null || this.zzL == null) {
            throw zzaz.zza("Element " + i7 + " must be in a Cues", null);
        }
    }

    private final void zzt(int i7) throws zzaz {
        if (this.zzC != null) {
            return;
        }
        throw zzaz.zza("Element " + i7 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzu(com.google.android.gms.internal.ads.zzahw r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahy.zzu(com.google.android.gms.internal.ads.zzahw, long, int, int, int):void");
    }

    private final void zzv(zzadw zzadwVar, int i7) throws IOException {
        zzen zzenVar = this.zzn;
        if (zzenVar.zzd() >= i7) {
            return;
        }
        if (zzenVar.zzb() < i7) {
            int iZzb = zzenVar.zzb();
            zzenVar.zzF(Math.max(iZzb + iZzb, i7));
        }
        zzadwVar.zzi(zzenVar.zzN(), zzenVar.zzd(), i7 - zzenVar.zzd());
        zzenVar.zzK(i7);
    }

    private final void zzw() {
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = 0;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = false;
        this.zzag = 0;
        this.zzah = (byte) 0;
        this.zzai = false;
        this.zzq.zzI(0);
    }

    private final void zzx(zzadw zzadwVar, byte[] bArr, int i7) throws IOException {
        int length = bArr.length;
        int i9 = length + i7;
        zzen zzenVar = this.zzr;
        if (zzenVar.zzb() < i9) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i9 + i7);
            zzenVar.zzJ(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzenVar.zzN(), 0, length);
        }
        zzadwVar.zzi(zzenVar.zzN(), length, i7);
        zzenVar.zzL(0);
        zzenVar.zzK(i9);
    }

    private static byte[] zzy(long j, String str, long j9) {
        zzdd.zzd(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i7 = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i7);
        long j10 = j - (((long) i7) * 3600000000L);
        int i9 = (int) (j10 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i9);
        long j11 = j10 - (((long) i9) * 60000000);
        int i10 = (int) (j11 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i10), Integer.valueOf((int) ((j11 - (((long) i10) * 1000000)) / j9)));
        String str3 = zzex.zza;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    private static int[] zzz(@Nullable int[] iArr, int i7) {
        if (iArr == null) {
            return new int[i7];
        }
        int length = iArr.length;
        return length >= i7 ? iArr : new int[Math.max(length + length, i7)];
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(zzadw zzadwVar, zzaer zzaerVar) throws IOException {
        int i7 = 0;
        this.zzN = false;
        while (!this.zzN) {
            if (this.zzak.zzc(zzadwVar)) {
                long jZzf = zzadwVar.zzf();
                if (this.zzG) {
                    this.zzI = jZzf;
                    zzaerVar.zza = this.zzH;
                    this.zzG = false;
                    return 1;
                }
                if (this.zzD) {
                    long j = this.zzI;
                    if (j != -1) {
                        zzaerVar.zza = j;
                        this.zzI = -1L;
                        return 1;
                    }
                }
            } else {
                while (true) {
                    SparseArray sparseArray = this.zzh;
                    if (i7 >= sparseArray.size()) {
                        return -1;
                    }
                    zzahw zzahwVar = (zzahw) sparseArray.valueAt(i7);
                    zzahwVar.zzX.getClass();
                    zzafc zzafcVar = zzahwVar.zzU;
                    if (zzafcVar != null) {
                        zzafcVar.zza(zzahwVar.zzX, zzahwVar.zzj);
                    }
                    i7++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ List zzd() {
        return zzfyq.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zze(zzady zzadyVar) {
        if (this.zzj) {
            zzadyVar = new zzaku(zzadyVar, this.zzk);
        }
        this.zzaj = zzadyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        this.zzJ = -9223372036854775807L;
        int i7 = 0;
        this.zzO = 0;
        this.zzak.zzb();
        this.zzg.zze();
        zzw();
        while (true) {
            SparseArray sparseArray = this.zzh;
            if (i7 >= sparseArray.size()) {
                return;
            }
            zzafc zzafcVar = ((zzahw) sparseArray.valueAt(i7)).zzU;
            if (zzafcVar != null) {
                zzafcVar.zzb();
            }
            i7++;
        }
    }

    public final void zzh(int i7, int i9, zzadw zzadwVar) throws IOException {
        zzahw zzahwVar;
        int i10;
        zzahw zzahwVar2;
        zzahw zzahwVar3;
        long j;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = i7;
        int i16 = 1;
        int i17 = 0;
        if (i15 != 161 && i15 != 163) {
            if (i15 == 165) {
                if (this.zzO != 2) {
                    return;
                }
                zzahw zzahwVar4 = (zzahw) this.zzh.get(this.zzU);
                if (this.zzX != 4 || !"V_VP9".equals(zzahwVar4.zzc)) {
                    zzadwVar.zzk(i9);
                    return;
                }
                zzen zzenVar = this.zzu;
                zzenVar.zzI(i9);
                zzadwVar.zzi(zzenVar.zzN(), 0, i9);
                return;
            }
            if (i15 == 16877) {
                zzt(i7);
                zzahw zzahwVar5 = this.zzC;
                if (zzahwVar5.zzZ != 1685485123 && zzahwVar5.zzZ != 1685480259) {
                    zzadwVar.zzk(i9);
                    return;
                }
                byte[] bArr = new byte[i9];
                zzahwVar5.zzO = bArr;
                zzadwVar.zzi(bArr, 0, i9);
                return;
            }
            if (i15 == 16981) {
                zzt(i7);
                byte[] bArr2 = new byte[i9];
                this.zzC.zzi = bArr2;
                zzadwVar.zzi(bArr2, 0, i9);
                return;
            }
            if (i15 == 18402) {
                byte[] bArr3 = new byte[i9];
                zzadwVar.zzi(bArr3, 0, i9);
                zzt(i7);
                this.zzC.zzj = new zzafa(1, bArr3, 0, 0);
                return;
            }
            if (i15 == 21419) {
                zzen zzenVar2 = this.zzp;
                Arrays.fill(zzenVar2.zzN(), (byte) 0);
                zzadwVar.zzi(zzenVar2.zzN(), 4 - i9, i9);
                zzenVar2.zzL(0);
                this.zzE = (int) zzenVar2.zzu();
                return;
            }
            if (i15 == 25506) {
                zzt(i7);
                byte[] bArr4 = new byte[i9];
                this.zzC.zzk = bArr4;
                zzadwVar.zzi(bArr4, 0, i9);
                return;
            }
            if (i15 != 30322) {
                throw zzaz.zza("Unexpected id: " + i15, null);
            }
            zzt(i7);
            byte[] bArr5 = new byte[i9];
            this.zzC.zzw = bArr5;
            zzadwVar.zzi(bArr5, 0, i9);
            return;
        }
        int i18 = 8;
        if (this.zzO == 0) {
            zzaia zzaiaVar = this.zzg;
            this.zzU = (int) zzaiaVar.zzd(zzadwVar, false, true, 8);
            this.zzV = zzaiaVar.zza();
            this.zzQ = -9223372036854775807L;
            this.zzO = 1;
            this.zzn.zzI(0);
        }
        zzahw zzahwVar6 = (zzahw) this.zzh.get(this.zzU);
        if (zzahwVar6 == null) {
            zzadwVar.zzk(i9 - this.zzV);
            this.zzO = 0;
            return;
        }
        zzahwVar6.zzX.getClass();
        if (this.zzO == 1) {
            zzv(zzadwVar, 3);
            zzen zzenVar3 = this.zzn;
            int i19 = (zzenVar3.zzN()[2] & 6) >> 1;
            if (i19 == 0) {
                this.zzS = 1;
                int[] iArrZzz = zzz(this.zzT, 1);
                this.zzT = iArrZzz;
                iArrZzz[0] = (i9 - this.zzV) - 3;
            } else {
                zzv(zzadwVar, 4);
                int i20 = (zzenVar3.zzN()[3] & 255) + 1;
                this.zzS = i20;
                int[] iArrZzz2 = zzz(this.zzT, i20);
                this.zzT = iArrZzz2;
                if (i19 == 2) {
                    int i21 = (i9 - this.zzV) - 4;
                    int i22 = this.zzS;
                    Arrays.fill(iArrZzz2, 0, i22, i21 / i22);
                } else {
                    if (i19 != 1) {
                        if (i19 != 3) {
                            throw zzaz.zza("Unexpected lacing value: 2", null);
                        }
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 4;
                        while (true) {
                            int i26 = this.zzS - 1;
                            if (i23 >= i26) {
                                zzahwVar2 = zzahwVar6;
                                this.zzT[i26] = ((i9 - this.zzV) - i25) - i24;
                                break;
                            }
                            this.zzT[i23] = i17;
                            int i27 = i25 + 1;
                            zzv(zzadwVar, i27);
                            if (zzenVar3.zzN()[i25] == 0) {
                                throw zzaz.zza("No valid varint length mask found", null);
                            }
                            int i28 = i17;
                            while (true) {
                                if (i28 >= i18) {
                                    zzahwVar3 = zzahwVar6;
                                    j = 0;
                                    break;
                                }
                                int i29 = i16 << (7 - i28);
                                if ((zzenVar3.zzN()[i25] & i29) != 0) {
                                    i27 += i28;
                                    zzv(zzadwVar, i27);
                                    j = zzenVar3.zzN()[i25] & 255 & (~i29);
                                    int i30 = i25 + 1;
                                    while (i30 < i27) {
                                        j = (j << i18) | ((long) (zzenVar3.zzN()[i30] & 255));
                                        i30++;
                                        zzahwVar6 = zzahwVar6;
                                        i18 = 8;
                                    }
                                    zzahwVar3 = zzahwVar6;
                                    if (i23 > 0) {
                                        j -= (1 << ((i28 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i28++;
                                    i16 = 1;
                                    i18 = 8;
                                }
                            }
                            i25 = i27;
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int[] iArr = this.zzT;
                            int i31 = (int) j;
                            if (i23 != 0) {
                                i31 += iArr[i23 - 1];
                            }
                            iArr[i23] = i31;
                            i24 += i31;
                            i23++;
                            zzahwVar6 = zzahwVar3;
                            i16 = 1;
                            i17 = 0;
                            i18 = 8;
                        }
                        throw zzaz.zza("EBML lacing sample size out of range.", null);
                    }
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 4;
                    while (true) {
                        i11 = this.zzS - 1;
                        if (i32 >= i11) {
                            break;
                        }
                        this.zzT[i32] = 0;
                        while (true) {
                            i12 = i34 + 1;
                            zzv(zzadwVar, i12);
                            int i35 = zzenVar3.zzN()[i34] & 255;
                            int[] iArr2 = this.zzT;
                            i13 = iArr2[i32] + i35;
                            iArr2[i32] = i13;
                            if (i35 != 255) {
                                break;
                            } else {
                                i34 = i12;
                            }
                        }
                        i33 += i13;
                        i32++;
                        i34 = i12;
                    }
                    this.zzT[i11] = ((i9 - this.zzV) - i34) - i33;
                }
            }
            zzahwVar2 = zzahwVar6;
            this.zzP = this.zzJ + zzr((zzenVar3.zzN()[0] << 8) | (zzenVar3.zzN()[1] & 255));
            zzahwVar = zzahwVar2;
            if (zzahwVar.zze == 2) {
                i14 = 1;
                this.zzW = i14;
                this.zzO = 2;
                this.zzR = 0;
                i10 = 163;
            } else {
                if (i15 == 163) {
                    if ((zzenVar3.zzN()[2] & ByteCompanionObject.MIN_VALUE) == 128) {
                        i15 = 163;
                        i14 = 1;
                        this.zzW = i14;
                        this.zzO = 2;
                        this.zzR = 0;
                        i10 = 163;
                    } else {
                        i15 = 163;
                    }
                }
                i14 = 0;
                this.zzW = i14;
                this.zzO = 2;
                this.zzR = 0;
                i10 = 163;
            }
        } else {
            zzahwVar = zzahwVar6;
            i10 = 163;
        }
        if (i15 == i10) {
            while (true) {
                int i36 = this.zzR;
                if (i36 >= this.zzS) {
                    this.zzO = 0;
                    return;
                }
                zzu(zzahwVar, ((long) ((this.zzR * zzahwVar.zzf) / 1000)) + this.zzP, this.zzW, zzp(zzadwVar, zzahwVar, this.zzT[i36], false), 0);
                this.zzR++;
            }
        } else {
            while (true) {
                int i37 = this.zzR;
                if (i37 >= this.zzS) {
                    return;
                }
                int[] iArr3 = this.zzT;
                iArr3[i37] = zzp(zzadwVar, zzahwVar, iArr3[i37], true);
                this.zzR++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        return new zzahz().zza(zzadwVar);
    }

    public final void zzj(int i7) throws zzaz {
        int i9;
        zzaeu zzaetVar;
        int i10;
        zzdd.zzb(this.zzaj);
        int i11 = 0;
        if (i7 == 160) {
            if (this.zzO == 2) {
                zzahw zzahwVar = (zzahw) this.zzh.get(this.zzU);
                zzahwVar.zzX.getClass();
                if (this.zzZ > 0 && "A_OPUS".equals(zzahwVar.zzc)) {
                    zzen zzenVar = this.zzu;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzZ).array();
                    zzenVar.zzJ(bArrArray, bArrArray.length);
                }
                int i12 = 0;
                for (int i13 = 0; i13 < this.zzS; i13++) {
                    i12 += this.zzT[i13];
                }
                int i14 = 0;
                while (i14 < this.zzS) {
                    long j = this.zzP + ((long) ((zzahwVar.zzf * i14) / 1000));
                    int i15 = this.zzW;
                    if (i14 == 0) {
                        if (!this.zzY) {
                            i15 |= 1;
                        }
                        i9 = 0;
                    } else {
                        i9 = i14;
                    }
                    int i16 = this.zzT[i9];
                    int i17 = i12 - i16;
                    zzu(zzahwVar, j, i15, i16, i17);
                    i14 = i9 + 1;
                    i12 = i17;
                }
                this.zzO = 0;
                return;
            }
            return;
        }
        if (i7 != 174) {
            if (i7 == 19899) {
                int i18 = this.zzE;
                if (i18 != -1) {
                    long j9 = this.zzF;
                    if (j9 != -1) {
                        if (i18 == 475249515) {
                            this.zzH = j9;
                            return;
                        }
                        return;
                    }
                }
                throw zzaz.zza("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i7 == 25152) {
                zzt(i7);
                zzahw zzahwVar2 = this.zzC;
                if (zzahwVar2.zzh) {
                    if (zzahwVar2.zzj == null) {
                        throw zzaz.zza("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    zzahwVar2.zzl = new zzs(null, new zzr(zzh.zza, null, "video/webm", this.zzC.zzj.zzb));
                    return;
                }
                return;
            }
            if (i7 == 28032) {
                zzt(i7);
                zzahw zzahwVar3 = this.zzC;
                if (zzahwVar3.zzh && zzahwVar3.zzi != null) {
                    throw zzaz.zza("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i7 == 357149030) {
                if (this.zzy == -9223372036854775807L) {
                    this.zzy = 1000000L;
                }
                long j10 = this.zzz;
                if (j10 != -9223372036854775807L) {
                    this.zzA = zzr(j10);
                    return;
                }
                return;
            }
            if (i7 == 374648427) {
                if (this.zzh.size() == 0) {
                    throw zzaz.zza("No valid tracks were found", null);
                }
                this.zzaj.zzG();
                return;
            }
            if (i7 != 475249515) {
                return;
            }
            if (!this.zzD) {
                zzady zzadyVar = this.zzaj;
                zzeb zzebVar = this.zzK;
                zzeb zzebVar2 = this.zzL;
                if (this.zzx == -1 || this.zzA == -9223372036854775807L || zzebVar == null || zzebVar.zza() == 0 || zzebVar2 == null || zzebVar2.zza() != zzebVar.zza()) {
                    zzaetVar = new zzaet(this.zzA, 0L);
                } else {
                    int iZza = zzebVar.zza();
                    int[] iArrCopyOf = new int[iZza];
                    long[] jArrCopyOf = new long[iZza];
                    long[] jArrCopyOf2 = new long[iZza];
                    long[] jArrCopyOf3 = new long[iZza];
                    for (int i19 = 0; i19 < iZza; i19++) {
                        jArrCopyOf3[i19] = zzebVar.zzb(i19);
                        jArrCopyOf[i19] = zzebVar2.zzb(i19) + this.zzx;
                    }
                    while (true) {
                        i10 = iZza - 1;
                        if (i11 >= i10) {
                            break;
                        }
                        int i20 = i11 + 1;
                        iArrCopyOf[i11] = (int) (jArrCopyOf[i20] - jArrCopyOf[i11]);
                        jArrCopyOf2[i11] = jArrCopyOf3[i20] - jArrCopyOf3[i11];
                        i11 = i20;
                    }
                    int i21 = i10;
                    while (i21 > 0 && jArrCopyOf3[i21] > this.zzA) {
                        i21--;
                    }
                    iArrCopyOf[i21] = (int) ((this.zzx + this.zzw) - jArrCopyOf[i21]);
                    jArrCopyOf2[i21] = this.zzA - jArrCopyOf3[i21];
                    if (i21 < i10) {
                        zzea.zzf("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                        int i22 = i21 + 1;
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i22);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i22);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i22);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i22);
                    }
                    zzaetVar = new zzadi(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                zzadyVar.zzP(zzaetVar);
                this.zzD = true;
            }
            this.zzK = null;
            this.zzL = null;
            return;
        }
        zzahw zzahwVar4 = this.zzC;
        zzdd.zzb(zzahwVar4);
        String str = zzahwVar4.zzc;
        if (str == null) {
            throw zzaz.zza("CodecId is missing in TrackEntry element", null);
        }
        switch (str) {
            case "V_VP8":
            case "V_VP9":
            case "V_AV1":
            case "V_MPEG2":
            case "V_MPEG4/ISO/SP":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/AVC":
            case "V_MPEGH/ISO/HEVC":
            case "V_MS/VFW/FOURCC":
            case "V_THEORA":
            case "A_OPUS":
            case "A_VORBIS":
            case "A_AAC":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "A_AC3":
            case "A_EAC3":
            case "A_TRUEHD":
            case "A_DTS":
            case "A_DTS/EXPRESS":
            case "A_DTS/LOSSLESS":
            case "A_FLAC":
            case "A_MS/ACM":
            case "A_PCM/INT/LIT":
            case "A_PCM/INT/BIG":
            case "A_PCM/FLOAT/IEEE":
            case "S_TEXT/UTF8":
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
            case "S_TEXT/WEBVTT":
            case "S_VOBSUB":
            case "S_HDMV/PGS":
            case "S_DVBSUB":
                zzahwVar4.zze(this.zzaj, zzahwVar4.zzd);
                this.zzh.put(zzahwVar4.zzd, zzahwVar4);
                break;
        }
        this.zzC = null;
    }

    public final void zzk(int i7, double d9) throws zzaz {
        if (i7 == 181) {
            zzt(i7);
            this.zzC.zzR = (int) d9;
            return;
        }
        if (i7 == 17545) {
            this.zzz = (long) d9;
            return;
        }
        switch (i7) {
            case 21969:
                zzt(i7);
                this.zzC.zzE = (float) d9;
                break;
            case 21970:
                zzt(i7);
                this.zzC.zzF = (float) d9;
                break;
            case 21971:
                zzt(i7);
                this.zzC.zzG = (float) d9;
                break;
            case 21972:
                zzt(i7);
                this.zzC.zzH = (float) d9;
                break;
            case 21973:
                zzt(i7);
                this.zzC.zzI = (float) d9;
                break;
            case 21974:
                zzt(i7);
                this.zzC.zzJ = (float) d9;
                break;
            case 21975:
                zzt(i7);
                this.zzC.zzK = (float) d9;
                break;
            case 21976:
                zzt(i7);
                this.zzC.zzL = (float) d9;
                break;
            case 21977:
                zzt(i7);
                this.zzC.zzM = (float) d9;
                break;
            case 21978:
                zzt(i7);
                this.zzC.zzN = (float) d9;
                break;
            default:
                switch (i7) {
                    case 30323:
                        zzt(i7);
                        this.zzC.zzt = (float) d9;
                        break;
                    case 30324:
                        zzt(i7);
                        this.zzC.zzu = (float) d9;
                        break;
                    case 30325:
                        zzt(i7);
                        this.zzC.zzv = (float) d9;
                        break;
                }
                break;
        }
    }

    public final void zzl(int i7, long j) throws zzaz {
        boolean z3;
        if (i7 == 20529) {
            if (j == 0) {
                return;
            }
            throw zzaz.zza("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i7 == 20530) {
            if (j == 1) {
                return;
            }
            throw zzaz.zza("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i7) {
            case 131:
                zzt(i7);
                this.zzC.zze = (int) j;
                return;
            case 136:
                z3 = j == 1;
                zzt(i7);
                this.zzC.zzW = z3;
                return;
            case 155:
                this.zzQ = zzr(j);
                return;
            case 159:
                zzt(i7);
                this.zzC.zzP = (int) j;
                return;
            case 176:
                zzt(i7);
                this.zzC.zzm = (int) j;
                return;
            case 179:
                zzs(i7);
                this.zzK.zzc(zzr(j));
                return;
            case 186:
                zzt(i7);
                this.zzC.zzn = (int) j;
                return;
            case 215:
                zzt(i7);
                this.zzC.zzd = (int) j;
                return;
            case 231:
                this.zzJ = zzr(j);
                return;
            case 238:
                this.zzX = (int) j;
                return;
            case 241:
                if (this.zzM) {
                    return;
                }
                zzs(i7);
                this.zzL.zzc(j);
                this.zzM = true;
                return;
            case 251:
                this.zzY = true;
                return;
            case 16871:
                zzt(i7);
                this.zzC.zzZ = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw zzaz.zza("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw zzaz.zza("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw zzaz.zza("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw zzaz.zza("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw zzaz.zza("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                this.zzF = j + this.zzx;
                return;
            case 21432:
                int i9 = (int) j;
                zzt(i7);
                if (i9 == 0) {
                    this.zzC.zzx = 0;
                    return;
                }
                if (i9 == 1) {
                    this.zzC.zzx = 2;
                    return;
                } else if (i9 == 3) {
                    this.zzC.zzx = 1;
                    return;
                } else {
                    if (i9 != 15) {
                        return;
                    }
                    this.zzC.zzx = 3;
                    return;
                }
            case 21680:
                zzt(i7);
                this.zzC.zzp = (int) j;
                return;
            case 21682:
                zzt(i7);
                this.zzC.zzr = (int) j;
                return;
            case 21690:
                zzt(i7);
                this.zzC.zzq = (int) j;
                return;
            case 21930:
                z3 = j == 1;
                zzt(i7);
                this.zzC.zzV = z3;
                return;
            case 21938:
                zzt(i7);
                zzahw zzahwVar = this.zzC;
                zzahwVar.zzy = true;
                zzahwVar.zzo = (int) j;
                return;
            case 21998:
                zzt(i7);
                this.zzC.zzg = (int) j;
                return;
            case 22186:
                zzt(i7);
                this.zzC.zzS = j;
                return;
            case 22203:
                zzt(i7);
                this.zzC.zzT = j;
                return;
            case 25188:
                zzt(i7);
                this.zzC.zzQ = (int) j;
                return;
            case 30114:
                this.zzZ = j;
                return;
            case 30321:
                int i10 = (int) j;
                zzt(i7);
                if (i10 == 0) {
                    this.zzC.zzs = 0;
                    return;
                }
                if (i10 == 1) {
                    this.zzC.zzs = 1;
                    return;
                } else if (i10 == 2) {
                    this.zzC.zzs = 2;
                    return;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    this.zzC.zzs = 3;
                    return;
                }
            case 2352003:
                zzt(i7);
                this.zzC.zzf = (int) j;
                return;
            case 2807729:
                this.zzy = j;
                return;
            default:
                switch (i7) {
                    case 21945:
                        int i11 = (int) j;
                        zzt(i7);
                        if (i11 == 1) {
                            this.zzC.zzB = 2;
                            return;
                        } else {
                            if (i11 != 2) {
                                return;
                            }
                            this.zzC.zzB = 1;
                            return;
                        }
                    case 21946:
                        zzt(i7);
                        int iZzb = zzk.zzb((int) j);
                        if (iZzb != -1) {
                            this.zzC.zzA = iZzb;
                            return;
                        }
                        return;
                    case 21947:
                        zzt(i7);
                        this.zzC.zzy = true;
                        int iZza = zzk.zza((int) j);
                        if (iZza != -1) {
                            this.zzC.zzz = iZza;
                            return;
                        }
                        return;
                    case 21948:
                        zzt(i7);
                        this.zzC.zzC = (int) j;
                        return;
                    case 21949:
                        zzt(i7);
                        this.zzC.zzD = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void zzm(int i7, long j, long j9) throws zzaz {
        zzdd.zzb(this.zzaj);
        if (i7 == 160) {
            this.zzY = false;
            this.zzZ = 0L;
            return;
        }
        if (i7 == 174) {
            zzahw zzahwVar = new zzahw();
            this.zzC = zzahwVar;
            zzahwVar.zza = this.zzB;
            return;
        }
        if (i7 == 187) {
            this.zzM = false;
            return;
        }
        if (i7 == 19899) {
            this.zzE = -1;
            this.zzF = -1L;
            return;
        }
        if (i7 == 20533) {
            zzt(i7);
            this.zzC.zzh = true;
            return;
        }
        if (i7 == 21968) {
            zzt(i7);
            this.zzC.zzy = true;
            return;
        }
        if (i7 == 408125543) {
            long j10 = this.zzx;
            if (j10 != -1 && j10 != j) {
                throw zzaz.zza("Multiple Segment elements not supported", null);
            }
            this.zzx = j;
            this.zzw = j9;
            return;
        }
        if (i7 == 475249515) {
            this.zzK = new zzeb(32);
            this.zzL = new zzeb(32);
        } else if (i7 == 524531317 && !this.zzD) {
            if (this.zzi && this.zzH != -1) {
                this.zzG = true;
            } else {
                this.zzaj.zzP(new zzaet(this.zzA, 0L));
                this.zzD = true;
            }
        }
    }

    public final void zzn(int i7, String str) throws zzaz {
        if (i7 == 134) {
            zzt(i7);
            this.zzC.zzc = str;
            return;
        }
        if (i7 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                this.zzB = Objects.equals(str, "webm");
                return;
            }
            throw zzaz.zza("DocType " + str + " not supported", null);
        }
        if (i7 == 21358) {
            zzt(i7);
            this.zzC.zzb = str;
        } else {
            if (i7 != 2274716) {
                return;
            }
            zzt(i7);
            this.zzC.zzaa = str;
        }
    }

    public zzahy(zzaht zzahtVar, int i7, zzakr zzakrVar) {
        this.zzx = -1L;
        this.zzy = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzA = -9223372036854775807L;
        this.zzH = -1L;
        this.zzI = -1L;
        this.zzJ = -9223372036854775807L;
        this.zzak = zzahtVar;
        zzahtVar.zza(new zzahv(this, null));
        this.zzk = zzakrVar;
        this.zzi = 1 == ((i7 & 1) ^ 1);
        this.zzj = (i7 & 2) == 0;
        this.zzg = new zzaia();
        this.zzh = new SparseArray();
        this.zzn = new zzen(4);
        this.zzo = new zzen(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzp = new zzen(4);
        this.zzl = new zzen(zzfv.zza);
        this.zzm = new zzen(4);
        this.zzq = new zzen();
        this.zzr = new zzen();
        this.zzs = new zzen(8);
        this.zzt = new zzen();
        this.zzu = new zzen();
        this.zzT = new int[1];
    }

    public zzahy(zzakr zzakrVar, int i7) {
        this(new zzaht(), 0, zzakrVar);
    }
}
