package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineUtils {
    public static final int SENSITIVE_SCENE_GUEST_MODE = 3;
    public static final int SENSITIVE_SCENE_NONE = 0;
    public static final int SENSITIVE_SCENE_TEEN_MODE = 2;
    public static final int SENSITIVE_SCENE_USER_DISAGREE = 1;
    private static final String TAG = "TTVideoEngineUtils";
    public static int sEnableHTTPSForFetch = 1;
    public static int sSensitiveScene;

    public static String BuildHttpsApi(String str) {
        if (sEnableHTTPSForFetch != 1 || TextUtils.isEmpty(str) || !str.startsWith(DefaultWebClient.HTTP_SCHEME)) {
            return str;
        }
        TTVideoEngineLog.i(TAG, "fetch api need replace https");
        return str.replaceFirst(DefaultWebClient.HTTP_SCHEME, DefaultWebClient.HTTPS_SCHEME);
    }

    public static <T> void addToList(ArrayList<T> arrayList, T t10) {
        if (arrayList == null) {
            return;
        }
        if (!TTVideoEngine.sBuryDataOptimize || arrayList.size() >= 100) {
            arrayList.add(t10);
        } else {
            arrayList.add(t10);
        }
    }

    public static int getSensitiveScene() {
        boolean zBooleanValue;
        int i7;
        if (VideoEventLoggerV2.sIsColdStart == 1 && (i7 = sSensitiveScene) > 0) {
            return i7;
        }
        try {
            boolean zBooleanValue2 = ((Boolean) Class.forName("com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils").getMethod("isUserAgreePrivacyPolicy", null).invoke(null, null)).booleanValue();
            TTVideoEngineLog.d(TAG, "isUserAgreePrivacyPolicy:" + zBooleanValue2);
            if (!zBooleanValue2) {
                return 1;
            }
        } catch (Exception e2) {
            TTVideoEngineLog.e(TAG, "get PrivacyPolicy failed:" + e2.toString());
        }
        try {
            Class<?> cls = Class.forName("com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider");
            try {
                boolean zBooleanValue3 = ((Boolean) Class.forName("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService").getMethod("isTeenModeON", null).invoke(cls.getMethod("teenModeService", null).invoke(null, null), null)).booleanValue();
                TTVideoEngineLog.d(TAG, "isTeenModeOn:" + zBooleanValue3);
                if (zBooleanValue3) {
                    return 2;
                }
            } catch (Exception e10) {
                TTVideoEngineLog.e(TAG, "get teenModeService failed:" + e10.toString());
            }
            try {
                zBooleanValue = ((Boolean) Class.forName("com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService").getMethod("isGuestMode", null).invoke(cls.getMethod("businessService", null).invoke(null, null), null)).booleanValue();
                TTVideoEngineLog.d(TAG, "isGuestMode:" + zBooleanValue);
            } catch (Exception e11) {
                TTVideoEngineLog.e(TAG, "get businessService failed:" + e11.toString());
            }
            return zBooleanValue ? 3 : -1;
        } catch (Exception e12) {
            TTVideoEngineLog.e(TAG, "get ComplianceServiceProvider failed:" + e12.toString());
            return -1;
        }
    }

    public static boolean isFlagOn(long j, long j9) {
        return (j & j9) != 0;
    }

    public static void setSensitiveScene(int i7) {
        if (i7 == 0 || i7 == 1 || i7 == 2 || i7 == 3) {
            sSensitiveScene = i7;
        }
    }

    public static <T> void addToList(ArrayList<T> arrayList, T t10, int i7) {
        if (arrayList == null || i7 < 0) {
            return;
        }
        if (TTVideoEngine.sBuryDataOptimize && arrayList.size() < i7) {
            arrayList.add(t10);
        } else {
            arrayList.add(t10);
        }
    }
}
