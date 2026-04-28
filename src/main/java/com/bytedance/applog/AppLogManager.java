package com.bytedance.applog;

import com.bytedance.bdtracker.b;
import com.bytedance.bdtracker.l0;

/* JADX INFO: loaded from: classes.dex */
public final class AppLogManager {
    public static IAppLogInstance getInstance(String str) {
        if (l0.b.c(str)) {
            return null;
        }
        return b.a(str);
    }
}
