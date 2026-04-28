package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private static String JXf;
    private static String ZAy;
    private static String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static boolean f18490pc;

    private static void HFI(Context context) {
        if (pc(context) == null) {
            return;
        }
        String strEd = JXf.ZAy().ed("abcd", (String) null);
        if (TextUtils.isEmpty(strEd)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strEd);
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            if (iOptInt == 3) {
                String strJXf = com.bytedance.sdk.component.utils.ZAy.JXf(strOptString);
                if (TextUtils.isEmpty(strJXf)) {
                    return;
                }
                ZAy = new JSONObject(strJXf).optString("abcd");
                ZAy();
            }
        } catch (Throwable unused) {
        }
    }

    public static String ZAy(Context context) {
        if (!TextUtils.isEmpty(ZAy)) {
            return ZAy;
        }
        HFI(context);
        return ZAy;
    }

    public static String ed(Context context) {
        if (ed == null && !f18490pc) {
            synchronized (QgL.class) {
                try {
                    if (!f18490pc) {
                        ys(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    private static Context pc(Context context) {
        return context == null ? uLe.ZAy() : context;
    }

    private static void ys(Context context) {
        if (f18490pc || pc(context) == null) {
            return;
        }
        ed = String.valueOf(Build.TIME);
        JXf = JXf.ZAy().ed("uuid", (String) null);
        f18490pc = true;
    }

    public static String JXf(Context context) {
        if (TextUtils.isEmpty(JXf) && !f18490pc) {
            synchronized (QgL.class) {
                try {
                    if (!f18490pc) {
                        ys(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return JXf;
    }

    public static void ZAy(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(ZAy)) {
                ZAy = str;
            }
            ZAy();
        }
        if (TextUtils.isEmpty(ZAy)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.JEb.JXf.ed(ZAy);
        par.ZAy(ZAy);
    }

    public static String ed() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(string)) {
                return "zh";
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void ZAy() {
        if (TextUtils.isEmpty(ZAy)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("update_did") { // from class: com.bytedance.sdk.openadsdk.core.QgL.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", QgL.ZAy);
                    JXf.ZAy().ZAy("abcd", com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }
}
