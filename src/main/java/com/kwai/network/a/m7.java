package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.kuaishou.security.kste.logic.util.RomUtils;

/* JADX INFO: loaded from: classes3.dex */
public class m7 {
    @SuppressLint({"MissingPermission"})
    public static int a(Context context, int i7) {
        ServiceState serviceState;
        int i9 = Build.VERSION.SDK_INT;
        if (!r7.a(context, com.kuaishou.weapon.p0.g.f21391b)) {
            return i7;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return i7;
            }
            int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
            if (defaultDataSubscriptionId != -1 && (context.getApplicationInfo().targetSdkVersion < 29 || i9 < 29)) {
                try {
                    serviceState = (ServiceState) j7.a(telephonyManager, "getServiceStateForSubscriber", Integer.valueOf(defaultDataSubscriptionId));
                } catch (Throwable unused) {
                    serviceState = telephonyManager.getServiceState();
                }
            } else {
                serviceState = telephonyManager.getServiceState();
            }
            if (serviceState == null) {
                return i7;
            }
            if (C3139f.b(RomUtils.ROM_EMUI)) {
                Integer num = (Integer) j7.a("com.huawei.android.telephony.ServiceStateEx", "getConfigRadioTechnology", serviceState);
                return num != null ? num.intValue() : i7;
            }
            String string = serviceState.toString();
            if (string.contains("nrState=NOT_RESTRICTED") || string.contains("nrState=CONNECTED")) {
                return 20;
            }
            return i7;
        } catch (Exception unused2) {
            return i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[ADDED_TO_REGION, REMOVE, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e A[Catch: Exception -> 0x0074, TryCatch #1 {Exception -> 0x0074, blocks: (B:9:0x001c, B:21:0x003e, B:23:0x0044, B:27:0x004e, B:29:0x005c, B:12:0x0027, B:18:0x0038, B:15:0x0032), top: B:46:0x001c, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.content.Context r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L74
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            boolean r2 = com.kwai.network.a.r7.a(r3, r2)
            if (r2 == 0) goto L74
            java.lang.String r2 = "android.permission.READ_PHONE_STATE"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            boolean r2 = com.kwai.network.a.r7.a(r3, r2)
            if (r2 != 0) goto L1c
            goto L74
        L1c:
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Exception -> L74
            boolean r1 = com.kwai.network.a.r7.a(r3, r1)     // Catch: java.lang.Exception -> L74
            if (r1 != 0) goto L27
            goto L3b
        L27:
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r3.getSystemService(r1)     // Catch: java.lang.Exception -> L74
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Exception -> L74
            if (r1 != 0) goto L32
            goto L3b
        L32:
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L37
            goto L3c
        L37:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Exception -> L74
        L3b:
            r1 = 0
        L3c:
            if (r1 == 0) goto L74
            boolean r2 = r1.isConnected()     // Catch: java.lang.Exception -> L74
            if (r2 == 0) goto L74
            int r1 = r1.getType()     // Catch: java.lang.Exception -> L74
            r2 = 1
            if (r2 != r1) goto L4e
            r3 = 100
            return r3
        L4e:
            android.content.Context r1 = r3.getApplicationContext()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L74
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L74
            int r1 = r1.getNetworkType()     // Catch: java.lang.Exception -> L74
            int r3 = a(r3, r1)     // Catch: java.lang.Exception -> L74
            r1 = 20
            if (r3 == r1) goto L72
            switch(r3) {
                case 1: goto L70;
                case 2: goto L70;
                case 3: goto L6e;
                case 4: goto L70;
                case 5: goto L6e;
                case 6: goto L6e;
                case 7: goto L70;
                case 8: goto L6e;
                case 9: goto L6e;
                case 10: goto L6e;
                case 11: goto L70;
                case 12: goto L6e;
                case 13: goto L6c;
                case 14: goto L6e;
                case 15: goto L6e;
                case 16: goto L70;
                default: goto L6b;
            }
        L6b:
            return r0
        L6c:
            r3 = 4
            return r3
        L6e:
            r3 = 3
            return r3
        L70:
            r3 = 2
            return r3
        L72:
            r3 = 5
            return r3
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.m7.a(android.content.Context):int");
    }
}
