package com.bytedance.sdk.openadsdk.ycf.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.uBq;

/* JADX INFO: loaded from: classes2.dex */
public class HFI {
    public static boolean ZAy(View view, int i7) {
        return ZAy(view, false, i7);
    }

    public static boolean ZAy(View view, boolean z3, int i7) {
        if (view == null) {
            return false;
        }
        return uBq.ZAy(view, z3 ? 30 : 50, i7, false);
    }
}
