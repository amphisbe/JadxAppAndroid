package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzakj extends zzakh {

    @Nullable
    private zzaki zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzafg zzd;

    @Nullable
    private zzafe zze;

    @Override // com.google.android.gms.internal.ads.zzakh
    public final long zza(zzen zzenVar) {
        if ((zzenVar.zzN()[0] & 1) == 1) {
            return -1L;
        }
        byte b8 = zzenVar.zzN()[0];
        zzaki zzakiVar = this.zza;
        zzdd.zzb(zzakiVar);
        int i7 = !zzakiVar.zzd[(b8 >> 1) & (255 >>> (8 - zzakiVar.zze))].zza ? zzakiVar.zza.zze : zzakiVar.zza.zzf;
        int i9 = this.zzc ? (this.zzb + i7) / 4 : 0;
        if (zzenVar.zzb() < zzenVar.zzd() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzenVar.zzN(), zzenVar.zzd() + 4);
            zzenVar.zzJ(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzenVar.zzK(zzenVar.zzd() + 4);
        }
        long j = i9;
        byte[] bArrZzN = zzenVar.zzN();
        bArrZzN[zzenVar.zzd() - 4] = (byte) (j & 255);
        bArrZzN[zzenVar.zzd() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzN[zzenVar.zzd() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzN[zzenVar.zzd() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i7;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzakh
    public final void zzb(boolean z3) {
        super.zzb(z3);
        if (z3) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzakh
    public final boolean zzc(zzen zzenVar, long j, zzake zzakeVar) throws IOException {
        zzaki zzakiVar;
        int i7;
        int iZzb;
        int i9;
        int i10;
        zzafg zzafgVar;
        long jFloor;
        if (this.zza != null) {
            zzakeVar.zza.getClass();
            return false;
        }
        zzafg zzafgVar2 = this.zzd;
        int i11 = 4;
        if (zzafgVar2 == null) {
            zzafh.zzd(1, zzenVar, false);
            int iZzj = zzenVar.zzj();
            int iZzm = zzenVar.zzm();
            int iZzj2 = zzenVar.zzj();
            int iZzi = zzenVar.zzi();
            int i12 = iZzi <= 0 ? -1 : iZzi;
            int iZzi2 = zzenVar.zzi();
            int i13 = iZzi2 <= 0 ? -1 : iZzi2;
            int iZzi3 = zzenVar.zzi();
            int i14 = iZzi3 <= 0 ? -1 : iZzi3;
            int iZzm2 = zzenVar.zzm();
            this.zzd = new zzafg(iZzj, iZzm, iZzj2, i12, i13, i14, (int) Math.pow(2.0d, iZzm2 & 15), (int) Math.pow(2.0d, (iZzm2 & 240) >> 4), 1 == (zzenVar.zzm() & 1), Arrays.copyOf(zzenVar.zzN(), zzenVar.zzd()));
        } else {
            zzafe zzafeVar = this.zze;
            if (zzafeVar == null) {
                this.zze = zzafh.zzc(zzenVar, true, true);
            } else {
                byte[] bArr = new byte[zzenVar.zzd()];
                System.arraycopy(zzenVar.zzN(), 0, bArr, 0, zzenVar.zzd());
                int i15 = zzafgVar2.zza;
                int i16 = 5;
                zzafh.zzd(5, zzenVar, false);
                int iZzm3 = zzenVar.zzm() + 1;
                zzafd zzafdVar = new zzafd(zzenVar.zzN());
                zzafdVar.zzc(zzenVar.zzc() * 8);
                int i17 = 0;
                while (true) {
                    int i18 = 2;
                    int i19 = 16;
                    if (i17 >= iZzm3) {
                        zzafg zzafgVar3 = zzafgVar2;
                        int i20 = 6;
                        int iZzb2 = zzafdVar.zzb(6) + 1;
                        for (int i21 = 0; i21 < iZzb2; i21++) {
                            if (zzafdVar.zzb(16) != 0) {
                                throw zzaz.zza("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i22 = 1;
                        int iZzb3 = zzafdVar.zzb(6) + 1;
                        int i23 = 0;
                        while (true) {
                            int i24 = 3;
                            if (i23 < iZzb3) {
                                int iZzb4 = zzafdVar.zzb(i19);
                                if (iZzb4 == 0) {
                                    i9 = iZzb3;
                                    int i25 = 8;
                                    zzafdVar.zzc(8);
                                    zzafdVar.zzc(16);
                                    zzafdVar.zzc(16);
                                    zzafdVar.zzc(6);
                                    zzafdVar.zzc(8);
                                    int iZzb5 = zzafdVar.zzb(4) + 1;
                                    int i26 = 0;
                                    while (i26 < iZzb5) {
                                        zzafdVar.zzc(i25);
                                        i26++;
                                        i25 = 8;
                                    }
                                } else {
                                    if (iZzb4 != i22) {
                                        throw zzaz.zza("floor type greater than 1 not decodable: " + iZzb4, null);
                                    }
                                    int iZzb6 = zzafdVar.zzb(i16);
                                    int[] iArr = new int[iZzb6];
                                    int i27 = -1;
                                    for (int i28 = 0; i28 < iZzb6; i28++) {
                                        int iZzb7 = zzafdVar.zzb(4);
                                        iArr[i28] = iZzb7;
                                        if (iZzb7 > i27) {
                                            i27 = iZzb7;
                                        }
                                    }
                                    int i29 = i27 + 1;
                                    int[] iArr2 = new int[i29];
                                    int i30 = 0;
                                    while (i30 < i29) {
                                        iArr2[i30] = zzafdVar.zzb(i24) + 1;
                                        int iZzb8 = zzafdVar.zzb(i18);
                                        if (iZzb8 > 0) {
                                            i10 = 8;
                                            zzafdVar.zzc(8);
                                        } else {
                                            i10 = 8;
                                        }
                                        int i31 = iZzb3;
                                        int i32 = 0;
                                        for (int i33 = 1; i32 < (i33 << iZzb8); i33 = 1) {
                                            zzafdVar.zzc(i10);
                                            i32++;
                                            i10 = 8;
                                        }
                                        i30++;
                                        iZzb3 = i31;
                                        i18 = 2;
                                        i24 = 3;
                                    }
                                    i9 = iZzb3;
                                    zzafdVar.zzc(i18);
                                    int iZzb9 = zzafdVar.zzb(4);
                                    int i34 = 0;
                                    int i35 = 0;
                                    for (int i36 = 0; i36 < iZzb6; i36++) {
                                        i34 += iArr2[iArr[i36]];
                                        while (i35 < i34) {
                                            zzafdVar.zzc(iZzb9);
                                            i35++;
                                        }
                                    }
                                }
                                i23++;
                                iZzb3 = i9;
                                i20 = 6;
                                i18 = 2;
                                i19 = 16;
                                i22 = 1;
                                i16 = 5;
                            } else {
                                int i37 = 1;
                                int iZzb10 = zzafdVar.zzb(i20) + 1;
                                int i38 = 0;
                                while (i38 < iZzb10) {
                                    if (zzafdVar.zzb(16) > 2) {
                                        throw zzaz.zza("residueType greater than 2 is not decodable", null);
                                    }
                                    zzafdVar.zzc(24);
                                    zzafdVar.zzc(24);
                                    zzafdVar.zzc(24);
                                    int iZzb11 = zzafdVar.zzb(i20) + i37;
                                    int i39 = 8;
                                    zzafdVar.zzc(8);
                                    int[] iArr3 = new int[iZzb11];
                                    for (int i40 = 0; i40 < iZzb11; i40++) {
                                        iArr3[i40] = ((zzafdVar.zzd() ? zzafdVar.zzb(5) : 0) * 8) + zzafdVar.zzb(3);
                                    }
                                    int i41 = 0;
                                    while (i41 < iZzb11) {
                                        int i42 = 0;
                                        while (i42 < i39) {
                                            if ((iArr3[i41] & (1 << i42)) != 0) {
                                                zzafdVar.zzc(i39);
                                            }
                                            i42++;
                                            i39 = 8;
                                        }
                                        i41++;
                                        i39 = 8;
                                    }
                                    i38++;
                                    i20 = 6;
                                    i37 = 1;
                                }
                                int iZzb12 = zzafdVar.zzb(i20) + 1;
                                for (int i43 = 0; i43 < iZzb12; i43++) {
                                    int iZzb13 = zzafdVar.zzb(16);
                                    if (iZzb13 != 0) {
                                        zzea.zzc("VorbisUtil", "mapping type other than 0 not supported: " + iZzb13);
                                    } else {
                                        if (zzafdVar.zzd()) {
                                            i7 = 1;
                                            iZzb = zzafdVar.zzb(4) + 1;
                                        } else {
                                            i7 = 1;
                                            iZzb = 1;
                                        }
                                        if (zzafdVar.zzd()) {
                                            int iZzb14 = zzafdVar.zzb(8) + i7;
                                            for (int i44 = 0; i44 < iZzb14; i44++) {
                                                int i45 = i15 - 1;
                                                zzafdVar.zzc(zzafh.zza(i45));
                                                zzafdVar.zzc(zzafh.zza(i45));
                                            }
                                        }
                                        if (zzafdVar.zzb(2) != 0) {
                                            throw zzaz.zza("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i46 = 0; i46 < i15; i46++) {
                                                zzafdVar.zzc(4);
                                            }
                                        }
                                        for (int i47 = 0; i47 < iZzb; i47++) {
                                            zzafdVar.zzc(8);
                                            zzafdVar.zzc(8);
                                            zzafdVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb15 = zzafdVar.zzb(6);
                                int i48 = iZzb15 + 1;
                                zzaff[] zzaffVarArr = new zzaff[i48];
                                for (int i49 = 0; i49 < i48; i49++) {
                                    zzaffVarArr[i49] = new zzaff(zzafdVar.zzd(), zzafdVar.zzb(16), zzafdVar.zzb(16), zzafdVar.zzb(8));
                                }
                                if (!zzafdVar.zzd()) {
                                    throw zzaz.zza("framing bit after modes not set as expected", null);
                                }
                                zzakiVar = new zzaki(zzafgVar3, zzafeVar, bArr, zzaffVarArr, zzafh.zza(iZzb15));
                            }
                        }
                    } else {
                        if (zzafdVar.zzb(24) != 5653314) {
                            throw zzaz.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzafdVar.zza(), null);
                        }
                        int iZzb16 = zzafdVar.zzb(16);
                        int iZzb17 = zzafdVar.zzb(24);
                        if (zzafdVar.zzd()) {
                            zzafdVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzafdVar.zzb(zzafh.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZzd = zzafdVar.zzd();
                            for (int i50 = 0; i50 < iZzb17; i50++) {
                                if (!zZzd) {
                                    zzafdVar.zzc(5);
                                } else if (zzafdVar.zzd()) {
                                    zzafdVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzafdVar.zzb(i11);
                        if (iZzb19 > 2) {
                            throw zzaz.zza("lookup type greater than 2 not decodable: " + iZzb19, null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzafgVar = zzafgVar2;
                            }
                            i17++;
                            zzafgVar2 = zzafgVar;
                            i11 = 4;
                        } else {
                            i18 = iZzb19;
                        }
                        zzafdVar.zzc(32);
                        zzafdVar.zzc(32);
                        int iZzb20 = zzafdVar.zzb(i11) + 1;
                        zzafdVar.zzc(1);
                        if (i18 != 1) {
                            zzafgVar = zzafgVar2;
                            jFloor = ((long) iZzb16) * ((long) iZzb17);
                        } else if (iZzb16 != 0) {
                            zzafgVar = zzafgVar2;
                            jFloor = (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16)));
                        } else {
                            zzafgVar = zzafgVar2;
                            jFloor = 0;
                        }
                        zzafdVar.zzc((int) (jFloor * ((long) iZzb20)));
                        i17++;
                        zzafgVar2 = zzafgVar;
                        i11 = 4;
                    }
                }
            }
        }
        zzakiVar = null;
        this.zza = zzakiVar;
        if (zzakiVar == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        zzafg zzafgVar4 = zzakiVar.zza;
        arrayList.add(zzafgVar4.zzg);
        arrayList.add(zzakiVar.zzc);
        zzav zzavVarZzb = zzafh.zzb(zzfyq.zzm(zzakiVar.zzb.zza));
        zzx zzxVar = new zzx();
        zzxVar.zzG("audio/ogg");
        zzxVar.zzah(MimeTypes.AUDIO_VORBIS);
        zzxVar.zzC(zzafgVar4.zzd);
        zzxVar.zzac(zzafgVar4.zzc);
        zzxVar.zzD(zzafgVar4.zza);
        zzxVar.zzai(zzafgVar4.zzb);
        zzxVar.zzT(arrayList);
        zzxVar.zzaa(zzavVarZzb);
        zzakeVar.zza = zzxVar.zzan();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzakh
    public final void zzi(long j) {
        super.zzi(j);
        this.zzc = j != 0;
        zzafg zzafgVar = this.zzd;
        this.zzb = zzafgVar != null ? zzafgVar.zze : 0;
    }
}
