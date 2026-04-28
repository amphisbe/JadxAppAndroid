package com.mbridge.msdk.omsdk;

import F2.f;
import Yb.l;
import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import android.view.WindowManager;
import android.webkit.WebView;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.MBConfiguration;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import n4.C4019d;
import n7.C4039a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u7.AbstractC4504a;
import v7.AbstractC4530b;
import y7.g;
import y7.i;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26953a = DomainNameUtils.VERIFICATION_URL;

    public class a extends com.mbridge.msdk.foundation.same.net.handler.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f26954b;

        public a(Context context) {
            this.f26954b = context;
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void a(String str) {
            p0.a("OMSDK", "fetch OMJSContent failed, errorCode = " + str);
            new h(this.f26954b).a("", "", "", "", "fetch OM failed, request failed");
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void b(String str) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = str;
            b.b(str);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.omsdk.b$b, reason: collision with other inner class name */
    public class RunnableC0247b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26955a;

        public RunnableC0247b(String str) {
            this.f26955a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                File file = new File(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt");
                if (file.exists()) {
                    file.delete();
                }
                n0.a(this.f26955a.getBytes(), file);
            } catch (Exception e2) {
                p0.a("OMSDK", e2.getMessage());
            }
        }
    }

    public class c extends com.mbridge.msdk.foundation.same.net.handler.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f26956b;

        public c(Context context) {
            this.f26956b = context;
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void a(String str) {
            p0.a("OMSDK", "fetch OMJSH5Content failed, errorCode = " + str);
            new h(this.f26956b).a("", "", "", "", "fetch OM H5 failed, request failed");
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void b(String str) {
            MBridgeConstans.OMID_JS_H5_CONTENT = str;
            b.c(str);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26957a;

        public d(String str) {
            this.f26957a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                File file = new File(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
                if (file.exists()) {
                    file.delete();
                }
                n0.a(this.f26957a.getBytes(), file);
            } catch (Exception e2) {
                p0.a("OMSDK", e2.getMessage());
            }
        }
    }

    private static void a(Context context) {
        byte b8 = 0;
        A0.e eVar = AbstractC4504a.f37845a;
        if (eVar.f27a) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        android.support.v4.media.session.a.a(applicationContext, "Application Context cannot be null");
        if (eVar.f27a) {
            return;
        }
        eVar.f27a = true;
        f fVarD = f.d();
        Object obj = fVarD.f2916c;
        fVarD.f2917d = new H7.a(new Handler(), applicationContext, new C4019d(), fVarD);
        y7.b bVar = y7.b.f39775e;
        boolean z3 = applicationContext instanceof Application;
        if (z3) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(bVar);
        }
        l.f8712a = (UiModeManager) applicationContext.getSystemService("uimode");
        WindowManager windowManager = B7.b.f554a;
        B7.b.f556c = applicationContext.getResources().getDisplayMetrics().density;
        B7.b.f554a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new B7.c(b8 == true ? 1 : 0), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        g.f39784b.f39785a = applicationContext.getApplicationContext();
        y7.a aVar = y7.a.f39769f;
        if (!aVar.f39772c) {
            I7.e eVar2 = aVar.f39773d;
            eVar2.getClass();
            if (z3) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(eVar2);
            }
            eVar2.f4088d = aVar;
            eVar2.f4086b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            eVar2.f4087c = runningAppProcessInfo.importance == 100;
            aVar.f39774e = eVar2.f4087c;
            aVar.f39772c = true;
        }
        i.f39787d.f39788a = new WeakReference(applicationContext);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        applicationContext.registerReceiver(new B7.c(4), intentFilter);
    }

    public static String b() {
        try {
            File file = new File(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
            if (file.exists()) {
                return n0.e(file);
            }
        } catch (Exception e2) {
            p0.a("OMSDK", e2.getMessage());
        }
        return "";
    }

    public static void c(Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_URL)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = "";
            new h(context).a("", "", "", "", "fetch OM failed, OMID_JS_H5_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new com.mbridge.msdk.omsdk.a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_H5_URL, (com.mbridge.msdk.foundation.same.net.wrapper.e) null, new c(context), "om_sdk", 60000L);
            } catch (Exception e2) {
                p0.b("OMSDK", e2.getMessage());
            }
        }
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_URL)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = "";
            new h(context).a("", "", "", "", "fetch OM failed, OMID_JS_SERVICE_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new com.mbridge.msdk.omsdk.a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_SERVICE_URL, (com.mbridge.msdk.foundation.same.net.wrapper.e) null, new a(context), "om_sdk", 60000L);
            } catch (Exception e2) {
                p0.b("OMSDK", e2.getMessage());
            }
        }
    }

    public static void c(String str) {
        new Thread(new d(str)).start();
    }

    public static void b(String str) {
        new Thread(new RunnableC0247b(str)).start();
    }

    public static AbstractC4530b a(Context context, boolean z3, String str, String str2, String str3, String str4, String str5, String str6) {
        C4039a c4039a;
        v7.d dVar;
        v7.g gVar;
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = a();
        }
        v7.i iVarB = null;
        if (!TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) && !TextUtils.isEmpty(str)) {
            try {
                a(context);
                android.support.v4.media.session.a.b("Mintegral", "Name is null or empty");
                android.support.v4.media.session.a.b(MBConfiguration.SDK_VERSION, "Version is null or empty");
                c4039a = new C4039a();
                dVar = z3 ? v7.d.NATIVE_DISPLAY : v7.d.VIDEO;
                gVar = v7.g.NATIVE;
                if (z3) {
                    gVar = v7.g.NONE;
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
            } catch (Exception e10) {
                e = e10;
            }
            try {
                iVarB = AbstractC4530b.b(androidx.viewpager.widget.b.i(dVar, gVar), D9.d.a(c4039a, MBridgeConstans.OMID_JS_SERVICE_CONTENT, a(str, context, str2, str3, str4, str6), str5, str2));
                p0.a("OMSDK", "adSession create success");
                return iVarB;
            } catch (IllegalArgumentException e11) {
                e = e11;
                p0.b("OMSDK", e.getMessage());
                new h(context).a(str2, str6, str3, str4, "failed, exception " + e.getMessage());
                return iVarB;
            } catch (Exception e12) {
                e = e12;
                p0.b("OMSDK", e.getMessage());
                new h(context).a(str2, str6, str3, str4, N.l(e, new StringBuilder("failed, exception ")));
                return iVarB;
            }
        }
        p0.a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(str) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
        new h(context).a(str2, str6, str3, str4, "failed, OMID_JS_SERVICE_CONTENT null or omid null");
        return null;
    }

    public static String a() {
        try {
            return n0.e(new File(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt"));
        } catch (Exception e2) {
            p0.a("OMSDK", e2.getMessage());
            return "";
        }
    }

    private static List<v7.h> a(String str, Context context, String str2, String str3, String str4, String str5) {
        v7.h hVarA;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (str != null) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    String strOptString = jSONObjectOptJSONObject.optString("vkey", "");
                    URL url = new URL(jSONObjectOptJSONObject.optString("et_url", ""));
                    String strOptString2 = jSONObjectOptJSONObject.optString("verification_p", "");
                    if (TextUtils.isEmpty(strOptString2)) {
                        if (TextUtils.isEmpty(strOptString)) {
                            hVarA = new v7.h(null, url, null);
                        } else {
                            hVarA = new v7.h(null, url, null);
                        }
                    } else {
                        hVarA = v7.h.a(strOptString, url, strOptString2);
                    }
                    arrayList.add(hVarA);
                }
            }
        } catch (IllegalArgumentException e2) {
            p0.b("OMSDK", e2.getMessage());
            new h(context).a(str2, str5, str3, str4, "failed, exception " + e2.getMessage());
        } catch (MalformedURLException e10) {
            p0.b("OMSDK", e10.getMessage());
            new h(context).a(str2, str5, str3, str4, "failed, exception " + e10.getMessage());
        } catch (JSONException e11) {
            p0.b("OMSDK", e11.getMessage());
            new h(context).a(str2, str5, str3, str4, "failed, exception " + e11.getMessage());
        }
        return arrayList;
    }

    public static AbstractC4530b a(Context context, WebView webView, String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = a();
        }
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = b();
        }
        if (!TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) && !TextUtils.isEmpty(campaignEx.getOmid())) {
            return a(context, webView, (String) null, v7.d.DEFINED_BY_JAVASCRIPT);
        }
        p0.a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(campaignEx.getOmid()) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
        new h(context).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), campaignEx.getCampaignUnitId(), "failed, OMID_JS_SERVICE_CONTENT null or omid null");
        return null;
    }

    public static AbstractC4530b a(Context context, WebView webView, String str, v7.d dVar) {
        a(context);
        androidx.viewpager.widget.b bVarI = androidx.viewpager.widget.b.i(v7.d.HTML_DISPLAY, v7.g.NONE);
        android.support.v4.media.session.a.b("Mintegral", "Name is null or empty");
        android.support.v4.media.session.a.b(MBConfiguration.SDK_VERSION, "Version is null or empty");
        C4039a c4039a = new C4039a();
        android.support.v4.media.session.a.a(webView, "WebView is null");
        if (str != null && str.length() > 256) {
            throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
        }
        v7.i iVarB = AbstractC4530b.b(bVarI, new D9.d(c4039a, webView, null, null, null, str, v7.c.HTML));
        iVarB.d(webView);
        return iVarB;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = b();
        }
        return TextUtils.isEmpty(str) ? str : str.replace("/*OMSDK_INSERT_HERE*/", MBridgeConstans.OMID_JS_H5_CONTENT).replace("[INSERT RESOURCE URL]", f26953a);
    }
}
