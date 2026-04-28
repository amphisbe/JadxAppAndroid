package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Vgq {
    private static final Object ZAy = new Object();
    private static final Map<ZAy, Object> ed = new ConcurrentHashMap();
    private static AtomicBoolean JXf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile int f18255pc = -1;
    private static volatile long ys = 0;
    private static volatile int HFI = 60000;
    private static blP qQ = null;
    private static final AtomicBoolean CjQ = new AtomicBoolean(false);

    public interface ZAy {
        void ZAy(Context context, Intent intent, boolean z3, int i7);
    }

    public static class ed extends BroadcastReceiver {
        private ed() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                boolean z3 = false;
                boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
                if (Vgq.ed != null && Vgq.ed.size() > 0) {
                    z3 = true;
                }
                Vgq.ed(context, intent, z3, booleanExtra);
            } catch (Throwable unused) {
            }
        }
    }

    private static int JXf(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        blP blp = qQ;
                        return (blp == null || !blp.ZAy(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(final Context context, final Intent intent, final boolean z3, final boolean z7) {
        if (!z3 && z7) {
            f18255pc = 0;
        } else if (CjQ.compareAndSet(false, true)) {
            com.bytedance.sdk.component.CjQ.HFI.ed(new com.bytedance.sdk.component.CjQ.CjQ("getNetworkType") { // from class: com.bytedance.sdk.component.utils.Vgq.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = Vgq.f18255pc = z7 ? 0 : Vgq.ed(context);
                    Vgq.CjQ.set(false);
                    if (z3) {
                        Vgq.ed(context, intent, Vgq.f18255pc, z7);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(Context context, Intent intent, int i7, boolean z3) {
        Map<ZAy, Object> map = ed;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (ZAy zAy : map.keySet()) {
            if (zAy != null) {
                try {
                    zAy.ZAy(context, intent, !z3, i7);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static int ZAy(Context context, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ys + j <= jElapsedRealtime) {
            return ed(context);
        }
        if (f18255pc == -1) {
            return ed(context);
        }
        if (jElapsedRealtime - ys >= HFI) {
            ed(context, (Intent) null, false, false);
        }
        return f18255pc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ed(Context context) {
        f18255pc = JXf(context);
        ys = SystemClock.elapsedRealtime();
        return f18255pc;
    }

    public static void ZAy(ZAy zAy, Context context) {
        if (zAy == null) {
            return;
        }
        if (!JXf.get()) {
            try {
                context.registerReceiver(new ed(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                JXf.set(true);
            } catch (Throwable unused) {
            }
        }
        ed.put(zAy, ZAy);
    }

    public static void ZAy(ZAy zAy) {
        if (zAy == null) {
            return;
        }
        ed.remove(zAy);
    }
}
