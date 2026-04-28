package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class blP {
    public static void ZAy(Uri uri, com.bytedance.sdk.openadsdk.core.ms msVar) {
        if (msVar == null || !msVar.ZAy(uri)) {
            return;
        }
        try {
            msVar.ed(uri);
        } catch (Exception e2) {
            e2.toString();
        }
    }

    public static String ZAy(WebView webView, int i7) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i7;
    }
}
