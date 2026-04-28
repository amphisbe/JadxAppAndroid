package com.bytedance.sdk.shortplay.a.e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.shortplay.a.e;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f18806a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f18807b = -1;

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.e.a$a, reason: collision with other inner class name */
    public static class C0157a extends BroadcastReceiver {
        private C0157a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            NetworkInfo networkInfo;
            int i7;
            if (intent == null || (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) == null || networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                return;
            }
            int unused = a.f18806a = networkInfo.getType();
            if (a.f18806a == 0) {
                int unused2 = a.f18807b = -1;
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        i7 = 2;
                        break;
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
                        int unused3 = a.f18807b = 3;
                        return;
                    case 13:
                    case 18:
                        i7 = 4;
                        break;
                    case 19:
                    default:
                        String subtypeName = networkInfo.getSubtypeName();
                        if (TextUtils.isEmpty(subtypeName)) {
                            return;
                        }
                        if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                            int unused4 = a.f18807b = 3;
                            return;
                        }
                        return;
                    case 20:
                        i7 = 5;
                        break;
                }
                int unused5 = a.f18807b = i7;
            }
        }

        public /* synthetic */ C0157a(byte b8) {
            this();
        }
    }

    public static int a() {
        return f18807b;
    }

    public static int b() {
        return f18806a;
    }

    public static void a(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            C0157a c0157a = new C0157a((byte) 0);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(c0157a, intentFilter, 4);
            } else {
                context.registerReceiver(c0157a, intentFilter);
            }
        } catch (Exception e2) {
            e.a("", e2);
        }
    }
}
