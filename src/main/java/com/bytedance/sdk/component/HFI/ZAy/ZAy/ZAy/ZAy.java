package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy;

import android.content.Context;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ed;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends ed {
    private static volatile ZAy ZAy;

    private ZAy(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ed
    public /* bridge */ /* synthetic */ ed.C0074ed ZAy() {
        return super.ZAy();
    }

    public static ZAy ZAy(Context context) {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }
}
