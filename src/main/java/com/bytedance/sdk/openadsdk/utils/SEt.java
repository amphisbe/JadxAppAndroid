package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes2.dex */
public class SEt {
    private static String ZAy;

    public static boolean JXf() {
        return false;
    }

    public static boolean ZAy() {
        return com.bytedance.sdk.component.utils.GEA.pc() && com.bytedance.sdk.openadsdk.core.JEb.ed().uLe() && com.bytedance.sdk.openadsdk.core.JEb.ed().blP();
    }

    public static String ed() {
        if (TextUtils.isEmpty(ZAy)) {
            ZAy = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return ZAy;
    }

    public static String ZAy(String str) {
        try {
            if (!ZAy()) {
                return str;
            }
            String strVN = com.bytedance.sdk.openadsdk.core.JEb.ed().VN();
            if (TextUtils.isEmpty(strVN)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(strVN)));
            return Uri.parse(str).buildUpon().appendQueryParameter(ed(), strVN).appendQueryParameter(TTVideoEngineInterface.PLAY_API_KEY_APPID, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
