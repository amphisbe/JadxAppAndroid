package com.bytedance.sdk.openadsdk.CjQ;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.SEt;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pc extends ZAy {
    public static JXf ZAy;

    public static String ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, String str) {
        JXf jXfZAy;
        Map map;
        if (!SEt.JXf() || (jXfZAy = ed.ZAy("net")) == null || (map = (Map) jXfZAy.ZAy(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                jXf.ed(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
