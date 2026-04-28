package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzajn {
    private static final zzfwe zza = zzfwe.zzb(zzfva.zzc(':'));
    private static final zzfwe zzb = zzfwe.zzb(zzfva.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int zza(zzadw zzadwVar, zzaer zzaerVar, List list) throws IOException {
        int i7;
        byte b8;
        char c5;
        int i9 = this.zzd;
        if (i9 == 0) {
            long jZzd = zzadwVar.zzd();
            zzaerVar.zza = (jZzd == -1 || jZzd < 8) ? 0L : jZzd - 8;
            this.zzd = 1;
            return 1;
        }
        int i10 = 2;
        if (i9 != 1) {
            short s3 = 2817;
            short s5 = 2816;
            short s10 = 2192;
            if (i9 != 2) {
                long jZzf = zzadwVar.zzf();
                int iZzd = (int) ((zzadwVar.zzd() - zzadwVar.zzf()) - ((long) this.zze));
                zzen zzenVar = new zzen(iZzd);
                zzadwVar.zzi(zzenVar.zzN(), 0, iZzd);
                int i11 = 0;
                while (true) {
                    List list2 = this.zzc;
                    if (i11 >= list2.size()) {
                        zzaerVar.zza = 0L;
                        return 1;
                    }
                    zzajm zzajmVar = (zzajm) list2.get(i11);
                    zzenVar.zzL((int) (zzajmVar.zza - jZzf));
                    zzenVar.zzM(4);
                    int iZzi = zzenVar.zzi();
                    Charset charset = StandardCharsets.UTF_8;
                    String strZzB = zzenVar.zzB(iZzi, charset);
                    switch (strZzB.hashCode()) {
                        case -1711564334:
                            b8 = strZzB.equals("SlowMotion_Data") ? (byte) 0 : (byte) -1;
                            break;
                        case -1332107749:
                            b8 = strZzB.equals("Super_SlowMotion_Edit_Data") ? (byte) 3 : (byte) -1;
                            break;
                        case -1251387154:
                            b8 = strZzB.equals("Super_SlowMotion_Data") ? (byte) 1 : (byte) -1;
                            break;
                        case -830665521:
                            b8 = strZzB.equals("Super_SlowMotion_Deflickering_On") ? (byte) 4 : (byte) -1;
                            break;
                        case 1760745220:
                            b8 = strZzB.equals("Super_SlowMotion_BGM") ? (byte) 2 : (byte) -1;
                            break;
                        default:
                            b8 = -1;
                            break;
                    }
                    if (b8 == 0) {
                        c5 = 2192;
                    } else if (b8 == 1) {
                        c5 = 2816;
                    } else if (b8 == 2) {
                        c5 = 2817;
                    } else if (b8 == 3) {
                        c5 = 2819;
                    } else {
                        if (b8 != 4) {
                            throw zzaz.zza("Invalid SEF name", null);
                        }
                        c5 = 2820;
                    }
                    int i12 = zzajmVar.zzb - (iZzi + 8);
                    if (c5 == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List listZzf = zzb.zzf(zzenVar.zzB(i12, charset));
                        for (int i13 = 0; i13 < listZzf.size(); i13++) {
                            List listZzf2 = zza.zzf((CharSequence) listZzf.get(i13));
                            if (listZzf2.size() != 3) {
                                throw zzaz.zza(null, null);
                            }
                            try {
                                arrayList.add(new zzahn(Long.parseLong((String) listZzf2.get(0)), Long.parseLong((String) listZzf2.get(1)), 1 << (Integer.parseInt((String) listZzf2.get(2)) - 1)));
                            } catch (NumberFormatException e2) {
                                throw zzaz.zza(null, e2);
                            }
                        }
                        list.add(new zzaho(arrayList));
                    } else if (c5 != 2816 && c5 != 2817 && c5 != 2819 && c5 != 2820) {
                        throw new IllegalStateException();
                    }
                    i11++;
                }
            } else {
                long jZzd2 = zzadwVar.zzd();
                int i14 = this.zze - 20;
                zzen zzenVar2 = new zzen(i14);
                zzadwVar.zzi(zzenVar2.zzN(), 0, i14);
                int i15 = 0;
                while (i15 < i14 / 12) {
                    zzenVar2.zzM(i10);
                    short sZzD = zzenVar2.zzD();
                    if (sZzD == s10 || sZzD == s5 || sZzD == s3 || sZzD == 2819 || sZzD == 2820) {
                        i7 = i14;
                        this.zzc.add(new zzajm(sZzD, (jZzd2 - ((long) this.zze)) - ((long) zzenVar2.zzi()), zzenVar2.zzi()));
                    } else {
                        zzenVar2.zzM(8);
                        i7 = i14;
                    }
                    i15++;
                    i14 = i7;
                    i10 = 2;
                    s3 = 2817;
                    s5 = 2816;
                    s10 = 2192;
                }
                List list3 = this.zzc;
                if (list3.isEmpty()) {
                    zzaerVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzaerVar.zza = ((zzajm) list3.get(0)).zza;
                }
            }
        } else {
            zzen zzenVar3 = new zzen(8);
            zzadwVar.zzi(zzenVar3.zzN(), 0, 8);
            this.zze = zzenVar3.zzi() + 8;
            if (zzenVar3.zzg() != 1397048916) {
                zzaerVar.zza = 0L;
            } else {
                zzaerVar.zza = zzadwVar.zzf() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }
}
