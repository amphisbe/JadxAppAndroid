package com.mbridge.msdk.setting;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.f0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.vungle.ads.internal.signals.SignalManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f27605a = "j";

    public class a extends com.mbridge.msdk.foundation.same.net.wrapper.d {
        public a() {
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(String str) {
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(JSONObject jSONObject) {
            if (jSONObject == null || !jSONObject.has(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I)) {
                return;
            }
            try {
                f0.a().a(jSONObject.getString(com.mbridge.msdk.foundation.entity.b.JSON_KEY_C_I));
            } catch (Exception e2) {
                p0.b(j.f27605a, e2.getMessage());
            }
        }
    }

    public class c extends com.mbridge.msdk.foundation.same.net.handler.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f27611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f27613d;

        public c(Context context, String str, String str2) {
            this.f27611b = context;
            this.f27612c = str;
            this.f27613d = str2;
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void a(String str) {
            com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r = false;
            N.C("fetch CNDSettingHost failed, errorCode = ", str, j.f27605a);
        }

        @Override // com.mbridge.msdk.foundation.same.net.handler.a
        public void b(String str) {
            p0.a(j.f27605a, "fetch CNDSettingHost success, content = " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("mkey_spare_host_ts", System.currentTimeMillis());
            com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("mkey_spare_host", str);
            for (String str2 : str.split("\n")) {
                if (!TextUtils.isEmpty(str2.trim()) && !com.mbridge.msdk.foundation.same.net.utils.d.h().f25651u.contains(str2.trim())) {
                    com.mbridge.msdk.foundation.same.net.utils.d.h().f25651u.add(str2.trim());
                    com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.add(str2.trim());
                }
            }
            j.this.a(this.f27611b, this.f27612c, this.f27613d);
        }
    }

    private String b() {
        String str = com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s ? com.mbridge.msdk.foundation.same.net.utils.d.h().f25618R : com.mbridge.msdk.foundation.same.net.utils.d.h().f25617Q;
        try {
            if (!com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s || !com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r || com.mbridge.msdk.foundation.same.net.utils.d.h().f25653w >= com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.size()) {
                return str;
            }
            String str2 = com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.get(com.mbridge.msdk.foundation.same.net.utils.d.h().f25653w);
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            if (!str2.startsWith("http") && !str2.startsWith("https")) {
                return str;
            }
            return str2.concat("/setting");
        } catch (Throwable th) {
            p0.b(f27605a, th.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.m().d()).a();
        } catch (Throwable th) {
            p0.b(f27605a, th.getMessage());
        }
    }

    public void d(Context context, String str, String str2) {
        try {
            if (com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r) {
                return;
            }
            com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r = true;
            if (System.currentTimeMillis() >= com.mbridge.msdk.foundation.buffer.sharedperference.a.b().b("mkey_spare_host_ts").longValue() + SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                String strA = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("mkey_spare_host");
                if (!TextUtils.isEmpty(strA)) {
                    for (String str3 : strA.split("\n")) {
                        if (!TextUtils.isEmpty(str3.trim()) && !com.mbridge.msdk.foundation.same.net.utils.d.h().f25651u.contains(str3.trim())) {
                            com.mbridge.msdk.foundation.same.net.utils.d.h().f25651u.add(str3.trim());
                            com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.add(str3.trim());
                        }
                    }
                    a(context, str, str2);
                    return;
                }
            }
            new com.mbridge.msdk.foundation.same.net.wrapper.c(context.getApplicationContext()).get(0, com.mbridge.msdk.foundation.same.net.utils.d.h().f25631c, new com.mbridge.msdk.foundation.same.net.wrapper.e(), new c(context, str, str2), "setting", 60000L);
        } catch (Throwable th) {
            com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r = false;
            p0.b(f27605a, th.getMessage());
        }
    }

    public void c(Context context, String str, String str2) {
        a(context, str, str2, "1", new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2) {
        if (!com.mbridge.msdk.foundation.same.net.utils.d.h().g()) {
            d(context, str, str2);
        } else {
            b(context, str, str2);
        }
    }

    public void a(Context context, String str, String str2, String str3, com.mbridge.msdk.foundation.same.net.wrapper.d dVar) {
        if (context == null) {
            return;
        }
        com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
        eVar.a(MBridgeConstans.APP_ID, str);
        eVar.a("sign", SameMD5.getMD5(str + str2));
        try {
            String strV0 = h.b().b(str).v0();
            if (TextUtils.isEmpty(strV0)) {
                strV0 = "";
            }
            eVar.a("vtag", strV0);
        } catch (Throwable th) {
            p0.b(f27605a, th.getMessage());
        }
        if (com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r) {
            eVar.a("st_net", com.mbridge.msdk.foundation.same.net.utils.d.h().f25650t + "");
        }
        eVar.a("only_p_info", str3);
        com.mbridge.msdk.setting.net.c cVar = new com.mbridge.msdk.setting.net.c(context);
        String strConcat = com.mbridge.msdk.foundation.same.net.utils.d.h().f25617Q;
        try {
            if (com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s && com.mbridge.msdk.foundation.same.net.utils.d.h().f25648r && com.mbridge.msdk.foundation.same.net.utils.d.h().f25653w < com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.size()) {
                String str4 = com.mbridge.msdk.foundation.same.net.utils.d.h().f25654x.get(com.mbridge.msdk.foundation.same.net.utils.d.h().f25653w);
                if (!TextUtils.isEmpty(str4) && (str4.startsWith("http") || str4.startsWith("https"))) {
                    strConcat = str4.concat("/setting");
                }
            }
        } catch (Throwable th2) {
            p0.b(f27605a, th2.getMessage());
        }
        cVar.get(1, strConcat, eVar, dVar, "setting", 60000L);
    }

    public void b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        a(context, str, str2, "0", new b(str, context, str2));
        a(3, 0, "");
    }

    public class d extends com.mbridge.msdk.foundation.same.net.wrapper.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27616c;

        public d(String str, String str2) {
            this.f27615b = str;
            this.f27616c = str2;
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(JSONObject jSONObject) {
            try {
                if (u0.a(jSONObject)) {
                    String strOptString = jSONObject.optString("vtag", "");
                    String strOptString2 = jSONObject.optString("rid", "");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String strF = h.b().f(this.f27615b, this.f27616c);
                            if (!TextUtils.isEmpty(strF)) {
                                try {
                                    jSONObjectOptJSONObject = h.b().a(new JSONObject(strF), jSONObjectOptJSONObject);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                        jSONObjectOptJSONObject.put("current_time", System.currentTimeMillis());
                        jSONObjectOptJSONObject.put("vtag", strOptString);
                        jSONObjectOptJSONObject.put("rid", strOptString2);
                        h.b().a(this.f27615b, this.f27616c, jSONObjectOptJSONObject.toString());
                    }
                } else {
                    h.b().j(this.f27615b, this.f27616c);
                }
                j.this.a(1, 1, "");
            } catch (Exception e10) {
                p0.b(j.f27605a, e10.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(String str) {
            j.this.a(2, 1, "");
        }
    }

    public class b extends com.mbridge.msdk.foundation.same.net.wrapper.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f27608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f27609d;

        public b(String str, Context context, String str2) {
            this.f27607b = str;
            this.f27608c = context;
            this.f27609d = str2;
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(JSONObject jSONObject) {
            try {
                j.this.a(1, 0, "");
            } catch (Throwable th) {
                p0.b(j.f27605a, th.getMessage());
            }
            try {
                if (u0.a(jSONObject)) {
                    if (jSONObject.optInt("vtag_status", 0) == 1) {
                        String strE = h.b().e(this.f27607b);
                        if (!TextUtils.isEmpty(strE)) {
                            try {
                                jSONObject = h.b().a(new JSONObject(strE), jSONObject);
                            } catch (Exception e2) {
                                p0.b(j.f27605a, e2.getMessage());
                            }
                        }
                    }
                    k.a(jSONObject);
                    jSONObject.put("current_time", System.currentTimeMillis());
                    if (com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s) {
                        if (TextUtils.isEmpty(jSONObject.optString("hst_st_t"))) {
                            jSONObject.put("hst_st_t", com.mbridge.msdk.foundation.same.net.utils.d.h().f25643m);
                        }
                    } else if (TextUtils.isEmpty(jSONObject.optString("hst_st"))) {
                        jSONObject.put("hst_st", com.mbridge.msdk.foundation.same.net.utils.d.h().f25641i);
                    }
                    h.b().h(this.f27607b, jSONObject.toString());
                    com.mbridge.msdk.foundation.same.net.utils.d.h().j();
                    k.a();
                    try {
                        if (!TextUtils.isEmpty(jSONObject.optString("mraid_js"))) {
                            com.mbridge.msdk.setting.util.a.a().a(this.f27608c, jSONObject.optString("mraid_js"));
                        }
                    } catch (Exception e10) {
                        p0.b(j.f27605a, e10.getMessage());
                    }
                    if (!TextUtils.isEmpty(jSONObject.optString("web_env_url"))) {
                        com.mbridge.msdk.setting.util.b.c().a(this.f27608c, jSONObject.optString("web_env_url"));
                    }
                    j.this.a(this.f27608c, this.f27607b);
                } else {
                    h.b().h(this.f27607b);
                }
                j.this.c();
            } catch (Exception e11) {
                p0.b(j.f27605a, e11.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.net.wrapper.d
        public void a(String str) {
            try {
                j.this.a(2, 0, str);
            } catch (Throwable th) {
                p0.b(j.f27605a, th.getMessage());
            }
            if (!com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s) {
                com.mbridge.msdk.foundation.same.net.utils.d.h().f25652v++;
            } else {
                com.mbridge.msdk.foundation.same.net.utils.d.h().f25653w++;
            }
            j.this.a(this.f27608c, this.f27607b, this.f27609d);
            j.this.c();
            N.B("get app setting error", str, j.f27605a);
        }
    }

    public void a(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = com.mbridge.msdk.foundation.controller.c.m().b();
            str2 = com.mbridge.msdk.foundation.controller.c.m().c();
        }
        if (h.b().g(str3, str) && h.b().a(str, 2, str3)) {
            com.mbridge.msdk.foundation.same.net.wrapper.e eVar = new com.mbridge.msdk.foundation.same.net.wrapper.e();
            String str4 = "[" + str3 + "]";
            eVar.a("unit_ids", str4);
            eVar.a(MBridgeConstans.APP_ID, str);
            eVar.a("sign", SameMD5.getMD5(str + str2));
            try {
                String strJ = h.b().d(str, str4).J();
                if (TextUtils.isEmpty(strJ)) {
                    strJ = "";
                }
                eVar.a("vtag", strJ);
            } catch (Throwable th) {
                p0.b(f27605a, th.getMessage());
            }
            d dVar = new d(str, str3);
            dVar.setUnitId(str3);
            new com.mbridge.msdk.setting.net.c(context).get(1, com.mbridge.msdk.foundation.same.net.utils.d.h().f25617Q, eVar, dVar, "setting", 60000L);
            a(3, 1, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str) {
        g gVarD;
        h hVarB = h.b();
        if (hVarB != null && (gVarD = hVarB.d(str)) != null) {
            MBridgeConstans.OMID_JS_SERVICE_URL = gVarD.U();
            MBridgeConstans.OMID_JS_H5_URL = gVarD.T();
        }
        com.mbridge.msdk.omsdk.b.b(context);
        com.mbridge.msdk.omsdk.b.c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, int i9, String str) {
        String strB;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("key", "2000112");
            eVar.a("st_net", Integer.valueOf(com.mbridge.msdk.foundation.same.net.utils.d.h().f25650t));
            eVar.a("result", Integer.valueOf(i7));
            eVar.a("type", Integer.valueOf(i9));
            if (i9 == 0) {
                strB = b();
            } else {
                strB = com.mbridge.msdk.foundation.same.net.utils.d.h().f25649s ? com.mbridge.msdk.foundation.same.net.utils.d.h().f25618R : com.mbridge.msdk.foundation.same.net.utils.d.h().f25617Q;
            }
            eVar.a("url", strB);
            eVar.a("reason", str);
            cVar.a("2000112", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000112", cVar);
        } catch (Throwable th) {
            p0.b(f27605a, th.getMessage());
        }
    }
}
