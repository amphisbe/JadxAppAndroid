package com.cicada.player.utils.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Range;
import com.cicada.player.utils.Logger;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public class MediaCodecUtils {
    private static final String TAG = "MediaCodecUtils";
    private static List<MediaCodecInfo> allDecoders;

    public static synchronized List<MediaCodecInfo> getCodecInfos(String str, boolean z3, MediaFormat mediaFormat) {
        ArrayList arrayList;
        try {
            if (allDecoders == null) {
                allDecoders = getDeviceDecodecs();
            }
            arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : allDecoders) {
                String codecMimeType = getCodecMimeType(mediaCodecInfo, str);
                if (codecMimeType != null) {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(codecMimeType);
                    if (isSecureSupport(z3, capabilitiesForType, codecMimeType) && isFormatSupport(mediaFormat, capabilitiesForType, codecMimeType)) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    private static String getCodecMimeType(MediaCodecInfo mediaCodecInfo, String str) {
        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
            if (str2.equalsIgnoreCase(str)) {
                return str2;
            }
        }
        return null;
    }

    private static List<MediaCodecInfo> getDeviceDecodecs() {
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (!mediaCodecInfo.isEncoder()) {
                arrayList.add(mediaCodecInfo);
            }
        }
        return arrayList;
    }

    private static int getFormatInteger(MediaFormat mediaFormat, String str, int i7) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i7;
    }

    public static synchronized boolean isDolbyAudioSupport() {
        boolean z3;
        String str;
        try {
            Logger.i(TAG, "isDolbyAudioSupport begin");
            boolean z7 = false;
            try {
                if (allDecoders == null) {
                    allDecoders = getDeviceDecodecs();
                }
                z3 = false;
                for (MediaCodecInfo mediaCodecInfo : allDecoders) {
                    try {
                        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                            String str3 = TAG;
                            Logger.i(str3, "decoder mime:" + str2 + ", name:" + mediaCodecInfo.getName());
                            if (!str2.equals("audio/ac4") && str2.equals(MimeTypes.AUDIO_E_AC3)) {
                                if (mediaCodecInfo.getCapabilitiesForType(str2) != null) {
                                    MediaCodecInfo.AudioCapabilities audioCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getAudioCapabilities();
                                    int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
                                    if (audioCapabilities == null || supportedSampleRates == null) {
                                        str = "decoder mime:audio/eac3 getAudioCapabilities is null";
                                    } else {
                                        String str4 = new String("");
                                        for (int i7 : supportedSampleRates) {
                                            str4 = (str4 + String.valueOf(i7)) + ", ";
                                        }
                                        Logger.i(TAG, "find dolby decodeer, cap:" + audioCapabilities.getMaxInputChannelCount() + "," + str4);
                                        z3 = true;
                                    }
                                } else {
                                    str = "decoder mime:audio/eac3 getCapabilitiesForType is null";
                                }
                                Logger.e(str3, str);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z7 = z3;
                        Logger.e(TAG, "found exception: " + e.getMessage());
                        z3 = z7;
                    }
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z3;
    }

    private static boolean isFormatSupport(MediaFormat mediaFormat, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean zStartsWith = str.startsWith("video");
        boolean zStartsWith2 = str.startsWith("audio");
        boolean z3 = false;
        if (!zStartsWith) {
            if (!zStartsWith2) {
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                Logger.e(TAG, "audio format not support! audioCapabilities == null");
                return false;
            }
            int formatInteger = getFormatInteger(mediaFormat, com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE, -1);
            int formatInteger2 = getFormatInteger(mediaFormat, com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, -1);
            boolean z7 = formatInteger == -1 || audioCapabilities.isSampleRateSupported(formatInteger);
            int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
            boolean z10 = z7 && (formatInteger2 == -1 || maxInputChannelCount >= formatInteger2);
            if (!z10) {
                String str2 = TAG;
                StringBuilder sbQ = AbstractC3879d.q(formatInteger, "audio format not support! sampleRate=", ", supportedSampleRates=");
                sbQ.append(Arrays.toString(audioCapabilities.getSupportedSampleRates()));
                sbQ.append(", channelCount=");
                sbQ.append(formatInteger2);
                sbQ.append(", maxInputChannelCount=");
                sbQ.append(maxInputChannelCount);
                Logger.e(str2, sbQ.toString());
            }
            return z10;
        }
        int formatInteger3 = getFormatInteger(mediaFormat, "width", -1);
        int formatInteger4 = getFormatInteger(mediaFormat, "height", -1);
        if (formatInteger3 <= 0 || formatInteger4 <= 0) {
            return true;
        }
        int iMax = Math.max(formatInteger3, formatInteger4);
        int iMin = Math.min(formatInteger3, formatInteger4);
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            Logger.e(TAG, "video format not support! videoCapabilities == null");
        } else {
            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
            Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
            boolean zContains = supportedWidths.contains(Integer.valueOf(iMax));
            boolean zContains2 = supportedHeights.contains(Integer.valueOf(iMin));
            if (zContains && zContains2) {
                z3 = true;
            }
            if (!z3) {
                String str3 = TAG;
                StringBuilder sbQ2 = AbstractC3879d.q(iMax, "video format not support! width[", "] not in widthRange [");
                sbQ2.append(supportedWidths.getLower());
                sbQ2.append(", ");
                sbQ2.append(supportedWidths.getUpper());
                sbQ2.append("] or height[");
                sbQ2.append(iMin);
                sbQ2.append("] not in heightRange[");
                sbQ2.append(supportedHeights.getLower());
                sbQ2.append(", ");
                sbQ2.append(supportedHeights.getUpper());
                sbQ2.append("]");
                Logger.e(str3, sbQ2.toString());
            }
            if (!z3) {
                Logger.w(TAG, "Still mark isFormatSupported = true, as some devices claim not support but can run actually");
                return true;
            }
        }
        return z3;
    }

    private static boolean isSecureSupport(boolean z3, MediaCodecInfo.CodecCapabilities codecCapabilities, String str) {
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("secure-playback");
        boolean zIsFeatureRequired = codecCapabilities.isFeatureRequired("secure-playback");
        if (z3 || !zIsFeatureRequired) {
            return !z3 || zIsFeatureSupported;
        }
        return false;
    }
}
