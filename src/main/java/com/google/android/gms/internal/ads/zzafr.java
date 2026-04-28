package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
final class zzafr implements zzafj {
    public final zzfyq zza;
    private final int zzb;

    private zzafr(int i7, zzfyq zzfyqVar) {
        this.zzb = i7;
        this.zza = zzfyqVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static zzafr zzc(int i7, zzen zzenVar) {
        zzafj zzafsVar;
        String str;
        zzfyn zzfynVar = new zzfyn();
        int iZzd = zzenVar.zzd();
        int iZzb = -2;
        while (zzenVar.zza() > 8) {
            int iZzi = zzenVar.zzi();
            int iZzc = zzenVar.zzc() + zzenVar.zzi();
            zzenVar.zzK(iZzc);
            if (iZzi != 1414744396) {
                zzafs zzafsVar2 = null;
                switch (iZzi) {
                    case 1718776947:
                        if (iZzb != 2) {
                            if (iZzb == 1) {
                                int iZzk = zzenVar.zzk();
                                String str2 = iZzk != 1 ? iZzk != 85 ? iZzk != 255 ? iZzk != 8192 ? iZzk != 8193 ? null : MimeTypes.AUDIO_DTS : MimeTypes.AUDIO_AC3 : MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_MPEG : MimeTypes.AUDIO_RAW;
                                if (str2 != null) {
                                    int iZzk2 = zzenVar.zzk();
                                    int iZzi2 = zzenVar.zzi();
                                    zzenVar.zzM(6);
                                    int iZzn = zzex.zzn(zzenVar.zzk(), ByteOrder.LITTLE_ENDIAN);
                                    int iZzk3 = zzenVar.zza() > 0 ? zzenVar.zzk() : 0;
                                    zzx zzxVar = new zzx();
                                    zzxVar.zzah(str2);
                                    zzxVar.zzD(iZzk2);
                                    zzxVar.zzai(iZzi2);
                                    if (str2.equals(MimeTypes.AUDIO_RAW) && iZzn != 0) {
                                        zzxVar.zzab(iZzn);
                                    }
                                    if (str2.equals(MimeTypes.AUDIO_AAC) && iZzk3 > 0) {
                                        byte[] bArr = new byte[iZzk3];
                                        zzenVar.zzH(bArr, 0, iZzk3);
                                        zzxVar.zzT(zzfyq.zzo(bArr));
                                    }
                                    zzafsVar = new zzafs(zzxVar.zzan());
                                } else {
                                    N.r(iZzk, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                zzea.zzf("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzex.zzD(iZzb)));
                            }
                            break;
                        } else {
                            zzenVar.zzM(4);
                            int iZzi3 = zzenVar.zzi();
                            int iZzi4 = zzenVar.zzi();
                            zzenVar.zzM(4);
                            int iZzi5 = zzenVar.zzi();
                            switch (iZzi5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str == null) {
                                N.r(iZzi5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                            } else {
                                zzx zzxVar2 = new zzx();
                                zzxVar2.zzam(iZzi3);
                                zzxVar2.zzQ(iZzi4);
                                zzxVar2.zzah(str);
                                zzafsVar2 = new zzafs(zzxVar2.zzan());
                            }
                        }
                        zzafsVar = zzafsVar2;
                        break;
                    case 1751742049:
                        zzafsVar = zzafo.zzb(zzenVar);
                        break;
                    case 1752331379:
                        zzafsVar = zzafp.zzd(zzenVar);
                        break;
                    case 1852994675:
                        zzafsVar = zzaft.zzb(zzenVar);
                        break;
                    default:
                        zzafsVar = zzafsVar2;
                        break;
                }
            } else {
                zzafsVar = zzc(zzenVar.zzi(), zzenVar);
            }
            if (zzafsVar != null) {
                if (zzafsVar.zza() == 1752331379) {
                    iZzb = ((zzafp) zzafsVar).zzb();
                }
                zzfynVar.zzf(zzafsVar);
            }
            zzenVar.zzL(iZzc);
            zzenVar.zzK(iZzd);
        }
        return new zzafr(i7, zzfynVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return this.zzb;
    }

    @Nullable
    public final zzafj zzb(Class cls) {
        zzfyq zzfyqVar = this.zza;
        int size = zzfyqVar.size();
        int i7 = 0;
        while (i7 < size) {
            zzafj zzafjVar = (zzafj) zzfyqVar.get(i7);
            i7++;
            if (zzafjVar.getClass() == cls) {
                return zzafjVar;
            }
        }
        return null;
    }
}
