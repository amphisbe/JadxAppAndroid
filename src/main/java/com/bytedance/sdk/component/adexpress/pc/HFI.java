package com.bytedance.sdk.component.adexpress.pc;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    public static boolean ZAy(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean ed(String str) {
        return com.bytedance.sdk.component.adexpress.pc.ed() && ZAy(str);
    }
}
