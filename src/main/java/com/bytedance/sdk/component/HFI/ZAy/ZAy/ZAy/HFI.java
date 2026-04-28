package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    public static String ZAy(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 10);
    }

    public static String ed(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 10));
    }
}
