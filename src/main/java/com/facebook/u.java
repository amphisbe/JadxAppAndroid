package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import c0.RunnableC1022d;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19951a;

    public /* synthetic */ u(int i7) {
        this.f19951a = i7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1135a c1135aP;
        I i7;
        C1135a c1135aU;
        String string;
        switch (this.f19951a) {
            case 0:
                Context context = v.f19959h;
                if (context != null) {
                    return context.getCacheDir();
                }
                Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                throw null;
            default:
                C2990f c2990fF = C2990f.f19573f.F();
                SharedPreferences sharedPreferences = c2990fF.f19576b.f19560a;
                if (sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") && (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Date date = C1135a.f19453l;
                        c1135aP = android.support.v4.media.session.a.p(jSONObject);
                    } catch (JSONException unused) {
                        c1135aP = null;
                    }
                    break;
                } else {
                    c1135aP = null;
                }
                if (c1135aP != null) {
                    c2990fF.c(c1135aP, false);
                }
                C4350b c4350b = C3014k.f19779f;
                C3014k c3014kU = c4350b.u();
                String string2 = ((C2986b) c3014kU.f19782b).f19560a.getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string2 != null) {
                    try {
                        i7 = new I(new JSONObject(string2));
                    } catch (JSONException unused2) {
                        i7 = null;
                    }
                    break;
                } else {
                    i7 = null;
                }
                if (i7 != null) {
                    c3014kU.a(i7, false);
                }
                Date date2 = C1135a.f19453l;
                if (android.support.v4.media.session.a.D() && ((I) c4350b.u().f19783c) == null && (c1135aU = android.support.v4.media.session.a.u()) != null) {
                    if (android.support.v4.media.session.a.D()) {
                        com.facebook.internal.L.r(new Z5.e(21), c1135aU.f19460e);
                    } else {
                        c4350b.u().a(null, true);
                    }
                }
                Context context2 = v.a();
                String str = v.f19955d;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(context2, "context");
                if (L.c()) {
                    com.facebook.appevents.k kVar = new com.facebook.appevents.k(context2, str);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
                    if (scheduledThreadPoolExecutorB == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    scheduledThreadPoolExecutorB.execute(new RunnableC1022d(14, context2, kVar));
                }
                if (!Y4.a.b(L.class)) {
                    try {
                        Context contextA = v.a();
                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                        Bundle bundle = applicationInfo.metaData;
                        if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                            com.facebook.appevents.k loggerImpl = new com.facebook.appevents.k(contextA, (String) null);
                            Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
                            Bundle bundle2 = new Bundle();
                            if (!com.facebook.internal.L.z()) {
                                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                Log.w("com.facebook.L", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                            }
                            if (L.c()) {
                                loggerImpl.d(bundle2, "fb_auto_applink");
                            }
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused3) {
                    } catch (Throwable th) {
                        Y4.a.a(L.class, th);
                    }
                }
                Context context3 = v.a().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getApplicationContext().applicationContext");
                Intrinsics.checkNotNullParameter(context3, "context");
                com.facebook.appevents.k kVar2 = new com.facebook.appevents.k(context3, (String) null);
                if (!Y4.a.b(kVar2)) {
                    try {
                        D2.y yVar = com.facebook.appevents.h.f19512a;
                        com.facebook.appevents.h.c(com.facebook.appevents.o.f19534a);
                    } catch (Throwable th2) {
                        Y4.a.a(kVar2, th2);
                    }
                    break;
                }
                return null;
        }
    }
}
