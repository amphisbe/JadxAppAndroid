package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f30690a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f30691b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f30692c = "api16-access-ttp.tiktokpangle.us";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f30693d = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f30694e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f30695f = "";

    public static String a() {
        return f30690a == 1 ? "VA" : "SG";
    }

    public static String b() {
        return f30695f;
    }

    public static void a(int i7) {
        f30690a = i7;
    }

    public static void b(String str) {
        f30695f = str;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f30691b = str;
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(f30691b)) {
            u0.a("updateIndex");
            int i7 = f30694e;
            if (i7 < Integer.MAX_VALUE) {
                int i9 = i7 + 1;
                f30694e = i9;
                x0.b(context, "domain_index", i9);
                return;
            }
            f30694e = 0;
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f30691b)) {
            return f30691b;
        }
        try {
            if (f30694e == Integer.MIN_VALUE) {
                f30694e = x0.a(context, "domain_index", 0);
            }
            String[] strArr = f30693d;
            return strArr[f30694e % strArr.length];
        } catch (Throwable unused) {
            return f30692c;
        }
    }
}
