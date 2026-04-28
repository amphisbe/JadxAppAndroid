package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajj implements zzadv, zzaeu {
    private long zzA;
    private int zzB;

    @Nullable
    private zzahm zzC;
    private final zzakr zza;
    private final int zzb;
    private final zzen zzc;
    private final zzen zzd;
    private final zzen zze;
    private final zzen zzf;
    private final ArrayDeque zzg;
    private final zzajn zzh;
    private final List zzi;
    private zzfyq zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private int zzn;

    @Nullable
    private zzen zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private long zzv;
    private zzady zzw;
    private zzaji[] zzx;
    private long[][] zzy;
    private int zzz;

    @Deprecated
    public zzajj() {
        this(zzakr.zza, 16);
    }

    private static int zzj(int i7) {
        if (i7 != 1751476579) {
            return i7 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static int zzk(zzajs zzajsVar, long j) {
        int iZza = zzajsVar.zza(j);
        return iZza == -1 ? zzajsVar.zzb(j) : iZza;
    }

    private static long zzl(zzajs zzajsVar, long j, long j9) {
        int iZzk = zzk(zzajsVar, j);
        return iZzk == -1 ? j9 : Math.min(zzajsVar.zzc[iZzk], j9);
    }

    private final void zzm() {
        this.zzk = 0;
        this.zzn = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzn(long j) throws zzaz {
        int i7;
        zzav zzavVar;
        int i9;
        List list;
        zzaej zzaejVar;
        zzav zzavVar2;
        zzav zzavVar3;
        zzav zzavVar4;
        zzav zzavVar5;
        long j9;
        ArrayList arrayList;
        int i10;
        zzajj zzajjVar = this;
        int i11 = 0;
        int i12 = 1;
        while (true) {
            ArrayDeque arrayDeque = zzajjVar.zzg;
            if (arrayDeque.isEmpty() || ((zzfc) arrayDeque.peek()).zza != j) {
                break;
            }
            zzfc zzfcVar = (zzfc) arrayDeque.pop();
            if (zzfcVar.zzd == 1836019574) {
                zzfc zzfcVarZza = zzfcVar.zza(1835365473);
                new ArrayList();
                zzav zzavVarZzb = zzfcVarZza != null ? zzaix.zzb(zzfcVarZza) : null;
                ArrayList arrayList2 = new ArrayList();
                boolean z3 = zzajjVar.zzB == i12 ? i12 : i11;
                zzaej zzaejVar2 = new zzaej();
                zzfd zzfdVarZzb = zzfcVar.zzb(1969517665);
                if (zzfdVarZzb != null) {
                    zzav zzavVarZzc = zzaix.zzc(zzfdVarZzb);
                    zzaejVar2.zzb(zzavVarZzc);
                    zzavVar = zzavVarZzc;
                } else {
                    zzavVar = null;
                }
                zzfd zzfdVarZzb2 = zzfcVar.zzb(1836476516);
                zzfdVarZzb2.getClass();
                zzau[] zzauVarArr = new zzau[i12];
                zzauVarArr[i11] = zzaix.zzd(zzfdVarZzb2.zza);
                ArrayList arrayList3 = arrayList2;
                zzav zzavVar6 = new zzav(-9223372036854775807L, zzauVarArr);
                int i13 = zzajjVar.zzb;
                int i14 = i12 != (i13 & 1) ? i11 : i12;
                zzav zzavVar7 = zzavVar6;
                zzav zzavVar8 = zzavVar;
                boolean z7 = i14;
                zzaej zzaejVar3 = zzaejVar2;
                List listZzf = zzaix.zzf(zzfcVar, zzaejVar2, -9223372036854775807L, null, z7, z3, new zzfve() { // from class: com.google.android.gms.internal.ads.zzajh
                    @Override // com.google.android.gms.internal.ads.zzfve
                    public final Object apply(Object obj) {
                        return (zzajp) obj;
                    }
                });
                String strZza = zzajg.zza(listZzf);
                long j10 = -9223372036854775807L;
                int i15 = 0;
                int i16 = 0;
                int size = -1;
                while (i15 < listZzf.size()) {
                    zzajs zzajsVar = (zzajs) listZzf.get(i15);
                    if (zzajsVar.zzb == 0) {
                        list = listZzf;
                        i9 = i15;
                        zzavVar5 = zzavVar8;
                        zzavVar4 = zzavVar7;
                        arrayList = arrayList3;
                    } else {
                        zzajp zzajpVar = zzajsVar.zza;
                        zzady zzadyVar = zzajjVar.zzw;
                        int i17 = i16 + 1;
                        int i18 = zzajpVar.zzb;
                        zzaji zzajiVar = new zzaji(zzajpVar, zzajsVar, zzadyVar.zzw(i16, i18));
                        i9 = i15;
                        long j11 = zzajpVar.zze;
                        if (j11 == -9223372036854775807L) {
                            j11 = zzajsVar.zzh;
                        }
                        list = listZzf;
                        zzafb zzafbVar = zzajiVar.zzc;
                        zzafbVar.zzl(j11);
                        long jMax = Math.max(j10, j11);
                        zzz zzzVar = zzajpVar.zzg;
                        int i19 = MimeTypes.AUDIO_TRUEHD.equals(zzzVar.zzo) ? zzajsVar.zze * 16 : zzajsVar.zze + 30;
                        zzx zzxVarZzb = zzzVar.zzb();
                        zzxVarZzb.zzX(i19);
                        if (i18 == 2) {
                            int i20 = zzzVar.zzf;
                            if ((i13 & 8) != 0) {
                                i20 |= size == -1 ? 1 : 2;
                            }
                            zzxVarZzb.zzaf(i20);
                            i18 = 2;
                        }
                        if (i18 == 1 && zzaejVar3.zza()) {
                            zzaejVar = zzaejVar3;
                            zzxVarZzb.zzM(zzaejVar.zza);
                            zzxVarZzb.zzN(zzaejVar.zzb);
                        } else {
                            zzaejVar = zzaejVar3;
                        }
                        zzav zzavVar9 = zzzVar.zzl;
                        List list2 = zzajjVar.zzi;
                        if (list2.isEmpty()) {
                            zzaejVar3 = zzaejVar;
                            zzavVar3 = zzavVar8;
                            zzavVar2 = null;
                        } else {
                            zzaejVar3 = zzaejVar;
                            zzavVar2 = new zzav(list2);
                            zzavVar3 = zzavVar8;
                        }
                        zzav[] zzavVarArr = {zzavVar2, zzavVar3, zzavVar7};
                        if (zzavVar9 != null) {
                            zzavVar4 = zzavVar7;
                            zzavVar5 = zzavVar3;
                            j9 = jMax;
                        } else {
                            zzavVar4 = zzavVar7;
                            zzavVar5 = zzavVar3;
                            j9 = jMax;
                            zzavVar9 = new zzav(-9223372036854775807L, new zzau[0]);
                        }
                        if (zzavVarZzb != null) {
                            int i21 = 0;
                            while (i21 < zzavVarZzb.zza()) {
                                zzau zzauVarZzb = zzavVarZzb.zzb(i21);
                                if (zzauVarZzb instanceof zzfa) {
                                    zzfa zzfaVar = (zzfa) zzauVarZzb;
                                    if (!zzfaVar.zza.equals("com.android.capture.fps")) {
                                        i10 = 1;
                                        zzavVar9 = zzavVar9.zzc(zzfaVar);
                                    } else if (i18 == 2) {
                                        i10 = 1;
                                        zzavVar9 = zzavVar9.zzc(zzfaVar);
                                    } else {
                                        i10 = 1;
                                    }
                                } else {
                                    i10 = 1;
                                }
                                i21 += i10;
                            }
                        }
                        for (int i22 = 0; i22 < 3; i22++) {
                            zzavVar9 = zzavVar9.zzd(zzavVarArr[i22]);
                        }
                        if (zzavVar9.zza() > 0) {
                            zzxVarZzb.zzaa(zzavVar9);
                        }
                        zzxVarZzb.zzG(strZza);
                        zzafbVar.zzm(zzxVarZzb.zzan());
                        if (i18 == 2 && size == -1) {
                            size = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzajiVar);
                        i16 = i17;
                        j10 = j9;
                    }
                    i15 = i9 + 1;
                    arrayList3 = arrayList;
                    zzavVar7 = zzavVar4;
                    listZzf = list;
                    zzavVar8 = zzavVar5;
                }
                int i23 = -1;
                zzajjVar.zzz = size;
                zzajjVar.zzA = j10;
                zzaji[] zzajiVarArr = (zzaji[]) arrayList3.toArray(new zzaji[0]);
                zzajjVar.zzx = zzajiVarArr;
                int length = zzajiVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i24 = 0; i24 < zzajiVarArr.length; i24++) {
                    jArr[i24] = new long[zzajiVarArr[i24].zzb.zzb];
                    jArr2[i24] = zzajiVarArr[i24].zzb.zzf[0];
                }
                int i25 = 0;
                long j12 = 0;
                int i26 = 0;
                while (i26 < zzajiVarArr.length) {
                    long j13 = Long.MAX_VALUE;
                    int i27 = i23;
                    for (int i28 = i25; i28 < zzajiVarArr.length; i28++) {
                        if (!zArr[i28]) {
                            long j14 = jArr2[i28];
                            if (j14 <= j13) {
                                i27 = i28;
                                j13 = j14;
                            }
                        }
                    }
                    int i29 = iArr[i27];
                    long[] jArr3 = jArr[i27];
                    jArr3[i29] = j12;
                    zzajs zzajsVar2 = zzajiVarArr[i27].zzb;
                    zzaji[] zzajiVarArr2 = zzajiVarArr;
                    j12 += (long) zzajsVar2.zzd[i29];
                    int i30 = i29 + 1;
                    iArr[i27] = i30;
                    if (i30 < jArr3.length) {
                        jArr2[i27] = zzajsVar2.zzf[i30];
                    } else {
                        zArr[i27] = true;
                        i26++;
                    }
                    i23 = -1;
                    i25 = 0;
                    zzajjVar = this;
                    zzajiVarArr = zzajiVarArr2;
                }
                i7 = 1;
                zzajjVar.zzy = jArr;
                zzajjVar.zzw.zzG();
                zzajjVar.zzw.zzP(zzajjVar);
                arrayDeque.clear();
                zzajjVar.zzk = 2;
            } else {
                i7 = i12;
                if (!arrayDeque.isEmpty()) {
                    ((zzfc) arrayDeque.peek()).zzc(zzfcVar);
                }
            }
            i12 = i7;
            i11 = 0;
        }
        if (zzajjVar.zzk != 2) {
            zzm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e5, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e8, code lost:
    
        if (r6 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
    
        r6.zzc(r5, r7, r1, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ff, code lost:
    
        if ((r9 + 1) != r14.zzb) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0201, code lost:
    
        r6.zza(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0206, code lost:
    
        r5.zzt(r7, r1, r10, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0215, code lost:
    
        r3.zze++;
        r33.zzp = -1;
        r33.zzq = 0;
        r33.zzr = 0;
        r33.zzs = 0;
        r33.zzt = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0229, code lost:
    
        r35.zza = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022c, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x022d, code lost:
    
        r5 = r33.zzm - ((long) r33.zzn);
        r9 = r34.zzf() + r5;
        r3 = r33.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r35.zza != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x023b, code lost:
    
        if (r3 == null) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x023d, code lost:
    
        r34.zzi(r3.zzN(), r33.zzn, (int) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0249, code lost:
    
        if (r33.zzl != 1718909296) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x024b, code lost:
    
        r33.zzu = true;
        r3.zzL(8);
        r5 = zzj(r3.zzg());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0259, code lost:
    
        if (r5 == 0) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x025c, code lost:
    
        r3.zzM(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0264, code lost:
    
        if (r3.zza() <= 0) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0266, code lost:
    
        r5 = zzj(r3.zzg());
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        zzm();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x026e, code lost:
    
        if (r5 == 0) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0271, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0272, code lost:
    
        r33.zzB = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0274, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0276, code lost:
    
        r5 = r33.zzg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027c, code lost:
    
        if (r5.isEmpty() != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x027e, code lost:
    
        ((com.google.android.gms.internal.ads.zzfc) r5.peek()).zzd(new com.google.android.gms.internal.ads.zzfd(r33.zzl, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0291, code lost:
    
        if (r33.zzu != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0298, code lost:
    
        if (r33.zzl != 1835295092) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029a, code lost:
    
        r33.zzB = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a2, code lost:
    
        if (r5 >= 262144) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a4, code lost:
    
        r34.zzk((int) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02a9, code lost:
    
        r35.zza = r34.zzf() + r5;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b1, code lost:
    
        zzn(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02b4, code lost:
    
        if (r3 == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r7 = r34.zzf();
        r14 = r33.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02b9, code lost:
    
        if (r33.zzk == 2) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02bb, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r14 != (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        r21 = r6;
        r28 = r21;
        r26 = -1;
        r27 = -1;
        r19 = Long.MAX_VALUE;
        r22 = Long.MAX_VALUE;
        r24 = Long.MAX_VALUE;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r3 = r33.zzx;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r14 >= r3.length) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        r3 = r3[r14];
        r9 = r3.zze;
        r3 = r3.zzb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r9 != r3.zzb) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        r29 = r3.zzc[r9];
        r3 = r33.zzy;
        r5 = com.google.android.gms.internal.ads.zzex.zza;
        r31 = r3[r14][r9];
        r29 = r29 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r29 < 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r29 < 262144) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r3 != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (r28 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (r3 != r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        if (r29 >= r24) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        r28 = r3;
        r27 = r14;
        r24 = r29;
        r22 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008c, code lost:
    
        if (r31 >= r19) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r21 = r3;
        r26 = r14;
        r19 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        r14 = r14 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r19 == Long.MAX_VALUE) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        if (r21 == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a3, code lost:
    
        if (r22 < (r19 + 10485760)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a5, code lost:
    
        r14 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
    
        r14 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
    
        r33.zzp = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ac, code lost:
    
        if (r14 != (-1)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b1, code lost:
    
        r3 = r33.zzx[r14];
        r5 = r3.zzc;
        r9 = r3.zze;
        r14 = r3.zzb;
        r12 = r14.zzc[r9] + r33.zzv;
        r4 = r14.zzd;
        r17 = r4[r9];
        r6 = r3.zzd;
        r7 = (r12 - r7) + ((long) r33.zzq);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:
    
        if (r7 < 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00da, code lost:
    
        if (r7 < 262144) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e0, code lost:
    
        r2 = r3.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r2.zzh != 1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e7, code lost:
    
        r7 = r7 + 8;
        r17 = r17 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ec, code lost:
    
        r10 = r17;
        r34.zzk((int) r7);
        r7 = r2.zzg;
        r8 = r7.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fc, code lost:
    
        if (java.util.Objects.equals(r8, "video/avc") != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fe, code lost:
    
        java.util.Objects.equals(r8, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0103, code lost:
    
        r33.zzt = true;
        r2 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0108, code lost:
    
        if (r2 == 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010a, code lost:
    
        r8 = r33.zzd;
        r12 = r8.zzN();
        r12[0] = 0;
        r12[1] = 0;
        r12[2] = 0;
        r13 = 4 - r2;
        r10 = r10 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011e, code lost:
    
        if (r33.zzr >= r10) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0120, code lost:
    
        r11 = r33.zzs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0122, code lost:
    
        if (r11 != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0126, code lost:
    
        if (r33.zzt != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0128, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0134, code lost:
    
        if ((com.google.android.gms.internal.ads.zzfv.zzb(r7) + r2) > (r4[r9] - r33.zzq)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0136, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzfv.zzb(r7);
        r11 = r2 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013d, code lost:
    
        r11 = r2;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0140, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0143, code lost:
    
        r34.zzi(r12, r13, r11);
        r33.zzq += r11;
        r8.zzL(0);
        r15 = r8.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0153, code lost:
    
        if (r15 < 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0155, code lost:
    
        r33.zzs = r15 - r4;
        r15 = r33.zzc;
        r15.zzL(0);
        r5.zzr(r15, 4);
        r33.zzr += 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0166, code lost:
    
        if (r4 <= 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0168, code lost:
    
        r5.zzr(r8, r4);
        r33.zzr += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r7 == r6) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0174, code lost:
    
        if (com.google.android.gms.internal.ads.zzfv.zzj(r12, 4, r4, r7) == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0176, code lost:
    
        r33.zzt = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0179, code lost:
    
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0183, code lost:
    
        throw com.google.android.gms.internal.ads.zzaz.zza("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0184, code lost:
    
        r16 = r4;
        r11 = r5.zzf(r34, r11, false);
        r33.zzq += r11;
        r33.zzr += r11;
        r33.zzs -= r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a1, code lost:
    
        if ("audio/ac4".equals(r8) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a5, code lost:
    
        if (r33.zzr != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r7 == 2) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a7, code lost:
    
        r2 = r33.zze;
        com.google.android.gms.internal.ads.zzacy.zzc(r10, r2);
        r4 = 7;
        r5.zzr(r2, 7);
        r33.zzr += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b6, code lost:
    
        r4 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b7, code lost:
    
        r10 = r10 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b9, code lost:
    
        if (r6 == null) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bb, code lost:
    
        r6.zzd(r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01be, code lost:
    
        r2 = r33.zzr;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01c0, code lost:
    
        if (r2 >= r10) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c2, code lost:
    
        r2 = r5.zzf(r34, r10 - r2, false);
        r33.zzq += r2;
        r33.zzr += r2;
        r33.zzs -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01d9, code lost:
    
        r7 = r14.zzf[r9];
        r1 = r14.zzg[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e3, code lost:
    
        if (r33.zzt != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r33.zzh.zza(r34, r35, r33.zzi);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzadv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzb(com.google.android.gms.internal.ads.zzadw r34, com.google.android.gms.internal.ads.zzaer r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzajj.zzb(com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzaer):int");
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ List zzd() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zze(zzady zzadyVar) {
        if ((this.zzb & 16) == 0) {
            zzadyVar = new zzaku(zzadyVar, this.zza);
        }
        this.zzw = zzadyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        this.zzg.clear();
        this.zzn = 0;
        this.zzp = -1;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = false;
        if (j == 0) {
            if (this.zzk != 3) {
                zzm();
                return;
            } else {
                this.zzh.zzb();
                this.zzi.clear();
                return;
            }
        }
        for (zzaji zzajiVar : this.zzx) {
            zzajs zzajsVar = zzajiVar.zzb;
            int iZza = zzajsVar.zza(j9);
            if (iZza == -1) {
                iZza = zzajsVar.zzb(j9);
            }
            zzajiVar.zze = iZza;
            zzafc zzafcVar = zzajiVar.zzd;
            if (zzafcVar != null) {
                zzafcVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        long j9;
        long j10;
        long jZzl;
        long j11;
        int iZzb;
        long j12 = j;
        zzaji[] zzajiVarArr = this.zzx;
        if (zzajiVarArr.length == 0) {
            zzaev zzaevVar = zzaev.zza;
            return new zzaes(zzaevVar, zzaevVar);
        }
        int i7 = this.zzz;
        if (i7 != -1) {
            zzajs zzajsVar = zzajiVarArr[i7].zzb;
            int iZzk = zzk(zzajsVar, j12);
            if (iZzk == -1) {
                zzaev zzaevVar2 = zzaev.zza;
                return new zzaes(zzaevVar2, zzaevVar2);
            }
            long[] jArr = zzajsVar.zzf;
            long j13 = jArr[iZzk];
            long[] jArr2 = zzajsVar.zzc;
            j9 = jArr2[iZzk];
            if (j13 >= j12 || iZzk >= zzajsVar.zzb - 1 || (iZzb = zzajsVar.zzb(j12)) == -1 || iZzb == iZzk) {
                j11 = -9223372036854775807L;
                jZzl = -1;
            } else {
                j11 = jArr[iZzb];
                jZzl = jArr2[iZzb];
            }
            j10 = j11;
            j12 = j13;
        } else {
            j9 = Long.MAX_VALUE;
            j10 = -9223372036854775807L;
            jZzl = -1;
        }
        int i9 = 0;
        while (true) {
            zzaji[] zzajiVarArr2 = this.zzx;
            if (i9 >= zzajiVarArr2.length) {
                break;
            }
            if (i9 != this.zzz) {
                zzajs zzajsVar2 = zzajiVarArr2[i9].zzb;
                long jZzl2 = zzl(zzajsVar2, j12, j9);
                if (j10 != -9223372036854775807L) {
                    jZzl = zzl(zzajsVar2, j10, jZzl);
                }
                j9 = jZzl2;
            }
            i9++;
        }
        zzaev zzaevVar3 = new zzaev(j12, j9);
        return j10 == -9223372036854775807L ? new zzaes(zzaevVar3, zzaevVar3) : new zzaes(zzaevVar3, new zzaev(j10, jZzl));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        zzaey zzaeyVarZzb = zzajo.zzb(zzadwVar, (this.zzb & 2) != 0);
        this.zzj = zzaeyVarZzb != null ? zzfyq.zzo(zzaeyVarZzb) : zzfyq.zzn();
        return zzaeyVarZzb == null;
    }

    public zzajj(zzakr zzakrVar, int i7) {
        this.zza = zzakrVar;
        this.zzb = i7;
        this.zzj = zzfyq.zzn();
        this.zzk = (i7 & 4) != 0 ? 3 : 0;
        this.zzh = new zzajn();
        this.zzi = new ArrayList();
        this.zzf = new zzen(16);
        this.zzg = new ArrayDeque();
        this.zzc = new zzen(zzfv.zza);
        this.zzd = new zzen(6);
        this.zze = new zzen();
        this.zzp = -1;
        this.zzw = zzady.zza;
        this.zzx = new zzaji[0];
    }
}
