package com.bykv.vk.openvk.ZAy.ZAy.ZAy;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.par;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static int HFI = 1;
    private static String JXf = null;
    public static boolean ZAy = false;
    private static Context ed = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static boolean f16638pc = false;
    private static par ys;

    public static int HFI() {
        return HFI;
    }

    public static boolean JXf() {
        return f16638pc;
    }

    public static Context ZAy() {
        return ed;
    }

    public static String ed() {
        if (TextUtils.isEmpty(JXf)) {
            try {
                File file = new File(ZAy().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                JXf = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return JXf;
    }

    public static par pc() {
        if (ys == null) {
            par.ZAy zAy = new par.ZAy("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ys = zAy.ZAy(10000L, timeUnit).ed(10000L, timeUnit).JXf(10000L, timeUnit).ZAy();
        }
        return ys;
    }

    public static boolean ys() {
        return ZAy;
    }

    public static void ZAy(Context context, String str) {
        ed = context;
        JXf = str;
    }

    public static void ZAy(boolean z3) {
        f16638pc = z3;
    }

    public static void ZAy(par parVar) {
        ys = parVar;
    }

    public static void ZAy(int i7) {
        HFI = i7;
    }
}
