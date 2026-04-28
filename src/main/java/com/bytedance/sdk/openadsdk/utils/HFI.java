package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class HFI {
    public static String ZAy(String str) {
        if (!com.bytedance.sdk.component.utils.GEA.pc() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.cMH cmh = new com.bytedance.sdk.openadsdk.core.model.cMH(com.bytedance.sdk.openadsdk.core.JEb.ed().TH());
        StringBuilder sb2 = new StringBuilder(str);
        Iterator<String> it = cmh.ed().iterator();
        while (it.hasNext()) {
            if (sb2.toString().contains(it.next())) {
                if (sb2.toString().contains("?")) {
                    sb2.append("&");
                    sb2.append(cmh.ZAy());
                } else {
                    sb2.append("?");
                    sb2.append(cmh.ZAy());
                }
            }
        }
        return sb2.toString();
    }
}
