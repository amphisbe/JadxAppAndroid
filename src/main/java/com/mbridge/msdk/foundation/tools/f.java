package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.b;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f25886a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f25887b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f25888c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f25889d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f25890e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f25891f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f25892g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f25893h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f25894i = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25895a;

        public a(Context context) {
            this.f25895a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) && com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f25895a);
                    f.a(advertisingIdInfo.getId());
                    f.f25889d = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                    f.b(this.f25895a, advertisingIdInfo.getId(), f.f25889d);
                } catch (Exception unused) {
                    p0.d("DomainSameDiTool", "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
                    try {
                        b.C0224b c0224bA = new b().a(this.f25895a);
                        f.a(c0224bA.a());
                        f.f25889d = c0224bA.b() ? 1 : 0;
                        f.b(this.f25895a, c0224bA.a(), f.f25889d);
                    } catch (Exception unused2) {
                        p0.d("DomainSameDiTool", "GET ADID FROM GOOGLE PLAY APP ERROR");
                    }
                } catch (Throwable th) {
                    p0.b("DomainSameDiTool", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, int i7) {
        try {
            if (z0.b(str)) {
                x0.b(context, MBridgeConstans.SP_GA_ID, str);
            }
            x0.b(context, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(i7));
        } catch (Exception e2) {
            p0.b("DomainSameDiTool", e2.getMessage());
        }
    }

    public static String c() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            return TextUtils.isEmpty(f25887b) ? "" : f25887b;
        }
        if (!TextUtils.isEmpty(f25887b)) {
            return !com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? f25889d == 0 ? f25887b : "" : f25887b;
        }
        if (!f25888c) {
            a(com.mbridge.msdk.foundation.controller.c.m().d());
            f25888c = true;
        }
        return "";
    }

    public static String d() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            return TextUtils.isEmpty(f25886a) ? "" : f25886a;
        }
        if (!TextUtils.isEmpty(f25886a)) {
            return (com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() || f25889d == 0) ? f25886a : "";
        }
        l0.k();
        if (!f25888c) {
            a(com.mbridge.msdk.foundation.controller.c.m().d());
            f25888c = true;
        }
        return TextUtils.isEmpty(f25886a) ? "" : f25886a;
    }

    public static String e() {
        if (TextUtils.isEmpty(f25892g) && !f25891f) {
            b();
        }
        return f25892g;
    }

    public static int a() {
        return f25889d;
    }

    public static void a(int i7) {
        f25889d = i7;
    }

    public static void a(Context context) {
        new Thread(new a(context)).start();
    }

    public static String b() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() || !com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return "";
        }
        if (f25891f) {
            return f25890e;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.c.m().d().getContentResolver();
                int i7 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking");
                String string = Settings.Secure.getString(contentResolver, "advertising_id");
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, i7);
                jSONObject.put("amazonId", string);
                String string2 = jSONObject.toString();
                if (!TextUtils.isEmpty(string2)) {
                    f25892g = string2;
                    f25890e = j0.b(string2);
                }
            } catch (Settings.SettingNotFoundException e2) {
                p0.b("DomainSameDiTool", e2.getMessage());
            }
        } catch (Throwable th) {
            p0.b("DomainSameDiTool", th.getMessage());
        }
        f25891f = true;
        return f25890e;
    }

    public static void a(String str) {
        f25887b = j0.b(str);
        f25886a = str;
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        try {
            WebEnvCheckEntry.class.getMethod("check", Context.class).invoke(WebEnvCheckEntry.class.newInstance(), context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean b(Context context) {
        try {
        } catch (Exception unused) {
            f25893h = false;
        }
        if (f25894i) {
            return f25893h;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            f25893h = context.getPackageManager().checkPermission(j0.a("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
        } else {
            f25893h = true;
        }
        f25894i = true;
        return f25893h;
    }
}
