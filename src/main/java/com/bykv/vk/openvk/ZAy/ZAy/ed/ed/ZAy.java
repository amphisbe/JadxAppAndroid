package com.bykv.vk.openvk.ZAy.ZAy.ed.ed;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class ZAy {
    public static boolean ZAy() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
