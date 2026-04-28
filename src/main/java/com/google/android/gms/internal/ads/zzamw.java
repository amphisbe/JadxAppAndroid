package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzamw implements zzaom {
    private final List zza;

    public zzamw(int i7, List list) {
        this.zza = list;
    }

    private final zzaod zzc(zzaol zzaolVar) {
        return new zzaod(zze(zzaolVar), "video/mp2t");
    }

    private final zzaor zzd(zzaol zzaolVar) {
        return new zzaor(zze(zzaolVar), "video/mp2t");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    private final List zze(zzaol zzaolVar) {
        String str;
        int i7;
        List listSingletonList;
        zzen zzenVar = new zzen(zzaolVar.zze);
        ArrayList arrayList = this.zza;
        while (zzenVar.zza() > 0) {
            int iZzm = zzenVar.zzm();
            int iZzc = zzenVar.zzc() + zzenVar.zzm();
            if (iZzm == 134) {
                arrayList = new ArrayList();
                int iZzm2 = zzenVar.zzm() & 31;
                for (int i9 = 0; i9 < iZzm2; i9++) {
                    String strZzB = zzenVar.zzB(3, StandardCharsets.UTF_8);
                    int iZzm3 = zzenVar.zzm();
                    boolean z3 = (iZzm3 & 128) != 0;
                    if (z3) {
                        i7 = iZzm3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i7 = 1;
                    }
                    byte bZzm = (byte) zzenVar.zzm();
                    zzenVar.zzM(1);
                    if (z3) {
                        int i10 = bZzm & 64;
                        int i11 = zzdk.zza;
                        listSingletonList = Collections.singletonList(i10 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    zzx zzxVar = new zzx();
                    zzxVar.zzah(str);
                    zzxVar.zzW(strZzB);
                    zzxVar.zzB(i7);
                    zzxVar.zzT(listSingletonList);
                    arrayList.add(zzxVar.zzan());
                }
            }
            zzenVar.zzL(iZzc);
            arrayList = arrayList;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzaom
    public final SparseArray zza() {
        return new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.zzaom
    @Nullable
    public final zzaoo zzb(int i7, zzaol zzaolVar) {
        if (i7 != 2) {
            if (i7 == 3 || i7 == 4) {
                return new zzant(new zzanl(zzaolVar.zzb, zzaolVar.zza(), "video/mp2t"));
            }
            if (i7 == 21) {
                return new zzant(new zzanj("video/mp2t"));
            }
            if (i7 == 27) {
                return new zzant(new zzang(zzc(zzaolVar), false, false, "video/mp2t"));
            }
            if (i7 == 36) {
                return new zzant(new zzani(zzc(zzaolVar), "video/mp2t"));
            }
            if (i7 == 45) {
                return new zzant(new zzanm("video/mp2t"));
            }
            if (i7 == 89) {
                return new zzant(new zzamy(zzaolVar.zzd, "video/mp2t"));
            }
            if (i7 == 172) {
                return new zzant(new zzamt(zzaolVar.zzb, zzaolVar.zza(), "video/mp2t"));
            }
            if (i7 == 257) {
                return new zzaob(new zzans("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i7 != 128) {
                if (i7 != 129) {
                    if (i7 != 138) {
                        if (i7 == 139) {
                            return new zzant(new zzamx(zzaolVar.zzb, zzaolVar.zza(), 5408, "video/mp2t"));
                        }
                        switch (i7) {
                            case 15:
                                return new zzant(new zzamv(false, zzaolVar.zzb, zzaolVar.zza(), "video/mp2t"));
                            case 16:
                                return new zzant(new zzane(zzd(zzaolVar), "video/mp2t"));
                            case 17:
                                return new zzant(new zzank(zzaolVar.zzb, zzaolVar.zza(), "video/mp2t"));
                            default:
                                switch (i7) {
                                    case 134:
                                        return new zzaob(new zzans(MimeTypes.APPLICATION_SCTE35, "video/mp2t"));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                    return new zzant(new zzamx(zzaolVar.zzb, zzaolVar.zza(), 4096, "video/mp2t"));
                }
                return new zzant(new zzamr(zzaolVar.zzb, zzaolVar.zza(), "video/mp2t"));
            }
        }
        return new zzant(new zzanb(zzd(zzaolVar), "video/mp2t"));
    }

    public zzamw() {
        this(0);
    }

    public zzamw(int i7) {
        this.zza = zzfyq.zzn();
    }
}
