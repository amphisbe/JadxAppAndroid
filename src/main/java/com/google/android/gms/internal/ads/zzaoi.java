package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoi implements zzaoa {
    final /* synthetic */ zzaoj zza;
    private final zzem zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzaoi(zzaoj zzaojVar, int i7) {
        Objects.requireNonNull(zzaojVar);
        this.zza = zzaojVar;
        this.zzb = new zzem(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzaoa
    public final void zza(zzen zzenVar) {
        zzeu zzeuVar;
        int i7;
        zzeu zzeuVar2;
        int i9;
        zzem zzemVar;
        int i10;
        if (zzenVar.zzm() == 2) {
            zzaoj zzaojVar = this.zza;
            zzeu zzeuVar3 = (zzeu) zzaojVar.zzb.get(0);
            if ((zzenVar.zzm() & 128) != 0) {
                zzenVar.zzM(1);
                int iZzq = zzenVar.zzq();
                int i11 = 3;
                zzenVar.zzM(3);
                zzem zzemVar2 = this.zzb;
                zzenVar.zzG(zzemVar2, 2);
                zzemVar2.zzn(3);
                int i12 = 13;
                zzaojVar.zzr = zzemVar2.zzd(13);
                zzenVar.zzG(zzemVar2, 2);
                int i13 = 4;
                zzemVar2.zzn(4);
                int i14 = 12;
                zzenVar.zzM(zzemVar2.zzd(12));
                SparseArray sparseArray = this.zzc;
                sparseArray.clear();
                SparseIntArray sparseIntArray = this.zzd;
                sparseIntArray.clear();
                int iZza = zzenVar.zza();
                while (iZza > 0) {
                    int i15 = 5;
                    zzenVar.zzG(zzemVar2, 5);
                    int iZzd = zzemVar2.zzd(8);
                    zzemVar2.zzn(i11);
                    int iZzd2 = zzemVar2.zzd(i12);
                    zzemVar2.zzn(i13);
                    int iZzd3 = zzemVar2.zzd(i14);
                    int iZzc = zzenVar.zzc();
                    int i16 = iZzc + iZzd3;
                    String str = null;
                    ArrayList arrayList = null;
                    int i17 = -1;
                    int iZzm = 0;
                    while (zzenVar.zzc() < i16) {
                        int iZzm2 = zzenVar.zzm();
                        int iZzc2 = zzenVar.zzc() + zzenVar.zzm();
                        if (iZzc2 > i16) {
                            break;
                        }
                        if (iZzm2 == i15) {
                            long jZzu = zzenVar.zzu();
                            if (jZzu != 1094921523) {
                                if (jZzu != 1161904947) {
                                    if (jZzu != 1094921524) {
                                        if (jZzu == 1212503619) {
                                            i10 = 36;
                                            i17 = i10;
                                        }
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                    }
                                    zzeuVar2 = zzeuVar3;
                                    i9 = iZzq;
                                    zzemVar = zzemVar2;
                                    i17 = 172;
                                }
                                zzeuVar2 = zzeuVar3;
                                i9 = iZzq;
                                zzemVar = zzemVar2;
                                i17 = 135;
                            }
                            zzeuVar2 = zzeuVar3;
                            i9 = iZzq;
                            zzemVar = zzemVar2;
                            i17 = 129;
                        } else {
                            if (iZzm2 != 106) {
                                if (iZzm2 != 122) {
                                    if (iZzm2 == 127) {
                                        int iZzm3 = zzenVar.zzm();
                                        if (iZzm3 != 21) {
                                            if (iZzm3 == 14) {
                                                i10 = 136;
                                            } else {
                                                if (iZzm3 == 33) {
                                                    i10 = 139;
                                                }
                                                zzeuVar2 = zzeuVar3;
                                                i9 = iZzq;
                                                zzemVar = zzemVar2;
                                            }
                                            i17 = i10;
                                            zzeuVar2 = zzeuVar3;
                                            i9 = iZzq;
                                            zzemVar = zzemVar2;
                                        }
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                        i17 = 172;
                                    } else if (iZzm2 == 123) {
                                        i10 = 138;
                                        i17 = i10;
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                    } else if (iZzm2 == 10) {
                                        String strTrim = zzenVar.zzB(3, StandardCharsets.UTF_8).trim();
                                        iZzm = zzenVar.zzm();
                                        str = strTrim;
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                    } else if (iZzm2 == 89) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (zzenVar.zzc() < iZzc2) {
                                            zzem zzemVar3 = zzemVar2;
                                            String strTrim2 = zzenVar.zzB(3, StandardCharsets.UTF_8).trim();
                                            int iZzm4 = zzenVar.zzm();
                                            zzeu zzeuVar4 = zzeuVar3;
                                            byte[] bArr = new byte[4];
                                            zzenVar.zzH(bArr, 0, 4);
                                            arrayList2.add(new zzaok(strTrim2, iZzm4, bArr));
                                            zzeuVar3 = zzeuVar4;
                                            zzemVar2 = zzemVar3;
                                            iZzq = iZzq;
                                        }
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                        arrayList = arrayList2;
                                        i17 = 89;
                                    } else {
                                        zzeuVar2 = zzeuVar3;
                                        i9 = iZzq;
                                        zzemVar = zzemVar2;
                                        if (iZzm2 == 111) {
                                            i17 = 257;
                                        }
                                    }
                                }
                                zzeuVar2 = zzeuVar3;
                                i9 = iZzq;
                                zzemVar = zzemVar2;
                                i17 = 135;
                            }
                            zzeuVar2 = zzeuVar3;
                            i9 = iZzq;
                            zzemVar = zzemVar2;
                            i17 = 129;
                        }
                        zzenVar.zzM(iZzc2 - zzenVar.zzc());
                        zzeuVar3 = zzeuVar2;
                        zzemVar2 = zzemVar;
                        iZzq = i9;
                        i15 = 5;
                    }
                    zzeu zzeuVar5 = zzeuVar3;
                    int i18 = iZzq;
                    zzem zzemVar4 = zzemVar2;
                    zzenVar.zzL(i16);
                    zzaol zzaolVar = new zzaol(i17, str, iZzm, arrayList, Arrays.copyOfRange(zzenVar.zzN(), iZzc, i16));
                    if (iZzd == 6 || iZzd == 5) {
                        iZzd = zzaolVar.zza;
                    }
                    iZza -= iZzd3 + 5;
                    if (!zzaojVar.zzh.get(iZzd2)) {
                        zzaoo zzaooVarZzb = zzaojVar.zze.zzb(iZzd, zzaolVar);
                        sparseIntArray.put(iZzd2, iZzd2);
                        sparseArray.put(iZzd2, zzaooVarZzb);
                    }
                    i13 = 4;
                    zzeuVar3 = zzeuVar5;
                    zzemVar2 = zzemVar4;
                    iZzq = i18;
                    i11 = 3;
                    i12 = 13;
                    i14 = 12;
                }
                zzeu zzeuVar6 = zzeuVar3;
                int i19 = iZzq;
                int size = sparseIntArray.size();
                int i20 = 0;
                while (i20 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i20);
                    int iValueAt = sparseIntArray.valueAt(i20);
                    zzaojVar.zzh.put(iKeyAt, true);
                    zzaojVar.zzi.put(iValueAt, true);
                    zzaoo zzaooVar = (zzaoo) sparseArray.valueAt(i20);
                    if (zzaooVar != null) {
                        zzady zzadyVar = zzaojVar.zzl;
                        i7 = i19;
                        zzaon zzaonVar = new zzaon(i7, iKeyAt, 8192);
                        zzeuVar = zzeuVar6;
                        zzaooVar.zzb(zzeuVar, zzadyVar, zzaonVar);
                        zzaojVar.zzg.put(iValueAt, zzaooVar);
                    } else {
                        zzeuVar = zzeuVar6;
                        i7 = i19;
                    }
                    i20++;
                    zzeuVar6 = zzeuVar;
                    i19 = i7;
                }
                zzaojVar.zzg.remove(this.zze);
                zzaojVar.zzm = 0;
                if (zzaojVar.zzm == 0) {
                    zzaojVar.zzl.zzG();
                    zzaojVar.zzn = true;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoa
    public final void zzb(zzeu zzeuVar, zzady zzadyVar, zzaon zzaonVar) {
    }
}
