package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class lU {
    private static String JXf = null;
    private static String ZAy = null;
    private static String ed = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile boolean f18689pc = true;

    public static class ZAy extends com.bytedance.sdk.component.CjQ.CjQ {
        public static AtomicBoolean ZAy = new AtomicBoolean(false);
        private static final AtomicLong ed = new AtomicLong(0);

        public ZAy(String str, int i7) {
            super(str, i7);
        }

        public static void ZAy() {
            if (ZAy.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = ed;
            if (jCurrentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            atomicLong.set(jCurrentTimeMillis);
            Dvk.ed((com.bytedance.sdk.component.CjQ.CjQ) new ZAy("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            ZAy.set(true);
            lU.ys();
            ZAy.set(false);
        }
    }

    public static String JXf() {
        ZAy.ZAy();
        return JXf;
    }

    public static String ZAy() {
        ZAy.ZAy();
        return ZAy;
    }

    public static String ed() {
        try {
            ZAy.ZAy();
            if (!f18689pc) {
                StringBuilder sb2 = new StringBuilder("getMCC");
                sb2.append(f18689pc ? "Have SIM card" : "No SIM card, MCC returns null");
                com.bytedance.sdk.component.utils.VN.JXf("MCC", sb2.toString());
                return null;
            }
            Configuration configuration = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources().getConfiguration();
            int i7 = configuration.mcc;
            String strValueOf = i7 != 0 ? String.valueOf(i7) : ed;
            com.bytedance.sdk.component.utils.VN.JXf("MCC", "config=" + configuration.mcc + ",sMCC=" + ed);
            return strValueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("SimUtils", th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ys() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (com.bytedance.sdk.openadsdk.core.uLe.ZAy() == null) {
            return;
        }
        f18689pc = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.uLe.ZAy().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0 || simState == 1) {
                    f18689pc = false;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("SimUtils", th.getMessage());
            }
            String str = null;
            try {
                simOperatorName = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                simOperatorName = null;
            }
            try {
                simOperator = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                simOperator = null;
            }
            if (simOperator == null || simOperator.length() < 5) {
                try {
                    simOperator = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(simOperator) || simOperator.length() <= 4) {
                strSubstring = null;
            } else {
                String strSubstring2 = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
                str = strSubstring2;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                ZAy = simOperatorName;
            }
            if (!TextUtils.isEmpty(str)) {
                ed = str;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            JXf = strSubstring;
        } catch (Throwable unused4) {
        }
    }
}
