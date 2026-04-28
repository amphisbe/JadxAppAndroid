package com.facebook.internal;

import K9.w;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.adjust.sdk.Constants;
import com.facebook.C;
import com.facebook.H;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C2996c;
import com.facebook.internal.E;
import com.facebook.p;
import com.facebook.v;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19740a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f19741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f19742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f19743d;

    public /* synthetic */ u(Context context, String str, String str2) {
        this.f19741b = context;
        this.f19742c = str;
        this.f19743d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        final int i7 = 1;
        final int i9 = 0;
        switch (this.f19740a) {
            case 0:
                String applicationId = this.f19742c;
                Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
                Context context = this.f19741b;
                Intrinsics.checkNotNullParameter(context, "$context");
                String gateKeepersKey = this.f19743d;
                Intrinsics.checkNotNullParameter(gateKeepersKey, "$gateKeepersKey");
                JSONObject jSONObjectA = v.a();
                if (jSONObjectA.length() != 0) {
                    v.d(applicationId, jSONObjectA);
                    context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectA.toString()).apply();
                    v.f19747d = Long.valueOf(System.currentTimeMillis());
                }
                v.e();
                v.f19744a.set(false);
                return;
            default:
                Context context2 = this.f19741b;
                String settingsKey = this.f19742c;
                String applicationId2 = this.f19743d;
                Intrinsics.checkNotNullParameter(context2, "$context");
                Intrinsics.checkNotNullParameter(settingsKey, "$settingsKey");
                Intrinsics.checkNotNullParameter(applicationId2, "$applicationId");
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
                x xVarE = null;
                String string = sharedPreferences.getString(settingsKey, null);
                boolean zD = L.D(string);
                A a3 = A.f19612a;
                if (!zD) {
                    if (string == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        com.facebook.v vVar = com.facebook.v.f19952a;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        xVarE = A.e(applicationId2, jSONObject);
                    }
                    break;
                }
                JSONObject jSONObjectA2 = A.a();
                A.e(applicationId2, jSONObjectA2);
                sharedPreferences.edit().putString(settingsKey, jSONObjectA2.toString()).apply();
                if (xVarE != null) {
                    String str = xVarE.f19760i;
                    if (!A.f19617f && str != null && str.length() > 0) {
                        A.f19617f = true;
                        Log.w(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, str);
                    }
                }
                AtomicBoolean atomicBoolean = v.f19744a;
                Intrinsics.checkNotNullParameter(applicationId2, "applicationId");
                JSONObject jSONObjectA3 = v.a();
                Context contextA = com.facebook.v.a();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(com.applovin.impl.N.m("com.facebook.internal.APP_GATEKEEPERS.%s", "java.lang.String.format(format, *args)", 1, new Object[]{applicationId2}), jSONObjectA3.toString()).apply();
                v.d(applicationId2, jSONObjectA3);
                Z6.a aVar = O4.h.f6138a;
                Context contextA2 = com.facebook.v.a();
                final String applicationId3 = com.facebook.v.b();
                if (com.facebook.L.c()) {
                    if (contextA2 instanceof Application) {
                        Application context3 = (Application) contextA2;
                        Intrinsics.checkNotNullParameter(context3, "application");
                        Intrinsics.checkNotNullParameter(context3, "application");
                        if (!com.facebook.v.f19964o.get()) {
                            throw new com.facebook.p("The Facebook sdk must be initialized before calling activateApp");
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = com.facebook.appevents.c.f19499a;
                        if (!com.facebook.appevents.c.f19501c) {
                            if (com.facebook.appevents.k.b() == null) {
                                Rb.c.G();
                            }
                            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
                            if (scheduledThreadPoolExecutorB == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            scheduledThreadPoolExecutorB.execute(new H4.a(13));
                        }
                        com.facebook.appevents.t tVar = com.facebook.appevents.t.f19550a;
                        if (!Y4.a.b(com.facebook.appevents.t.class)) {
                            try {
                                if (!com.facebook.appevents.t.f19552c.get()) {
                                    com.facebook.appevents.t.f19550a.b();
                                    break;
                                }
                            } catch (Throwable th) {
                                Y4.a.a(com.facebook.appevents.t.class, th);
                            }
                        }
                        com.facebook.v vVar2 = com.facebook.v.f19952a;
                        if (!Y4.a.b(com.facebook.v.class)) {
                            try {
                                Intrinsics.checkNotNullParameter(context3, "context");
                                Intrinsics.checkNotNullParameter(applicationId3, "applicationId");
                                final Context applicationContext = context3.getApplicationContext();
                                if (applicationContext != null) {
                                    AtomicBoolean atomicBoolean2 = v.f19744a;
                                    if (!v.b("app_events_killswitch", com.facebook.v.b(), false)) {
                                        com.facebook.v.c().execute(new Runnable() { // from class: Q4.a
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                g gVar = g.f6701a;
                                                String applicationId4 = applicationId3;
                                                Context context4 = applicationContext;
                                                switch (i7) {
                                                    case 0:
                                                        if (Y4.a.b(b.class)) {
                                                            return;
                                                        }
                                                        try {
                                                            Intrinsics.checkNotNullParameter(context4, "$context");
                                                            SharedPreferences sharedPreferences2 = context4.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                            String strStringPlus = Intrinsics.stringPlus(applicationId4, "pingForOnDevice");
                                                            if (sharedPreferences2.getLong(strStringPlus, 0L) == 0) {
                                                                if (!Y4.a.b(g.class)) {
                                                                    try {
                                                                        Intrinsics.checkNotNullParameter(applicationId4, "applicationId");
                                                                        gVar.b(d.MOBILE_APP_INSTALL, applicationId4, w.f4882a);
                                                                    } catch (Throwable th2) {
                                                                        Y4.a.a(g.class, th2);
                                                                    }
                                                                    break;
                                                                }
                                                                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                                                                editorEdit.putLong(strStringPlus, System.currentTimeMillis());
                                                                editorEdit.apply();
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th3) {
                                                            Y4.a.a(b.class, th3);
                                                            return;
                                                        }
                                                    default:
                                                        Intrinsics.checkNotNullParameter(context4, "$applicationContext");
                                                        Intrinsics.checkNotNullParameter(applicationId4, "$applicationId");
                                                        v vVar3 = v.f19952a;
                                                        if (Y4.a.b(vVar3)) {
                                                            return;
                                                        }
                                                        try {
                                                            C2996c c2996cB = AbstractC3003j.b(context4);
                                                            SharedPreferences sharedPreferences3 = context4.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                            String strStringPlus2 = Intrinsics.stringPlus(applicationId4, "ping");
                                                            long j = sharedPreferences3.getLong(strStringPlus2, 0L);
                                                            try {
                                                                HashMap map = O4.g.f6137a;
                                                                JSONObject jSONObjectA4 = O4.g.a(O4.f.f6134a, c2996cB, com.bumptech.glide.d.w(context4), v.f(context4), context4);
                                                                String strE = Rb.c.E();
                                                                if (strE != null) {
                                                                    jSONObjectA4.put(Constants.INSTALL_REFERRER, strE);
                                                                }
                                                                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                                                String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId4}, 1));
                                                                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                                                                v.f19967r.getClass();
                                                                String str3 = C.j;
                                                                C cL = Rb.c.L(null, str2, jSONObjectA4, null);
                                                                if (j == 0 && cL.c().f19417c == null) {
                                                                    SharedPreferences.Editor editorEdit2 = sharedPreferences3.edit();
                                                                    editorEdit2.putLong(strStringPlus2, System.currentTimeMillis());
                                                                    editorEdit2.apply();
                                                                    B8.c cVar = E.f19623c;
                                                                    H h9 = H.f19426d;
                                                                    Intrinsics.checkNotNullExpressionValue("com.facebook.v", "TAG");
                                                                    B8.c.o(h9, "com.facebook.v", "MOBILE_APP_INSTALL has been logged");
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (JSONException e2) {
                                                                throw new p("An error occurred while publishing install.", e2);
                                                            }
                                                        } catch (Exception unused2) {
                                                            return;
                                                        } catch (Throwable th4) {
                                                            Y4.a.a(vVar3, th4);
                                                            return;
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    C3012t c3012t = C3012t.f19738a;
                                    if (C3012t.b(r.OnDeviceEventProcessing) && Q4.b.a() && !Y4.a.b(Q4.b.class)) {
                                        try {
                                            final Context contextA3 = com.facebook.v.a();
                                            com.facebook.v.c().execute(new Runnable() { // from class: Q4.a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    g gVar = g.f6701a;
                                                    String applicationId4 = applicationId3;
                                                    Context context4 = contextA3;
                                                    switch (i9) {
                                                        case 0:
                                                            if (Y4.a.b(b.class)) {
                                                                return;
                                                            }
                                                            try {
                                                                Intrinsics.checkNotNullParameter(context4, "$context");
                                                                SharedPreferences sharedPreferences2 = context4.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                String strStringPlus = Intrinsics.stringPlus(applicationId4, "pingForOnDevice");
                                                                if (sharedPreferences2.getLong(strStringPlus, 0L) == 0) {
                                                                    if (!Y4.a.b(g.class)) {
                                                                        try {
                                                                            Intrinsics.checkNotNullParameter(applicationId4, "applicationId");
                                                                            gVar.b(d.MOBILE_APP_INSTALL, applicationId4, w.f4882a);
                                                                        } catch (Throwable th2) {
                                                                            Y4.a.a(g.class, th2);
                                                                        }
                                                                        break;
                                                                    }
                                                                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                                                                    editorEdit.putLong(strStringPlus, System.currentTimeMillis());
                                                                    editorEdit.apply();
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th3) {
                                                                Y4.a.a(b.class, th3);
                                                                return;
                                                            }
                                                        default:
                                                            Intrinsics.checkNotNullParameter(context4, "$applicationContext");
                                                            Intrinsics.checkNotNullParameter(applicationId4, "$applicationId");
                                                            v vVar3 = v.f19952a;
                                                            if (Y4.a.b(vVar3)) {
                                                                return;
                                                            }
                                                            try {
                                                                C2996c c2996cB = AbstractC3003j.b(context4);
                                                                SharedPreferences sharedPreferences3 = context4.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                                                                String strStringPlus2 = Intrinsics.stringPlus(applicationId4, "ping");
                                                                long j = sharedPreferences3.getLong(strStringPlus2, 0L);
                                                                try {
                                                                    HashMap map = O4.g.f6137a;
                                                                    JSONObject jSONObjectA4 = O4.g.a(O4.f.f6134a, c2996cB, com.bumptech.glide.d.w(context4), v.f(context4), context4);
                                                                    String strE = Rb.c.E();
                                                                    if (strE != null) {
                                                                        jSONObjectA4.put(Constants.INSTALL_REFERRER, strE);
                                                                    }
                                                                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                                                                    String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId4}, 1));
                                                                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                                                                    v.f19967r.getClass();
                                                                    String str3 = C.j;
                                                                    C cL = Rb.c.L(null, str2, jSONObjectA4, null);
                                                                    if (j == 0 && cL.c().f19417c == null) {
                                                                        SharedPreferences.Editor editorEdit2 = sharedPreferences3.edit();
                                                                        editorEdit2.putLong(strStringPlus2, System.currentTimeMillis());
                                                                        editorEdit2.apply();
                                                                        B8.c cVar = E.f19623c;
                                                                        H h9 = H.f19426d;
                                                                        Intrinsics.checkNotNullExpressionValue("com.facebook.v", "TAG");
                                                                        B8.c.o(h9, "com.facebook.v", "MOBILE_APP_INSTALL has been logged");
                                                                        return;
                                                                    }
                                                                    return;
                                                                } catch (JSONException e2) {
                                                                    throw new p("An error occurred while publishing install.", e2);
                                                                }
                                                            } catch (Exception unused2) {
                                                                return;
                                                            } catch (Throwable th4) {
                                                                Y4.a.a(vVar3, th4);
                                                                return;
                                                            }
                                                    }
                                                }
                                            });
                                        } catch (Throwable th2) {
                                            Y4.a.a(Q4.b.class, th2);
                                        }
                                    }
                                    break;
                                }
                            } catch (Throwable th3) {
                                Y4.a.a(com.facebook.v.class, th3);
                            }
                        }
                        O4.d.c(context3, applicationId3);
                    } else {
                        Log.w("O4.h", "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
                    }
                }
                A.f19615d.set(A.f19614c.containsKey(applicationId2) ? z.f19771c : z.f19772d);
                a3.g();
                return;
        }
    }

    public /* synthetic */ u(String str, Context context, String str2) {
        this.f19742c = str;
        this.f19741b = context;
        this.f19743d = str2;
    }
}
