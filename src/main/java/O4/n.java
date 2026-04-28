package O4;

import C1.x;
import D2.y;
import a5.AbstractC0702b;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.H;
import com.facebook.L;
import com.facebook.appevents.o;
import com.facebook.internal.E;
import com.facebook.v;
import com.kuaishou.weapon.p0.bg;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f6153a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f6154b = {300000, 900000, 1800000, bg.f21111s, 21600000, 43200000, SignalManager.TWENTY_FOUR_HOURS_MILLIS, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final void b(Context context, String activityName, String str) {
        if (Y4.a.b(n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            bundle.putString("fb_mobile_pckg_fp", f6153a.a(context));
            bundle.putString("fb_mobile_app_cert_hash", AbstractC0702b.q(context));
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            com.facebook.appevents.k loggerImpl = new com.facebook.appevents.k(activityName, str);
            Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
            v vVar = v.f19952a;
            if (L.c()) {
                loggerImpl.d(bundle, "fb_mobile_activate_app");
            }
            if (Rb.c.D() == com.facebook.appevents.j.f19520b || Y4.a.b(loggerImpl)) {
                return;
            }
            try {
                y yVar = com.facebook.appevents.h.f19512a;
                com.facebook.appevents.h.c(o.f19534a);
            } catch (Throwable th) {
                Y4.a.a(loggerImpl, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(n.class, th2);
        }
    }

    public static final void d(String activityName, m mVar, String str) {
        String string;
        Long l9;
        if (Y4.a.b(n.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            if (mVar == null) {
                return;
            }
            Long l10 = mVar.f6151e;
            if (l10 == null) {
                l10 = 0L;
            }
            long jLongValue = l10.longValue();
            n nVar = f6153a;
            if (jLongValue < 0) {
                nVar.c();
                jLongValue = 0;
            }
            Long l11 = mVar.f6147a;
            long jLongValue2 = (l11 == null || (l9 = mVar.f6148b) == null) ? 0L : l9.longValue() - l11.longValue();
            if (jLongValue2 < 0) {
                nVar.c();
                jLongValue2 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", mVar.f6150d);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.ROOT;
            int i7 = 0;
            if (!Y4.a.b(n.class)) {
                int i9 = 0;
                while (true) {
                    try {
                        long[] jArr = f6154b;
                        if (i9 >= 19 || jArr[i9] >= jLongValue) {
                            break;
                        } else {
                            i9++;
                        }
                    } catch (Throwable th) {
                        Y4.a.a(n.class, th);
                    }
                }
                i7 = i9;
            }
            String str2 = String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i7)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            x xVar = mVar.f6152f;
            String str3 = "Unclassified";
            if (xVar != null && (string = xVar.toString()) != null) {
                str3 = string;
            }
            bundle.putString("fb_mobile_launch_source", str3);
            Long l12 = mVar.f6148b;
            bundle.putLong("_logTime", (l12 == null ? 0L : l12.longValue()) / ((long) 1000));
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            com.facebook.appevents.k loggerImpl = new com.facebook.appevents.k(activityName, str);
            Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
            double d9 = jLongValue2 / 1000;
            v vVar = v.f19952a;
            if (!L.c() || Y4.a.b(loggerImpl)) {
                return;
            }
            try {
                loggerImpl.e("fb_mobile_deactivate_app", Double.valueOf(d9), bundle, false, d.b());
            } catch (Throwable th2) {
                Y4.a.a(loggerImpl, th2);
            }
        } catch (Throwable th3) {
            Y4.a.a(n.class, th3);
        }
    }

    public final String a(Context context) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String strStringPlus = Intrinsics.stringPlus("PCKGCHKSUM;", packageManager.getPackageInfo(context.getPackageName(), 0).versionName);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(strStringPlus, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String strB = l.b(context);
            if (strB == null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "pm.getApplicationInfo(context.packageName, 0)");
                strB = l.a(applicationInfo.sourceDir);
            }
            sharedPreferences.edit().putString(strStringPlus, strB).apply();
            return strB;
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void c() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            B8.c cVar = E.f19623c;
            H h9 = H.f19426d;
            Intrinsics.checkNotNull("O4.n");
            B8.c.o(h9, "O4.n", "Clock skew detected");
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
