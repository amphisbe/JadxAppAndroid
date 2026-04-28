package com.facebook.login;

import K9.AbstractC0528l;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import c0.RunnableC1022d;
import com.facebook.C1135a;
import com.facebook.FacebookActivity;
import com.facebook.InterfaceC3015l;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C3002i;
import com.facebook.internal.EnumC3001h;
import com.facebook.internal.InterfaceC3000g;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f19784b = new z();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f19785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f19786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile A f19787e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f19788a;

    static {
        String[] elements = {"ads_management", "create_event", "rsvp_event"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f19785c = AbstractC0528l.H0(elements);
        String string = A.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "LoginManager::class.java.toString()");
        f19786d = string;
    }

    public A() {
        AbstractC3003j.l();
        SharedPreferences sharedPreferences = com.facebook.v.a().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.f19788a = sharedPreferences;
        if (!com.facebook.v.f19961l || AbstractC3003j.c() == null) {
            return;
        }
        o.h.a(com.facebook.v.a(), "com.android.chrome", new C3019d());
        Context contextA = com.facebook.v.a();
        String packageName = com.facebook.v.a().getPackageName();
        if (packageName == null) {
            return;
        }
        Context applicationContext = contextA.getApplicationContext();
        try {
            o.h.a(applicationContext, packageName, new o.b(applicationContext));
        } catch (SecurityException unused) {
        }
    }

    public static void a(Activity activity, s sVar, Map map, com.facebook.p pVar, boolean z3, r rVar) {
        w wVarD = z.f19932a.d(activity);
        if (wVarD == null) {
            return;
        }
        if (rVar == null) {
            ScheduledExecutorService scheduledExecutorService = w.f19925d;
            if (Y4.a.b(w.class)) {
                return;
            }
            try {
                wVarD.a("fb_mobile_login_complete", "");
                return;
            } catch (Throwable th) {
                Y4.a.a(w.class, th);
                return;
            }
        }
        HashMap loggingExtras = new HashMap();
        loggingExtras.put("try_login_activity", z3 ? "1" : "0");
        String str = rVar.f19886e;
        String str2 = rVar.f19892m ? "foa_mobile_login_complete" : "fb_mobile_login_complete";
        if (Y4.a.b(wVarD)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(loggingExtras, "loggingExtras");
            ScheduledExecutorService scheduledExecutorService2 = w.f19925d;
            Bundle bundleB = z.b(str);
            if (sVar != null) {
                bundleB.putString("2_result", sVar.f19902a);
            }
            if ((pVar == null ? null : pVar.getMessage()) != null) {
                bundleB.putString("5_error_message", pVar.getMessage());
            }
            JSONObject jSONObject = loggingExtras.isEmpty() ? null : new JSONObject(loggingExtras);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleB.putString("6_extras", jSONObject.toString());
            }
            wVarD.f19927b.G(bundleB, str2);
            if (sVar != s.SUCCESS || Y4.a.b(wVarD)) {
                return;
            }
            try {
                w.f19925d.schedule(new RunnableC1022d(15, wVarD, z.b(str)), 5L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                Y4.a.a(wVarD, th2);
            }
        } catch (Throwable th3) {
            Y4.a.a(wVarD, th3);
        }
    }

    public final void b(Activity activity, Collection collection) {
        String strH;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (z.e(str)) {
                    throw new com.facebook.p(AbstractC4549a.g("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                }
            }
        }
        a2.f loginConfig = new a2.f(collection);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        if (activity instanceof f.j) {
            Log.w(f19786d, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        EnumC3016a enumC3016a = EnumC3016a.f19814a;
        try {
            strH = com.facebook.appevents.i.h((String) loginConfig.f9078d);
        } catch (com.facebook.p unused) {
            enumC3016a = EnumC3016a.f19815b;
            strH = (String) loginConfig.f9078d;
        }
        EnumC3016a enumC3016a2 = enumC3016a;
        String str2 = strH;
        Set setG1 = K9.t.g1((Set) loginConfig.f9076b);
        String strB = com.facebook.v.b();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        r request = new r(setG1, strB, string, (String) loginConfig.f9077c, (String) loginConfig.f9078d, str2, enumC3016a2);
        Date date = C1135a.f19453l;
        request.f19887f = android.support.v4.media.session.a.D();
        request.j = null;
        request.k = false;
        request.f19892m = false;
        request.f19893n = false;
        Intrinsics.checkNotNullParameter(activity, "activity");
        w wVarD = z.f19932a.d(activity);
        if (wVarD != null) {
            String str3 = request.f19892m ? "foa_mobile_login_start" : "fb_mobile_login_start";
            if (!Y4.a.b(wVarD)) {
                try {
                    Intrinsics.checkNotNullParameter(request, "pendingLoginRequest");
                    ScheduledExecutorService scheduledExecutorService = w.f19925d;
                    Bundle bundleB = z.b(request.f19886e);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("login_behavior", "NATIVE_WITH_FALLBACK");
                        jSONObject.put("request_code", EnumC3001h.Login.a());
                        jSONObject.put("permissions", TextUtils.join(",", request.f19883b));
                        jSONObject.put("default_audience", request.f19884c.toString());
                        jSONObject.put("isReauthorize", request.f19887f);
                        String str4 = wVarD.f19928c;
                        if (str4 != null) {
                            jSONObject.put("facebookVersion", str4);
                        }
                        D d9 = request.f19891l;
                        if (d9 != null) {
                            jSONObject.put("target_app", d9.f19798a);
                        }
                        bundleB.putString("6_extras", jSONObject.toString());
                    } catch (JSONException unused2) {
                    }
                    wVarD.f19927b.G(bundleB, str3);
                } catch (Throwable th) {
                    Y4.a.a(wVarD, th);
                }
            }
        }
        Z5.e eVar = C3002i.f19688b;
        EnumC3001h enumC3001h = EnumC3001h.Login;
        int iA = enumC3001h.a();
        InterfaceC3000g callback = new InterfaceC3000g() { // from class: com.facebook.login.y
            @Override // com.facebook.internal.InterfaceC3000g
            public final void a(int i7, Intent intent) {
                A this$0 = this.f19931a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.c(i7, intent, null);
            }
        };
        synchronized (eVar) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            HashMap map = C3002i.f19689c;
            if (!map.containsKey(Integer.valueOf(iA))) {
                map.put(Integer.valueOf(iA), callback);
            }
        }
        Intrinsics.checkNotNullParameter(request, "request");
        Intent intent = new Intent();
        intent.setClass(com.facebook.v.a(), FacebookActivity.class);
        intent.setAction(request.f19882a.toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable(AdActivity.REQUEST_KEY_EXTRA, request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        if (com.facebook.v.a().getPackageManager().resolveActivity(intent, 0) != null) {
            try {
                int iA2 = enumC3001h.a();
                Intrinsics.checkNotNullParameter(intent, "intent");
                activity.startActivityForResult(intent, iA2);
                return;
            } catch (ActivityNotFoundException unused3) {
            }
        }
        com.facebook.p pVar = new com.facebook.p("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        a(activity, s.ERROR, null, pVar, false, request);
        throw pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r12, android.content.Intent r13, R1.q r14) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.A.c(int, android.content.Intent, R1.q):void");
    }

    public final void d(InterfaceC3015l interfaceC3015l, final R1.q qVar) {
        if (!(interfaceC3015l instanceof C3002i)) {
            throw new com.facebook.p("Unexpected CallbackManager, please use the provided Factory.");
        }
        C3002i c3002i = (C3002i) interfaceC3015l;
        int iA = EnumC3001h.Login.a();
        InterfaceC3000g callback = new InterfaceC3000g() { // from class: com.facebook.login.x
            @Override // com.facebook.internal.InterfaceC3000g
            public final void a(int i7, Intent intent) {
                A this$0 = this.f19929a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.c(i7, intent, qVar);
            }
        };
        c3002i.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        c3002i.f19690a.put(Integer.valueOf(iA), callback);
    }
}
