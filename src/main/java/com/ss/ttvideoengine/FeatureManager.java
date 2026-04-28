package com.ss.ttvideoengine;

import android.text.TextUtils;
import com.pandora.ttlicense2.C;
import com.pandora.ttlicense2.LicenseManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FeatureManager {
    public static final String ABR = "abr";
    public static final String BASH = "bash";
    public static final String BVC1 = "bvc1";
    public static final String DASH = "dash";
    public static final String LITE = "lite";
    public static final String PCDN = "pcdn";
    public static final String PRELOAD = "preload";
    public static final String STRATEGY_CENTER = "strategy_center";
    public static final String SUPER_RESOLUTION = "super_resolution";
    private static final String TAG = "FeatureManager";
    public static final String VOLUME_BALANCE = "volume_balance";
    public static final String VR_PANORAMA = "vr_panorama";
    public static final String h266 = "h266";
    private static final List<String> VALUE_ADD_FEATURES = Arrays.asList("h266", "vr_panorama", "abr", "super_resolution", "lite");
    public static final String NET_SPEED = "net_speed";
    public static final String AUDIO_ONLY = "audio_only";
    public static final String HTTP_DNS = "http_dns";
    public static final String AUDIO_TRACK = "audio_track";
    public static final String NATIVE_MDL = "native_mdl";
    public static final String SUBTITLE_MASK = "subtitle_mask";
    private static final List<String> PREMIUM_FEATURES = Arrays.asList("bvc1", "dash", "bash", "preload", NET_SPEED, AUDIO_ONLY, HTTP_DNS, AUDIO_TRACK, "volume_balance", NATIVE_MDL, "strategy_center", SUBTITLE_MASK, "pcdn");

    private static List<String> getLicenseFeatures() {
        String sDKEdition = LicenseManager.getInstance().getSDKEdition(C.SDK.SDK_VOD_PLAY);
        return (TextUtils.equals(sDKEdition, C.Edition.EDITION_PREMIUM) || TextUtils.equals(sDKEdition, C.Edition.EDITION_ENTERPRISE)) ? PREMIUM_FEATURES : Collections.emptyList();
    }

    public static String getModuleName() {
        return C.SDK.SDK_VOD_PLAY;
    }

    private static List<String> getSDKFeatures() {
        return TextUtils.equals("standard_edition", C.Edition.EDITION_PREMIUM) ? PREMIUM_FEATURES : Collections.emptyList();
    }

    public static boolean hasPermission() {
        return LicenseManager.getInstance().checkSDKAuth(C.SDK.SDK_VOD_PLAY) == 1;
    }

    public static boolean isLicenseExpired() {
        return LicenseManager.getInstance().checkSDKAuth(C.SDK.SDK_VOD_PLAY) == 2;
    }

    public static boolean hasPermission(String str) {
        if (VALUE_ADD_FEATURES.contains(str)) {
            int iCheckFeatureAuth = LicenseManager.getInstance().checkFeatureAuth(C.SDK.SDK_VOD_PLAY, str);
            if (!TextUtils.equals("standard_edition", C.Edition.EDITION_PREMIUM)) {
                TTVideoEngineLog.e(TAG, "checkAuth failed feature " + str + ", SDK edition standard_edition");
                return false;
            }
            if (iCheckFeatureAuth == 1) {
                return true;
            }
            TTVideoEngineLog.e(TAG, "checkAuth failed feature " + str + ", license check result " + iCheckFeatureAuth);
            return false;
        }
        int iCheckSDKAuth = LicenseManager.getInstance().checkSDKAuth(C.SDK.SDK_VOD_PLAY);
        if (iCheckSDKAuth != 1) {
            TTVideoEngineLog.e(TAG, "checkAuth failed feature " + str + ", license check result " + iCheckSDKAuth);
            return false;
        }
        List<String> sDKFeatures = getSDKFeatures();
        List<String> licenseFeatures = getLicenseFeatures();
        if (!sDKFeatures.contains(str)) {
            TTVideoEngineLog.e(TAG, "checkAuth failed feature " + str + ", SDK edition standard_edition");
            return false;
        }
        if (licenseFeatures.contains(str)) {
            return true;
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("checkAuth failed feature ", str, ", license edition ");
        sbK.append(LicenseManager.getInstance().getSDKEdition(C.SDK.SDK_VOD_PLAY));
        TTVideoEngineLog.e(TAG, sbK.toString());
        return false;
    }
}
