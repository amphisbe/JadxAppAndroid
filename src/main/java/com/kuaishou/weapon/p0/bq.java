package com.kuaishou.weapon.p0;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21140a = "weapon.set";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f21144e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f21141b = c.b("Y29tLmt3YWkud2VhcG9u", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f21142c = c.b(f21142c, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f21142c = c.b(f21142c, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f21143d = c.b(f21143d, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f21143d = c.b(f21143d, 2);

    public static synchronized String a(Context context) {
        if (!TextUtils.isEmpty(f21144e)) {
            return f21144e;
        }
        String strC = c(context);
        f21144e = strC;
        return strC;
    }

    public static void b(Context context, String str) {
        c(context, str);
        d(context, str);
    }

    public static String c(Context context) {
        String strE = e(context);
        if (!TextUtils.isEmpty(strE)) {
            return strE;
        }
        String strD = d(context);
        if (!TextUtils.isEmpty(strD)) {
            b(context, strD);
        }
        return strD;
    }

    public static String d(Context context) {
        try {
            h hVarA = h.a(context, "re_po_rt");
            boolean zE = hVarA.e("a1_p_s_p_s");
            boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            String strF = (zE || zE2) ? bf.f(context) : "";
            if (TextUtils.isEmpty(strF)) {
                strF = UUID.randomUUID().toString();
            }
            String str = strF + f21141b;
            String strC = (zE || zE2) ? bf.c(context) : "";
            if (TextUtils.isEmpty(strC) || strC.startsWith("RISK")) {
                strC = "0";
            }
            String string = new StringBuffer(strC).reverse().toString();
            return new bl(context).a(f.a(str).toUpperCase() + "|" + string.toUpperCase(), bg.f21113u);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String e(Context context) {
        String strA = a(context, f21142c);
        String strF = f(context);
        if (!TextUtils.isEmpty(strA) && TextUtils.equals(strA, strF)) {
            return strA;
        }
        if (!TextUtils.isEmpty(strA)) {
            d(context, strA);
            return strA;
        }
        if (TextUtils.isEmpty(strF)) {
            return "";
        }
        c(context, strF);
        return strF;
    }

    public static String f(Context context) {
        try {
            return dd.a(context).d();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        return Settings.System.canWrite(context.getApplicationContext());
    }

    public static void c(Context context, String str) {
        try {
            if (b(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Settings.System.putString(contentResolver, f21142c, str);
                Settings.System.putString(contentResolver, f21140a, "" + System.currentTimeMillis());
            }
        } catch (Exception unused) {
        }
    }

    public static void d(Context context, String str) {
        dd.a(context).c(str);
    }
}
