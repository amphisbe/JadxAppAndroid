package com.bytedance.sdk.openadsdk.core.cMH;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.just.agentweb.DefaultWebClient;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public static String ZAy(String str) {
        return TextUtils.isEmpty(str) ? str : ZAy(TH.JA().th(), str);
    }

    public static String ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith(DefaultWebClient.HTTP_SCHEME) || str2.startsWith(DefaultWebClient.HTTPS_SCHEME)) {
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            return AbstractC3879d.n(str, "/static/", str2);
        }
        return AbstractC3879d.n(str, "static/", str2);
    }
}
