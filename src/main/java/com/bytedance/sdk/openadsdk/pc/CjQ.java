package com.bytedance.sdk.openadsdk.pc;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.sdk.component.utils.VN;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CjQ {
    private static Method JXf = null;
    private static Method ZAy = null;
    private static Class<?> ed = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static Method f18624pc = null;
    private static boolean ys = false;

    static {
        ed();
    }

    private static boolean JXf() {
        return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("s_i_e", 0) == 1;
    }

    public static JSONObject ZAy() {
        Method method;
        List list;
        Method method2;
        Method method3;
        int i7 = Build.VERSION.SDK_INT;
        JSONObject jSONObject = null;
        if (i7 < 35 || !JXf()) {
            return null;
        }
        ed();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService(ActivityManager.class);
                if (activityManager != null && (method = ZAy) != null && (list = (List) method.invoke(activityManager, 1)) != null && !list.isEmpty()) {
                    Object obj = list.get(0);
                    if (i7 >= 36 && obj != null && (method3 = JXf) != null) {
                        jSONObject2.put("start_component", ((Integer) method3.invoke(obj, null)).intValue());
                    }
                    if (obj != null && (method2 = f18624pc) != null) {
                        jSONObject2.put("start_reason", ((Integer) method2.invoke(obj, null)).intValue());
                    }
                }
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                VN.JXf(th.getMessage(), new Object[0]);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void ed() {
        int i7;
        if (ys || (i7 = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            if (JXf()) {
                ZAy = ActivityManager.class.getMethod("getHistoricalProcessStartReasons", Integer.TYPE);
                Class<?> cls = Class.forName("android.app.ApplicationStartInfo");
                ed = cls;
                f18624pc = cls.getMethod("getReason", null);
                if (i7 >= 36) {
                    JXf = ed.getMethod("getStartComponent", null);
                }
                ys = true;
            }
        } catch (Throwable th) {
            VN.JXf(th.getMessage(), new Object[0]);
        }
    }
}
