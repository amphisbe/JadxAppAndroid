package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.HFI;

/* JADX INFO: loaded from: classes.dex */
public class ys extends HFI {
    private static volatile ys ZAy;

    private ys(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.HFI
    public /* bridge */ /* synthetic */ HFI.JXf ZAy() {
        return super.ZAy();
    }

    public static ys ZAy(Context context) {
        if (ZAy == null) {
            synchronized (ys.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ys(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }
}
