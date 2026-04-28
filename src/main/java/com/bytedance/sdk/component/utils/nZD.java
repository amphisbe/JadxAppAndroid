package com.bytedance.sdk.component.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class nZD {
    private static String ZAy;

    public static boolean ZAy(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), ed(context));
    }

    public static String ed(Context context) {
        if (!TextUtils.isEmpty(ZAy)) {
            return ZAy;
        }
        String strZAy = ZAy();
        ZAy = strZAy;
        if (!TextUtils.isEmpty(strZAy)) {
            return ZAy;
        }
        String strEd = ed();
        ZAy = strEd;
        return !TextUtils.isEmpty(strEd) ? ZAy : ZAy;
    }

    private static String ZAy() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String ed() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
