package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class uLe {
    private static int JXf = -1;
    private static volatile Context ZAy;
    private static volatile lw<com.bytedance.sdk.openadsdk.pc.ZAy> ed;

    public static class ZAy {
        private static volatile Application ZAy;

        static {
            try {
                Object objEd = ed();
                ZAy = (Application) objEd.getClass().getMethod("getApplication", null).invoke(objEd, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.ZAy("MyApplication", "application get failed", th);
            }
        }

        public static Application ZAy() {
            return ZAy;
        }

        private static Object ed() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.ZAy("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static lw<com.bytedance.sdk.openadsdk.pc.ZAy> JXf() {
        if (ed == null) {
            synchronized (uLe.class) {
                try {
                    if (ed == null) {
                        ed = new hjQ(ZAy);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public static Context ZAy() {
        if (ZAy == null) {
            ed(null);
        }
        return ZAy;
    }

    public static void ed(Context context) {
        if (ZAy == null) {
            synchronized (uLe.class) {
                try {
                    if (ZAy == null) {
                        if (context != null) {
                            ZAy = context;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                ZAy = applicationContext;
                            }
                            return;
                        }
                        try {
                            Application applicationZAy = ZAy.ZAy();
                            if (applicationZAy != null) {
                                ZAy = applicationZAy;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static com.bytedance.sdk.openadsdk.core.settings.HFI pc() {
        return com.bytedance.sdk.openadsdk.core.settings.TH.JA();
    }

    public static com.bytedance.sdk.openadsdk.GEA.JXf.ed ys() {
        return !com.bytedance.sdk.openadsdk.core.settings.JEb.ZAy() ? com.bytedance.sdk.openadsdk.GEA.JXf.JXf.ZAy() : com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy();
    }

    public static Context ZAy(Context context) {
        if (context == null) {
            context = ZAy();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int ed() {
        Context contextZAy;
        if (JXf < 0 && (contextZAy = ZAy()) != null) {
            JXf = ViewConfiguration.get(contextZAy).getScaledTouchSlop();
        }
        return JXf;
    }
}
