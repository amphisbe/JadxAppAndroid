package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f25904a;

    public static synchronized ConnectivityManager a() {
        try {
        } catch (Exception e2) {
            p0.b("NetManager", e2.getMessage());
        }
        if (f25904a != null || com.mbridge.msdk.foundation.controller.c.m().d() == null) {
        } else {
            f25904a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.c.m().d().getSystemService("connectivity");
        }
        return f25904a;
    }
}
