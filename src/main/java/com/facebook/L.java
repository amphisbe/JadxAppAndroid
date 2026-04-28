package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f19444a = new L();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f19445b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f19446c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f19447d = new K(true, "com.facebook.sdk.AutoInitEnabled");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final K f19448e = new K(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final K f19449f = new K(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K f19450g = new K(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K f19451h = new K(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static SharedPreferences f19452i;

    public static final boolean b() {
        if (Y4.a.b(L.class)) {
            return false;
        }
        try {
            f19444a.e();
            return f19449f.a();
        } catch (Throwable th) {
            Y4.a.a(L.class, th);
            return false;
        }
    }

    public static final boolean c() {
        if (Y4.a.b(L.class)) {
            return false;
        }
        try {
            L l9 = f19444a;
            l9.e();
            return l9.a();
        } catch (Throwable th) {
            Y4.a.a(L.class, th);
            return false;
        }
    }

    public static final Boolean j() {
        SharedPreferences sharedPreferences;
        String str = "";
        if (Y4.a.b(L.class)) {
            return null;
        }
        try {
            f19444a.l();
            try {
                sharedPreferences = f19452i;
            } catch (JSONException unused) {
                v vVar = v.f19952a;
            }
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                throw null;
            }
            String string = sharedPreferences.getString(f19448e.f19441b, "");
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                return Boolean.valueOf(new JSONObject(str).getBoolean(AppMeasurementSdk.ConditionalUserProperty.VALUE));
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(L.class, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c A[PHI: r2
  0x003c: PHI (r2v7 java.lang.Boolean) = (r2v6 java.lang.Boolean), (r2v8 java.lang.Boolean) binds: [B:17:0x0033, B:19:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r4 = this;
            boolean r0 = Y4.a.b(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.HashMap r0 = com.facebook.internal.A.c()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L59
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L15
            goto L59
        L15:
            java.lang.String r2 = "auto_log_app_events_enabled"
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L4d
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = "auto_log_app_events_default"
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L54
            boolean r2 = Y4.a.b(r4)     // Catch: java.lang.Throwable -> L4d
            r3 = 0
            if (r2 == 0) goto L2f
            goto L42
        L2f:
            java.lang.Boolean r2 = j()     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto L3c
            java.lang.Boolean r2 = r4.f()     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto L3c
            goto L42
        L3c:
            r3 = r2
            goto L42
        L3e:
            r2 = move-exception
            Y4.a.a(r4, r2)     // Catch: java.lang.Throwable -> L4d
        L42:
            if (r3 != 0) goto L4f
            if (r0 != 0) goto L48
            r0 = 1
            return r0
        L48:
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r0 = move-exception
            goto L60
        L4f:
            boolean r0 = r3.booleanValue()     // Catch: java.lang.Throwable -> L4d
            return r0
        L54:
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Throwable -> L4d
            return r0
        L59:
            com.facebook.K r0 = com.facebook.L.f19448e     // Catch: java.lang.Throwable -> L4d
            boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L4d
            return r0
        L60:
            Y4.a.a(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.L.a():boolean");
    }

    public final void d() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            K k = f19450g;
            k(k);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (k.f19442c == null || jCurrentTimeMillis - k.f19443d >= 604800000) {
                k.f19442c = null;
                k.f19443d = 0L;
                if (f19446c.compareAndSet(false, true)) {
                    v.c().execute(new J(jCurrentTimeMillis, 0));
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void e() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (v.f19964o.get()) {
                int i7 = 0;
                if (f19445b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = v.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
                    f19452i = sharedPreferences;
                    K[] kArr = {f19448e, f19449f, f19447d};
                    if (!Y4.a.b(this)) {
                        while (i7 < 3) {
                            try {
                                K k = kArr[i7];
                                i7++;
                                if (k == f19450g) {
                                    d();
                                } else if (k.f19442c == null) {
                                    k(k);
                                    if (k.f19442c == null) {
                                        g(k);
                                    }
                                } else {
                                    m(k);
                                }
                            } catch (Throwable th) {
                                Y4.a.a(this, th);
                                d();
                                i();
                                h();
                            }
                        }
                    }
                    d();
                    i();
                    h();
                }
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final Boolean f() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            l();
            try {
                Context contextA = v.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    K k = f19448e;
                    if (bundle.containsKey(k.f19441b)) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(k.f19441b));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                v vVar = v.f19952a;
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final void g(K k) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                Context contextA = v.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(k.f19441b)) {
                    return;
                }
                k.f19442c = Boolean.valueOf(applicationInfo.metaData.getBoolean(k.f19441b, k.f19440a));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                v vVar = v.f19952a;
                return;
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        Y4.a.a(this, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:5:0x000b, B:8:0x0014, B:11:0x001d, B:15:0x004a, B:17:0x0050, B:19:0x0054, B:20:0x005f, B:22:0x0076, B:25:0x008c, B:36:0x00b5, B:41:0x00ec, B:39:0x00e4, B:42:0x00f2, B:43:0x00f5, B:45:0x00f7, B:46:0x00fa), top: B:49:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.L.h():void");
    }

    public final void i() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Context contextA = v.a();
            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w("com.facebook.L", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (b()) {
                    return;
                }
                Log.w("com.facebook.L", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void k(K k) {
        String str = "";
        if (Y4.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                SharedPreferences sharedPreferences = f19452i;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(k.f19441b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    k.f19442c = Boolean.valueOf(jSONObject.getBoolean(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                    k.f19443d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                v vVar = v.f19952a;
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void l() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            if (f19445b.get()) {
            } else {
                throw new w("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void m(K k) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, k.f19442c);
                jSONObject.put("last_timestamp", k.f19443d);
                SharedPreferences sharedPreferences = f19452i;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(k.f19441b, jSONObject.toString()).apply();
                h();
            } catch (Exception unused) {
                v vVar = v.f19952a;
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
