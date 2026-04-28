package com.aliyun.common.aio_util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.aliyun.aio.keep.CalledByNative;

/* JADX INFO: loaded from: classes.dex */
class NetworkObserver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f12480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f12481b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f12482c = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final NetworkObserver f12483a = new NetworkObserver();
    }

    private static NetworkObserver a() {
        return a.f12483a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "Mobile:"
            java.lang.String r1 = "connectivity"
            java.lang.Object r5 = r5.getSystemService(r1)     // Catch: java.lang.Throwable -> L15
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5     // Catch: java.lang.Throwable -> L15
            android.net.NetworkInfo r5 = r5.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L17
            java.lang.String r5 = "NoActive"
            r4.f12481b = r5     // Catch: java.lang.Throwable -> L15
            return
        L15:
            r5 = move-exception
            goto L66
        L17:
            java.lang.String r1 = r5.getSubtypeName()     // Catch: java.lang.Throwable -> L15
            int r2 = r5.getType()     // Catch: java.lang.Throwable -> L15
            r3 = 1
            if (r2 != r3) goto L25
            java.lang.String r1 = "WIFI"
            goto L63
        L25:
            int r2 = r5.getType()     // Catch: java.lang.Throwable -> L15
            if (r2 != 0) goto L63
            int r5 = r5.getSubtype()     // Catch: java.lang.Throwable -> L15
            switch(r5) {
                case 1: goto L61;
                case 2: goto L61;
                case 3: goto L5e;
                case 4: goto L61;
                case 5: goto L5e;
                case 6: goto L5e;
                case 7: goto L61;
                case 8: goto L5e;
                case 9: goto L5e;
                case 10: goto L5e;
                case 11: goto L61;
                case 12: goto L5e;
                case 13: goto L5b;
                case 14: goto L5e;
                case 15: goto L5e;
                case 16: goto L61;
                case 17: goto L32;
                case 18: goto L32;
                case 19: goto L5b;
                case 20: goto L58;
                default: goto L32;
            }     // Catch: java.lang.Throwable -> L15
        L32:
            java.lang.String r5 = "TD-SCDMA"
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L5e
            java.lang.String r5 = "WCDMA"
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L5e
            java.lang.String r5 = "CDMA2000"
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L15
            if (r5 == 0) goto L4b
            goto L5e
        L4b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L15
            r5.append(r1)     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L15
            goto L63
        L58:
            java.lang.String r1 = "5G"
            goto L63
        L5b:
            java.lang.String r1 = "4G"
            goto L63
        L5e:
            java.lang.String r1 = "3G"
            goto L63
        L61:
            java.lang.String r1 = "2G"
        L63:
            r4.f12481b = r1     // Catch: java.lang.Throwable -> L15
            goto L69
        L66:
            r5.printStackTrace()
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.common.aio_util.NetworkObserver.b(android.content.Context):void");
    }

    @CalledByNative
    public static String getNetworkType(Context context) {
        NetworkObserver networkObserverA = a();
        if (!networkObserverA.f12482c && context != null) {
            networkObserverA.a(context);
            networkObserverA.b(context);
        }
        return networkObserverA.f12481b;
    }

    @CalledByNative
    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b(this.f12480a);
    }

    private synchronized void a(Context context) {
        if (!this.f12482c) {
            this.f12480a = context;
            try {
                context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f12482c = true;
        }
    }
}
