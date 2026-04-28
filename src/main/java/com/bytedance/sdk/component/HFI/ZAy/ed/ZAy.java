package com.bytedance.sdk.component.HFI.ZAy.ed;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ys;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static boolean HFI() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.HFI())) ? false : true;
    }

    public static boolean JXf() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.pc())) ? false : true;
    }

    public static long ZAy(int i7, Context context) {
        return ed(i7, context);
    }

    private static long ed(int i7, Context context) {
        if (context == null) {
            return i7;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i7, 10) : Math.min((jFreeMemory / 2) * 10, i7);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i7, 10) : Math.min(j * 10, i7);
    }

    public static boolean pc() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.ys())) ? false : true;
    }

    public static boolean ys() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.JXf())) ? false : true;
    }

    public static boolean ZAy() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.ZAy())) ? false : true;
    }

    public static boolean ed() {
        ys ysVarPc = CjQ.qQ().pc();
        return (ysVarPc == null || TextUtils.isEmpty(ysVarPc.ed())) ? false : true;
    }
}
