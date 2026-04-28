package com.bytedance.bdtracker;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f17940a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f17941b = a.UNKNOWN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f17942c = false;

    public enum a {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17954a;

        a(int i7) {
            this.f17954a = i7;
        }

        public boolean a() {
            return (this == UNKNOWN || this == NONE) ? false : true;
        }
    }

    public static a a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return a.WIFI;
                }
                if (type != 0) {
                    return a.MOBILE;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return a.NONE;
                }
                int networkType = telephonyManager.getNetworkType();
                if (networkType != 3) {
                    if (networkType == 20) {
                        return a.MOBILE_5G;
                    }
                    if (networkType != 5 && networkType != 6) {
                        switch (networkType) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                switch (networkType) {
                                    case 12:
                                    case 14:
                                    case 15:
                                        break;
                                    case 13:
                                        return a.MOBILE_4G;
                                    default:
                                        return a.MOBILE;
                                }
                                break;
                        }
                    }
                }
                return a.MOBILE_3G;
            }
            return a.NONE;
        } catch (Throwable unused) {
            return a.MOBILE;
        }
    }

    public static boolean b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(Context context, boolean z3) {
        a aVarB = b(context, z3);
        return aVarB == a.WIFI ? "wifi" : aVarB == a.WIFI_24GHZ ? "wifi24ghz" : aVarB == a.WIFI_5GHZ ? "wifi5ghz" : aVarB == a.MOBILE_2G ? "2g" : aVarB == a.MOBILE_3G ? "3g" : aVarB == a.MOBILE_3G_H ? "3gh" : aVarB == a.MOBILE_3G_HP ? "3ghp" : aVarB == a.MOBILE_4G ? "4g" : aVarB == a.MOBILE_5G ? "5g" : aVarB == a.MOBILE ? "mobile" : "";
    }

    public static a b(Context context, boolean z3) {
        if (!f17942c && context != null) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                intentFilter.addAction("android.net.wifi.STATE_CHANGE");
                context.getApplicationContext().registerReceiver(new e3(), intentFilter);
            } finally {
                try {
                } finally {
                }
            }
        }
        if (f17941b == a.UNKNOWN) {
            f17941b = a(context);
        }
        if (z3 && System.currentTimeMillis() - f17940a > 2000) {
            f17941b = a(context);
            f17940a = System.currentTimeMillis();
        }
        return f17941b;
    }
}
