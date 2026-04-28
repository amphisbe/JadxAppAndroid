package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.applovin.impl.N;

/* JADX INFO: loaded from: classes3.dex */
public class h0 {
    public static boolean a(int i7) {
        return (i7 == -1 || ((-16777216) & i7) == 0 || (i7 & 16711680) == 0) ? false : true;
    }

    public static int a(Context context, String str, String str2) {
        String packageName = "";
        try {
            try {
                packageName = com.mbridge.msdk.foundation.controller.c.m().h();
            } catch (Exception unused) {
                p0.b("ResourceUtil", "MBSDKContext.getInstance() is null resName:" + str);
            }
            if (z0.a(packageName) && context != null) {
                packageName = context.getPackageName();
            }
            if (z0.a(packageName) || context == null) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, packageName);
        } catch (Exception unused2) {
            N.B("Resource not found resName:", str, "ResourceUtil");
            return -1;
        }
    }

    public static Resources a(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e2) {
                p0.b("ResourceUtil", "Resource error:" + e2.getMessage());
            }
        }
        return null;
    }
}
