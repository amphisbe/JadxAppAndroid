package com.ss.ttm.player;

import android.media.audiofx.AudioEffect;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AudioFormats {
    private static final int[] validSampleRates = {4000, 8000, 11025, 16000, 22050, 32000, 37800, 44056, 44100, 47250, 48000, 50000, 50400, 88200, 96000, 176400, 192000, 352800, 2822400, 5644800};
    private static boolean sDetectDlbDevices = false;
    private static boolean sDlbDevice = false;

    public static int getDefaultSampleRatesNB() {
        return validSampleRates.length;
    }

    public static int getMaxSupportedSampleRates(int[] iArr) {
        int length = validSampleRates.length - 3;
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = validSampleRates[i7];
        }
        return length;
    }

    @CalledByNative
    public static boolean isLicencedDolbyDevice() {
        if (sDetectDlbDevices) {
            return sDlbDevice;
        }
        AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
        int length = descriptorArrQueryEffects.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                break;
            }
            if (descriptorArrQueryEffects[i7].implementor.contains("Dolby Laboratories")) {
                sDlbDevice = true;
                break;
            }
            i7++;
        }
        sDetectDlbDevices = true;
        return sDlbDevice;
    }
}
