package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.j;
import com.unity3d.services.core.fid.Constants;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile d f25168l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Object> f25170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FastKV f25171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25172d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f25176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25177i;
    private com.mbridge.msdk.preload.a j;
    private String k;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25178a;

        public a(Context context) {
            this.f25178a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.h(this.f25178a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            d.this.g();
            d.this.d();
            Looper.loop();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            dVar.a(dVar.f25173e);
            new h(d.this.f25176h).a();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.d$d, reason: collision with other inner class name */
    public class C0212d implements a.e {
        public C0212d() {
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25183a;

        public e(String str) {
            this.f25183a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(350L);
            } catch (InterruptedException e2) {
                p0.b("SDKController", e2.getMessage());
            }
            new j().b(d.this.f25176h, this.f25183a, d.this.f25174f);
        }
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            com.mbridge.msdk.timer.b.class.getDeclaredMethod("start", null).invoke(com.mbridge.msdk.timer.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null), null);
        } catch (Throwable th) {
            p0.b("SDKController", th.getMessage(), th);
        }
    }

    public boolean e() {
        return true;
    }

    public void f() {
    }

    private void c() {
        com.mbridge.msdk.foundation.controller.c.m().b(this.f25176h);
        com.mbridge.msdk.foundation.controller.c.m().e(this.f25173e);
        com.mbridge.msdk.foundation.controller.c.m().f(this.f25174f);
        com.mbridge.msdk.foundation.controller.c.m().d(this.k);
        com.mbridge.msdk.foundation.controller.c.m().b(this.f25175g);
        com.mbridge.msdk.foundation.controller.c.m().c(new C0212d());
        try {
            com.mbridge.msdk.foundation.same.net.utils.d.h().j();
        } catch (Throwable th) {
            p0.b("SDKController", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        List<com.mbridge.msdk.foundation.entity.a> listG;
        Object objNewInstance;
        Object objNewInstance2;
        try {
            g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD == null || (listG = gVarD.g()) == null || listG.size() <= 0) {
                return;
            }
            for (com.mbridge.msdk.foundation.entity.a aVar : listG) {
                if (aVar.a() == 287) {
                    if (this.f25176h != null && (objNewInstance = MBInterstitialVideoHandler.class.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                        MBInterstitialVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(objNewInstance, null);
                    }
                } else if (aVar.a() == 94 && (objNewInstance2 = MBRewardVideoHandler.class.getConstructor(String.class, String.class).newInstance("", aVar.b())) != null) {
                    MBRewardVideoHandler.class.getMethod("loadFormSelfFilling", null).invoke(objNewInstance2, null);
                }
            }
        } catch (Throwable th) {
            p0.b("SDKController", th.getMessage());
        }
    }

    public void b() {
        a(this.f25176h.getApplicationContext());
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new b());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c());
            com.mbridge.msdk.foundation.same.report.j.b();
        } catch (Exception unused) {
            p0.b("SDKController", "get app setting failed");
        }
        this.f25172d = true;
    }

    public static d a() {
        if (f25168l == null) {
            synchronized (d.class) {
                try {
                    if (f25168l == null) {
                        f25168l = new d();
                    }
                } finally {
                }
            }
        }
        return f25168l;
    }

    public void b(String str) {
        if (this.j == null) {
            this.j = new com.mbridge.msdk.preload.a();
        }
        try {
            Map<String, Object> map = this.f25170b;
            if (map == null || map.size() <= 0 || !this.f25170b.containsKey(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)) {
                return;
            }
            int iIntValue = ((Integer) this.f25170b.get(MBridgeConstans.PROPERTIES_LAYOUT_TYPE)).intValue();
            if (iIntValue == 0) {
                this.j.a(this.f25170b, this.f25169a);
                return;
            }
            if (1 == iIntValue) {
                this.j.a(this.f25170b);
            } else if (2 != iIntValue) {
                p0.b("SDKController", "unknow layout type in preload");
            } else {
                this.j.b(this.f25170b);
            }
        } catch (Exception e2) {
            p0.b("SDKController", e2.getMessage());
        }
    }

    public void a(Map map, Context context) {
        Object obj;
        if (context != null) {
            if (!TextUtils.isEmpty(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE)) {
                com.mbridge.msdk.foundation.controller.c.m().c(MBridgeConstans.DEVELOPER_CUSTOM_PACKAGE);
            } else if (map.containsKey(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME) && (obj = map.get(MBridgeConstans.KEY_MBRIDGE_CUSTOM_PACKAGE_NAME)) != null) {
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    com.mbridge.msdk.foundation.controller.c.m().c(str);
                }
            }
            if (map != null) {
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPID)) {
                    this.f25173e = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPID);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_APPKEY)) {
                    this.f25174f = (String) map.get(MBridgeConstans.ID_MBRIDGE_APPKEY);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_WX_APPID)) {
                    this.k = (String) map.get(MBridgeConstans.ID_MBRIDGE_WX_APPID);
                }
                if (map.containsKey(MBridgeConstans.PACKAGE_NAME_MANIFEST)) {
                    this.f25175g = (String) map.get(MBridgeConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH)) {
                    this.f25177i = (String) map.get(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH);
                }
            }
            this.f25176h = context.getApplicationContext();
            c();
            if (this.f25172d) {
                return;
            }
            b();
            l0.l(context);
            long jX0 = com.mbridge.msdk.setting.h.b().b(this.f25173e).x0();
            if (jX0 != 1300) {
                new Handler(Looper.getMainLooper()).postDelayed(new a(context), jX0);
            }
        }
    }

    private void a(Context context) {
        String string;
        try {
            if (e() && this.f25171c == null) {
                try {
                    this.f25171c = new FastKV.Builder(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), j0.a("H+tU+FeXHM==")).build();
                } catch (Exception unused) {
                    this.f25171c = null;
                }
            }
            FastKV fastKV = this.f25171c;
            String string2 = "";
            if (fastKV != null) {
                String string3 = fastKV.getString(j0.a("H+tU+bfPhM=="), "");
                String string4 = this.f25171c.getString(j0.a("H+tU+Fz8"), "");
                if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                    com.mbridge.msdk.foundation.same.a.f25472V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b");
                    com.mbridge.msdk.foundation.same.a.f25481g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j);
                }
                if (TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                    if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                        return;
                    }
                    this.f25171c.putString(j0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f25472V);
                    this.f25171c.putString(j0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f25481g);
                    return;
                }
                com.mbridge.msdk.foundation.same.a.f25472V = string3;
                com.mbridge.msdk.foundation.same.a.f25481g = string4;
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.f25472V);
                com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(j0.a("H+tU+FeXHM=="), 0);
            if (sharedPreferences != null) {
                string2 = sharedPreferences.getString(j0.a("H+tU+bfPhM=="), "");
                string = sharedPreferences.getString(j0.a("H+tU+Fz8"), "");
            } else {
                string = "";
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) {
                com.mbridge.msdk.foundation.same.a.f25472V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b");
                com.mbridge.msdk.foundation.same.a.f25481g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j);
            }
            if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string)) {
                if ((TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25472V) && TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.f25481g)) || sharedPreferences == null) {
                    return;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(j0.a("H+tU+bfPhM=="), com.mbridge.msdk.foundation.same.a.f25472V);
                editorEdit.putString(j0.a("H+tU+Fz8"), com.mbridge.msdk.foundation.same.a.f25481g);
                editorEdit.apply();
                return;
            }
            com.mbridge.msdk.foundation.same.a.f25472V = string2;
            com.mbridge.msdk.foundation.same.a.f25481g = string;
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b", com.mbridge.msdk.foundation.same.a.f25472V);
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(t.j, com.mbridge.msdk.foundation.same.a.f25481g);
        } catch (Throwable th) {
            p0.b("SDKController", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (com.mbridge.msdk.setting.h.b() == null) {
            return;
        }
        com.mbridge.msdk.setting.h hVarB = com.mbridge.msdk.setting.h.b();
        if (hVarB != null) {
            g gVarD = hVarB.d(str);
            if (gVarD != null) {
                MBridgeConstans.OMID_JS_SERVICE_URL = gVarD.U();
                MBridgeConstans.OMID_JS_H5_URL = gVarD.T();
                if (!TextUtils.isEmpty(gVarD.u())) {
                    com.mbridge.msdk.foundation.same.net.utils.d.h().f25641i = gVarD.u();
                    com.mbridge.msdk.foundation.same.net.utils.d.h().e();
                }
                if (!TextUtils.isEmpty(gVarD.v())) {
                    com.mbridge.msdk.foundation.same.net.utils.d.h().f25643m = gVarD.v();
                    com.mbridge.msdk.foundation.same.net.utils.d.h().f();
                }
            } else {
                MBridgeConstans.OMID_JS_SERVICE_URL = com.mbridge.msdk.setting.net.b.f27619b;
                MBridgeConstans.OMID_JS_H5_URL = com.mbridge.msdk.setting.net.b.f27618a;
            }
        }
        if (com.mbridge.msdk.setting.h.b().f(str) && com.mbridge.msdk.setting.h.b().a(str, 1, (String) null)) {
            if (com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("is_first_init", 0) == 0) {
                try {
                    com.mbridge.msdk.foundation.buffer.sharedperference.a.b().b("is_first_init", 1);
                    if (TextUtils.isEmpty(f.d())) {
                        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(str));
                    } else {
                        new j().b(this.f25176h, str, this.f25174f);
                    }
                    return;
                } catch (Throwable unused) {
                    new j().b(this.f25176h, str, this.f25174f);
                    return;
                }
            }
            new j().b(this.f25176h, str, this.f25174f);
        }
    }

    public void a(Map<String, Object> map, int i7) {
        if (MBridgeSDKFactory.getMBridgeSDK().getStatus() != MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            p0.b("SDKController", "preloaad failed,sdk do not inited");
            return;
        }
        this.f25170b = map;
        this.f25169a = i7;
        String strB = com.mbridge.msdk.foundation.controller.c.m().b();
        if (map != null) {
            b(strB);
        }
    }
}
