package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 448, 512, 576, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK};
    private static final int[] zzg = {69, 87, 104, 121, 139, 174, 208, 243, MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, 348, 417, TTVideoEngineInterface.PLAYER_OPTION_SET_NETSPEED_LEVEL, 557, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_LIVE_PACKET_READ_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_OFFER_CREATED_TIME, 975, 1114, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return zzb[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b8 = bArr[4];
            return zzf((b8 & 192) >> 6, b8 & 63);
        }
        int i7 = bArr[2] & 7;
        int i9 = ((bArr[3] & 255) | (i7 << 8)) + 1;
        return i9 + i9;
    }

    public static zzz zzc(zzen zzenVar, String str, @Nullable String str2, @Nullable zzs zzsVar) {
        zzem zzemVar = new zzem();
        zzemVar.zzj(zzenVar);
        int i7 = zzc[zzemVar.zzd(2)];
        zzemVar.zzn(8);
        int i9 = zze[zzemVar.zzd(3)];
        if (zzemVar.zzd(1) != 0) {
            i9++;
        }
        int i10 = zzf[zzemVar.zzd(5)] * 1000;
        zzemVar.zzf();
        zzenVar.zzL(zzemVar.zzb());
        zzx zzxVar = new zzx();
        zzxVar.zzS(str);
        zzxVar.zzah(MimeTypes.AUDIO_AC3);
        zzxVar.zzD(i9);
        zzxVar.zzai(i7);
        zzxVar.zzL(zzsVar);
        zzxVar.zzW(str2);
        zzxVar.zzC(i10);
        zzxVar.zzac(i10);
        return zzxVar.zzan();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzz zzd(com.google.android.gms.internal.ads.zzen r7, java.lang.String r8, @androidx.annotation.Nullable java.lang.String r9, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzs r10) {
        /*
            com.google.android.gms.internal.ads.zzem r0 = new com.google.android.gms.internal.ads.zzem
            r0.<init>()
            r0.zzj(r7)
            r1 = 13
            int r1 = r0.zzd(r1)
            int r1 = r1 * 1000
            r2 = 3
            r0.zzn(r2)
            r3 = 2
            int r3 = r0.zzd(r3)
            int[] r4 = com.google.android.gms.internal.ads.zzacu.zzc
            r3 = r4[r3]
            r4 = 10
            r0.zzn(r4)
            int[] r4 = com.google.android.gms.internal.ads.zzacu.zze
            int r5 = r0.zzd(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.zzd(r5)
            if (r6 == 0) goto L33
            int r4 = r4 + 1
        L33:
            r0.zzn(r2)
            r2 = 4
            int r2 = r0.zzd(r2)
            r0.zzn(r5)
            if (r2 <= 0) goto L4f
            r2 = 6
            r0.zzn(r2)
            int r2 = r0.zzd(r5)
            if (r2 == 0) goto L4c
            int r4 = r4 + 2
        L4c:
            r0.zzn(r5)
        L4f:
            int r2 = r0.zza()
            r6 = 7
            if (r2 <= r6) goto L62
            r0.zzn(r6)
            int r2 = r0.zzd(r5)
            if (r2 == 0) goto L62
            java.lang.String r2 = "audio/eac3-joc"
            goto L64
        L62:
            java.lang.String r2 = "audio/eac3"
        L64:
            r0.zzf()
            int r0 = r0.zzb()
            r7.zzL(r0)
            com.google.android.gms.internal.ads.zzx r7 = new com.google.android.gms.internal.ads.zzx
            r7.<init>()
            r7.zzS(r8)
            r7.zzah(r2)
            r7.zzD(r4)
            r7.zzai(r3)
            r7.zzL(r10)
            r7.zzW(r9)
            r7.zzac(r1)
            com.google.android.gms.internal.ads.zzz r7 = r7.zzan()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacu.zzd(com.google.android.gms.internal.ads.zzen, java.lang.String, java.lang.String, com.google.android.gms.internal.ads.zzs):com.google.android.gms.internal.ads.zzz");
    }

    public static zzacs zze(zzem zzemVar) {
        int i7;
        int i9;
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iZzc = zzemVar.zzc();
        zzemVar.zzn(40);
        int iZzd = zzemVar.zzd(5);
        zzemVar.zzl(iZzc);
        int i19 = -1;
        if (iZzd > 10) {
            zzemVar.zzn(16);
            int iZzd2 = zzemVar.zzd(2);
            if (iZzd2 == 0) {
                i19 = 0;
            } else if (iZzd2 == 1) {
                i19 = 1;
            } else if (iZzd2 == 2) {
                i19 = 2;
            }
            zzemVar.zzn(3);
            int iZzd3 = zzemVar.zzd(11) + 1;
            int iZzd4 = zzemVar.zzd(2);
            if (iZzd4 == 3) {
                i15 = zzd[zzemVar.zzd(2)];
                i16 = 6;
                i14 = 3;
            } else {
                int iZzd5 = zzemVar.zzd(2);
                int i20 = zzb[iZzd5];
                i14 = iZzd5;
                i15 = zzc[iZzd4];
                i16 = i20;
            }
            int i21 = iZzd3 + iZzd3;
            int i22 = (i21 * i15) / (i16 * 32);
            int iZzd6 = zzemVar.zzd(3);
            boolean zZzp = zzemVar.zzp();
            i7 = zze[iZzd6] + (zZzp ? 1 : 0);
            zzemVar.zzn(10);
            if (zzemVar.zzp()) {
                zzemVar.zzn(8);
            }
            if (iZzd6 == 0) {
                zzemVar.zzn(5);
                if (zzemVar.zzp()) {
                    zzemVar.zzn(8);
                }
                i17 = 0;
                iZzd6 = 0;
            } else {
                i17 = iZzd6;
            }
            if (i19 == 1) {
                if (zzemVar.zzp()) {
                    zzemVar.zzn(16);
                }
                i18 = 1;
            } else {
                i18 = i19;
            }
            if (zzemVar.zzp()) {
                if (i17 > 2) {
                    zzemVar.zzn(2);
                }
                if ((i17 & 1) != 0 && i17 > 2) {
                    zzemVar.zzn(6);
                }
                if ((i17 & 4) != 0) {
                    zzemVar.zzn(6);
                }
                if (zZzp && zzemVar.zzp()) {
                    zzemVar.zzn(5);
                }
                if (i18 == 0) {
                    if (zzemVar.zzp()) {
                        zzemVar.zzn(6);
                    }
                    if (i17 == 0 && zzemVar.zzp()) {
                        zzemVar.zzn(6);
                    }
                    if (zzemVar.zzp()) {
                        zzemVar.zzn(6);
                    }
                    int iZzd7 = zzemVar.zzd(2);
                    if (iZzd7 == 1) {
                        zzemVar.zzn(5);
                    } else if (iZzd7 == 2) {
                        zzemVar.zzn(12);
                    } else if (iZzd7 == 3) {
                        int iZzd8 = zzemVar.zzd(5);
                        if (zzemVar.zzp()) {
                            zzemVar.zzn(5);
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(4);
                            }
                            if (zzemVar.zzp()) {
                                if (zzemVar.zzp()) {
                                    zzemVar.zzn(4);
                                }
                                if (zzemVar.zzp()) {
                                    zzemVar.zzn(4);
                                }
                            }
                        }
                        if (zzemVar.zzp()) {
                            zzemVar.zzn(5);
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(7);
                                if (zzemVar.zzp()) {
                                    zzemVar.zzn(8);
                                }
                            }
                        }
                        zzemVar.zzn((iZzd8 + 2) * 8);
                        zzemVar.zzf();
                    }
                    if (i17 < 2) {
                        if (zzemVar.zzp()) {
                            zzemVar.zzn(14);
                        }
                        if (iZzd6 == 0 && zzemVar.zzp()) {
                            zzemVar.zzn(14);
                        }
                    }
                    if (!zzemVar.zzp()) {
                        i18 = 0;
                    } else if (i14 == 0) {
                        zzemVar.zzn(5);
                        i18 = 0;
                        i14 = 0;
                    } else {
                        for (int i23 = 0; i23 < i16; i23++) {
                            if (zzemVar.zzp()) {
                                zzemVar.zzn(5);
                            }
                        }
                        i18 = 0;
                    }
                }
            }
            if (zzemVar.zzp()) {
                zzemVar.zzn(5);
                if (i17 == 2) {
                    zzemVar.zzn(4);
                    i17 = 2;
                }
                if (i17 >= 6) {
                    zzemVar.zzn(2);
                }
                if (zzemVar.zzp()) {
                    zzemVar.zzn(8);
                }
                if (i17 == 0 && zzemVar.zzp()) {
                    zzemVar.zzn(8);
                }
                if (iZzd4 < 3) {
                    zzemVar.zzm();
                }
            }
            if (i18 == 0 && i14 != 3) {
                zzemVar.zzm();
            }
            if (i18 == 2 && (i14 == 3 || zzemVar.zzp())) {
                zzemVar.zzn(6);
            }
            str = (zzemVar.zzp() && zzemVar.zzd(6) == 1 && zzemVar.zzd(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i9 = i19;
            i11 = i21;
            i12 = i15;
            i13 = i16 * 256;
            i10 = i22;
        } else {
            zzemVar.zzn(32);
            int iZzd9 = zzemVar.zzd(2);
            String str2 = iZzd9 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iZzd10 = zzemVar.zzd(6);
            int i24 = zzf[iZzd10 / 2] * 1000;
            int iZzf = zzf(iZzd9, iZzd10);
            zzemVar.zzn(8);
            int iZzd11 = zzemVar.zzd(3);
            if ((iZzd11 & 1) != 0 && iZzd11 != 1) {
                zzemVar.zzn(2);
            }
            if ((iZzd11 & 4) != 0) {
                zzemVar.zzn(2);
            }
            if (iZzd11 == 2) {
                zzemVar.zzn(2);
            }
            int i25 = iZzd9 < 3 ? zzc[iZzd9] : -1;
            i7 = zze[iZzd11] + (zzemVar.zzp() ? 1 : 0);
            i9 = -1;
            str = str2;
            i10 = i24;
            i11 = iZzf;
            i12 = i25;
            i13 = 1536;
        }
        return new zzacs(str, i9, i7, i12, i11, i13, i10, null);
    }

    private static int zzf(int i7, int i9) {
        int i10;
        if (i7 < 0 || i7 >= 3 || i9 < 0 || (i10 = i9 >> 1) >= 19) {
            return -1;
        }
        int i11 = zzc[i7];
        if (i11 == 44100) {
            int i12 = zzg[i10] + (i9 & 1);
            return i12 + i12;
        }
        int i13 = zzf[i10];
        return i11 == 32000 ? i13 * 6 : i13 * 4;
    }
}
