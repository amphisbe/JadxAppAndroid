package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzti {
    public final String zza;
    public final String zzb;
    public final String zzc;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzi;
    private int zzj;
    private int zzk;
    private float zzl;

    public zzti(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z3;
        this.zze = z11;
        this.zzf = z13;
        this.zzh = z14;
        this.zzi = zzay.zzj(str2);
        this.zzl = -3.4028235E38f;
        this.zzj = -1;
        this.zzk = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzti zzd(java.lang.String r13, java.lang.String r14, java.lang.String r15, @androidx.annotation.Nullable android.media.MediaCodecInfo.CodecCapabilities r16, boolean r17, boolean r18, boolean r19, boolean r20, boolean r21) {
        /*
            r4 = r16
            com.google.android.gms.internal.ads.zzti r12 = new com.google.android.gms.internal.ads.zzti
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L12
            java.lang.String r2 = "adaptive-playback"
            boolean r2 = r4.isFeatureSupported(r2)
            if (r2 == 0) goto L12
            r8 = r0
            goto L13
        L12:
            r8 = r1
        L13:
            if (r4 == 0) goto L1f
            java.lang.String r2 = "tunneled-playback"
            boolean r2 = r4.isFeatureSupported(r2)
            if (r2 == 0) goto L1f
            r9 = r0
            goto L20
        L1f:
            r9 = r1
        L20:
            if (r21 != 0) goto L2c
            if (r4 == 0) goto L2e
            java.lang.String r2 = "secure-playback"
            boolean r2 = r4.isFeatureSupported(r2)
            if (r2 == 0) goto L2e
        L2c:
            r10 = r0
            goto L2f
        L2e:
            r10 = r1
        L2f:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 35
            if (r2 < r3) goto L59
            if (r4 == 0) goto L59
            java.lang.String r2 = "detached-surface"
            boolean r2 = r4.isFeatureSupported(r2)
            if (r2 == 0) goto L59
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r3 = "Xiaomi"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L59
            java.lang.String r3 = "OPPO"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L59
            java.lang.String r3 = "realme"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L5b
        L59:
            r11 = r1
            goto L5c
        L5b:
            r11 = r0
        L5c:
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzti.zzd(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.internal.ads.zzti");
    }

    private static Point zzj(MediaCodecInfo.VideoCapabilities videoCapabilities, int i7, int i9) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzex.zza;
        return new Point((((i7 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i9 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzk(String str) {
        String str2 = zzex.zza;
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("NoSupport [", str, "] [");
        sbK.append(this.zza);
        sbK.append(", ");
        zzea.zzb(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, com.mbridge.msdk.video.bt.component.e.j(sbK, this.zzb, "] [", str2, "]"));
    }

    private static boolean zzl(MediaCodecInfo.VideoCapabilities videoCapabilities, int i7, int i9, double d9) {
        Point pointZzj = zzj(videoCapabilities, i7, i9);
        int i10 = pointZzj.x;
        int i11 = pointZzj.y;
        if (d9 == -1.0d || d9 < 1.0d) {
            return videoCapabilities.isSizeSupported(i10, i11);
        }
        double dFloor = Math.floor(d9);
        if (!videoCapabilities.areSizeAndRateSupported(i10, i11, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i10, i11);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzm(com.google.android.gms.internal.ads.zzz r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzti.zzm(com.google.android.gms.internal.ads.zzz, boolean):boolean");
    }

    private final boolean zzn(zzz zzzVar) {
        return (Objects.equals(zzzVar.zzo, MimeTypes.AUDIO_FLAC) && zzzVar.zzI == 22 && Build.VERSION.SDK_INT < 34 && this.zza.equals("c2.android.flac.decoder")) ? false : true;
    }

    private final boolean zzo(zzz zzzVar) {
        String str = this.zzb;
        return str.equals(zzzVar.zzo) || str.equals(zzuc.zzb(zzzVar));
    }

    public final String toString() {
        return this.zza;
    }

    public final float zza(int i7, int i9) {
        if (!this.zzi) {
            return -3.4028235E38f;
        }
        float f5 = this.zzl;
        if (f5 != -3.4028235E38f && this.zzj == i7 && this.zzk == i9) {
            return f5;
        }
        float f10 = 1024.0f;
        if (!zzh(i7, i9, 1024.0d)) {
            float f11 = 0.0f;
            while (true) {
                float f12 = f10 - f11;
                if (Math.abs(f12) <= 5.0f) {
                    break;
                }
                float f13 = (f12 / 2.0f) + f11;
                boolean zZzh = zzh(i7, i9, f13);
                if (true == zZzh) {
                    f11 = f13;
                }
                if (true != zZzh) {
                    f10 = f13;
                }
            }
            f10 = f11;
        }
        this.zzl = f10;
        this.zzj = i7;
        this.zzk = i9;
        return f10;
    }

    @Nullable
    public final Point zzb(int i7, int i9) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzj(videoCapabilities, i7, i9);
    }

    public final zzie zzc(zzz zzzVar, zzz zzzVar2) {
        int i7;
        int i9 = true != Objects.equals(zzzVar.zzo, zzzVar2.zzo) ? 8 : 0;
        if (this.zzi) {
            if (zzzVar.zzA != zzzVar2.zzA) {
                i9 |= 1024;
            }
            boolean z3 = (zzzVar.zzv == zzzVar2.zzv && zzzVar.zzw == zzzVar2.zzw) ? false : true;
            if (!this.zze && z3) {
                i9 |= 512;
            }
            zzk zzkVar = zzzVar.zzE;
            if ((!zzk.zzg(zzkVar) || !zzk.zzg(zzzVar2.zzE)) && !Objects.equals(zzkVar, zzzVar2.zzE)) {
                i9 |= 2048;
            }
            String str = this.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzzVar.zzd(zzzVar2)) {
                i9 |= 2;
            }
            int i10 = zzzVar.zzx;
            if (i10 != -1 && (i7 = zzzVar.zzy) != -1 && i10 == zzzVar2.zzx && i7 == zzzVar2.zzy && z3) {
                i9 |= 2;
            }
            if (i9 == 0) {
                return new zzie(str, zzzVar, zzzVar2, true == zzzVar.zzd(zzzVar2) ? 3 : 2, 0);
            }
        } else {
            if (zzzVar.zzG != zzzVar2.zzG) {
                i9 |= 4096;
            }
            if (zzzVar.zzH != zzzVar2.zzH) {
                i9 |= 8192;
            }
            if (zzzVar.zzI != zzzVar2.zzI) {
                i9 |= 16384;
            }
            if (i9 == 0 && MimeTypes.AUDIO_AAC.equals(this.zzb)) {
                int i11 = zzuc.zza;
                Pair pairZza = zzdk.zza(zzzVar);
                Pair pairZza2 = zzdk.zza(zzzVar2);
                if (pairZza != null && pairZza2 != null) {
                    int iIntValue = ((Integer) pairZza.first).intValue();
                    int iIntValue2 = ((Integer) pairZza2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new zzie(this.zza, zzzVar, zzzVar2, 3, 0);
                    }
                }
            }
            if (!zzzVar.zzd(zzzVar2)) {
                i9 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i9 |= 2;
            }
            if (i9 == 0) {
                return new zzie(this.zza, zzzVar, zzzVar2, 1, 0);
            }
        }
        return new zzie(this.zza, zzzVar, zzzVar2, 0, i9);
    }

    public final boolean zze(zzz zzzVar) {
        return zzo(zzzVar) && zzm(zzzVar, false) && zzn(zzzVar);
    }

    public final boolean zzf(zzz zzzVar) throws zztw {
        int i7;
        if (!zzo(zzzVar) || !zzm(zzzVar, true) || !zzn(zzzVar)) {
            return false;
        }
        if (this.zzi) {
            int i9 = zzzVar.zzv;
            if (i9 <= 0 || (i7 = zzzVar.zzw) <= 0) {
                return true;
            }
            return zzh(i9, i7, zzzVar.zzz);
        }
        int i10 = zzzVar.zzH;
        if (i10 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzk("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzk("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i10)) {
                zzk(AbstractC3879d.k(i10, "sampleRate.support, "));
                return false;
            }
        }
        int i11 = zzzVar.zzG;
        if (i11 == -1) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
        if (codecCapabilities2 == null) {
            zzk("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            zzk("channelCount.aCaps");
            return false;
        }
        String str = this.zza;
        String str2 = this.zzb;
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2)) {
            int i12 = MimeTypes.AUDIO_AC3.equals(str2) ? 6 : MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
            StringBuilder sbO = N.o(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", str, ", [", " to ");
            sbO.append(i12);
            sbO.append("]");
            zzea.zzf(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sbO.toString());
            maxInputChannelCount = i12;
        }
        if (maxInputChannelCount >= i11) {
            return true;
        }
        zzk(AbstractC3879d.k(i11, "channelCount.support, "));
        return false;
    }

    public final boolean zzg(zzz zzzVar) {
        if (this.zzi) {
            return this.zze;
        }
        int i7 = zzuc.zza;
        Pair pairZza = zzdk.zza(zzzVar);
        return pairZza != null && ((Integer) pairZza.first).intValue() == 42;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzh(int r9, int r10, double r11) {
        /*
            r8 = this;
            android.media.MediaCodecInfo$CodecCapabilities r0 = r8.zzd
            r1 = 0
            if (r0 != 0) goto Lb
            java.lang.String r9 = "sizeAndRate.caps"
            r8.zzk(r9)
            return r1
        Lb:
            android.media.MediaCodecInfo$VideoCapabilities r0 = r0.getVideoCapabilities()
            if (r0 != 0) goto L17
            java.lang.String r9 = "sizeAndRate.vCaps"
            r8.zzk(r9)
            return r1
        L17:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            r4 = 1
            java.lang.String r5 = "@"
            java.lang.String r6 = "x"
            if (r2 < r3) goto L3e
            int r2 = com.google.android.gms.internal.ads.zztk.zza(r0, r9, r10, r11)
            r3 = 2
            if (r2 != r3) goto L2a
            goto L99
        L2a:
            if (r2 == r4) goto L2d
            goto L3e
        L2d:
            java.lang.String r0 = "sizeAndRate.cover, "
            java.lang.StringBuilder r9 = m.AbstractC3879d.s(r0, r9, r6, r10, r5)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r8.zzk(r9)
            return r1
        L3e:
            boolean r2 = zzl(r0, r9, r10, r11)
            if (r2 != 0) goto L99
            if (r9 >= r10) goto L88
            java.lang.String r2 = r8.zza
            java.lang.String r3 = "OMX.MTK.VIDEO.DECODER.HEVC"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L5a
            java.lang.String r3 = "mcv5a"
            java.lang.String r7 = android.os.Build.DEVICE
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L88
        L5a:
            boolean r0 = zzl(r0, r10, r9, r11)
            if (r0 != 0) goto L61
            goto L88
        L61:
            java.lang.String r0 = "sizeAndRate.rotated, "
            java.lang.StringBuilder r9 = m.AbstractC3879d.s(r0, r9, r6, r10, r5)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = r8.zzb
            java.lang.String r11 = com.google.android.gms.internal.ads.zzex.zza
            java.lang.String r12 = "AssumedSupport ["
            java.lang.String r0 = "] ["
            java.lang.String r1 = ", "
            java.lang.StringBuilder r9 = Z1.a.q(r12, r9, r0, r2, r1)
            java.lang.String r12 = "]"
            java.lang.String r9 = com.mbridge.msdk.video.bt.component.e.j(r9, r10, r0, r11, r12)
            java.lang.String r10 = "MediaCodecInfo"
            com.google.android.gms.internal.ads.zzea.zzb(r10, r9)
            goto L99
        L88:
            java.lang.String r0 = "sizeAndRate.support, "
            java.lang.StringBuilder r9 = m.AbstractC3879d.s(r0, r9, r6, r10, r5)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r8.zzk(r9)
            return r1
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzti.zzh(int, int, double):boolean");
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzi() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }
}
