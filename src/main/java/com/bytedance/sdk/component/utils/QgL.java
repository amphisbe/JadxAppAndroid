package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    private static Context ZAy;

    public static void ZAy(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            ZAy = context.createConfigurationContext(ed(context, str, str2));
        } catch (Throwable th) {
            th.getMessage();
        }
        hjQ.ZAy(ZAy);
    }

    private static Configuration ed(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}
