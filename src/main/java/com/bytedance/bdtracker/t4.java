package com.bytedance.bdtracker;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, Boolean> f17976a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, PackageInfo> f17977b = new ConcurrentHashMap();

    public static PackageInfo a(Context context, String str, int i7) {
        PackageInfo packageInfo;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String str2 = i7 + ":" + context.hashCode() + "@" + str;
        Map<String, PackageInfo> map = f17977b;
        synchronized (map) {
            if (!map.containsKey(str2)) {
                try {
                    map.put(str2, context.getPackageManager().getPackageInfo(str, i7));
                } catch (Throwable unused) {
                }
            }
            packageInfo = f17977b.get(str2);
        }
        return packageInfo;
    }

    public static String b(Context context) {
        PackageInfo packageInfoA = a(context, context.getPackageName(), 0);
        return packageInfoA != null ? packageInfoA.versionName : "";
    }

    public static boolean a(Context context, String str) {
        boolean zEquals;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String str2 = context.hashCode() + "@" + str;
        Map<String, Boolean> map = f17976a;
        synchronized (map) {
            try {
                if (!map.containsKey(str2)) {
                    try {
                        map.put(str2, Boolean.valueOf(context.getPackageManager().getPackageInfo(str, 16384) != null));
                    } catch (Throwable unused) {
                        f17976a.put(str2, Boolean.FALSE);
                    }
                }
                zEquals = Boolean.TRUE.equals(f17976a.get(str2));
            } catch (Throwable th) {
                throw th;
            }
        }
        return zEquals;
    }

    public static int a(Context context) {
        PackageInfo packageInfoA = a(context, context.getPackageName(), 0);
        if (packageInfoA != null) {
            return packageInfoA.versionCode;
        }
        return 0;
    }
}
