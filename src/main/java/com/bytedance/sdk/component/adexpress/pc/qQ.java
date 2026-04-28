package com.bytedance.sdk.component.adexpress.pc;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.hjQ;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    public static float JXf(Context context, float f5) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed();
        }
        return f5 * pc(context);
    }

    public static int ZAy(float f5, float f10, float f11, float f12) {
        return (((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f10 * 255.0f) + 0.5f)) << 16) | (((int) ((f11 * 255.0f) + 0.5f)) << 8) | ((int) ((f12 * 255.0f) + 0.5f));
    }

    public static int ed(Context context, float f5) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed();
        }
        float fPc = pc(context);
        if (fPc <= 0.0f) {
            fPc = 1.0f;
        }
        return (int) ((f5 / fPc) + 0.5f);
    }

    private static float pc(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static float ZAy(Context context, float f5) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed();
        }
        return (f5 * pc(context)) + 0.5f;
    }

    public static String JXf(Context context) {
        String language;
        try {
            Locale locale = hjQ.ed(context).getConfiguration().getLocales().get(0);
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return ZAy(language);
    }

    public static int ed(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int ZAy(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().ed();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String ZAy(String str) {
        str.getClass();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }
}
