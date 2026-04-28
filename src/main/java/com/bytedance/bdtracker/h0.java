package com.bytedance.bdtracker;

import com.bytedance.applog.Level;
import com.bytedance.applog.game.GameReportHelper;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends c0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f17582g = {60000, 60000, 60000, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 180000, 180000, 360000, 360000, 540000, 540000};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long[] f17583h = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long[] f17584i = {10000, 10000, 20000, 20000, 60000, 60000, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 180000, 180000, 360000, 360000, 540000, 540000};

    public class a implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f17585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f17586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f17587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f17588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f17589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f17590f;

        public a(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f17585a = str;
            this.f17586b = str2;
            this.f17587c = str3;
            this.f17588d = str4;
            this.f17589e = str5;
            this.f17590f = str6;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", h0.this.f17428f.f17470m);
                jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID, this.f17585a);
                jSONObject.put("installId", this.f17586b);
                jSONObject.put("ssid", this.f17587c);
                jSONObject.put("bdDid", this.f17588d);
                jSONObject.put("uuid", this.f17589e);
                jSONObject.put("uuidType", this.f17590f);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public h0(e0 e0Var) {
        super(e0Var, e0Var.f17529i.f17926d.optLong("register_time", 0L));
    }

    public synchronized boolean a(JSONObject jSONObject) {
        this.f17427e.f17524d.f17455D.debug(1, "Start do register work", new Object[0]);
        String strOptString = jSONObject.optString("user_unique_id");
        String strOptString2 = jSONObject.optString("user_unique_id_type");
        e0 e0Var = this.f17427e;
        s1 s1Var = e0Var.f17529i;
        q1 q1Var = e0Var.f17525e;
        q1Var.f17881c.getPreInstallCallback();
        Map<String, Object> commonHeader = q1Var.f17881c.getCommonHeader();
        jSONObject.put("req_id", w4.f18047a.b(new Object[0]));
        if (q1Var.j()) {
            try {
                boolean z3 = g5.f17580a.b(this.f17428f.f17471n).f17620c;
                this.f17427e.f17524d.f17455D.debug(1, "Oaid maySupport: {}", Boolean.valueOf(z3));
                jSONObject.put("oaid_may_support", z3);
            } catch (Throwable th) {
                this.f17427e.f17524d.f17455D.error(1, "Check oaid maySupport failed.", th, new Object[0]);
            }
        }
        if (commonHeader != null) {
            for (Map.Entry<String, Object> entry : commonHeader.entrySet()) {
                if (entry.getValue() != null) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        }
        JSONObject jSONObjectB = b(jSONObject);
        if (jSONObjectB == null) {
            this.f17427e.f17524d.f17455D.debug(1, "Register finished", new Object[0]);
            return false;
        }
        String strOptString3 = jSONObjectB.optString("device_id", "");
        String strOptString4 = jSONObjectB.optString("install_id", "");
        String strOptString5 = jSONObjectB.optString("ssid", "");
        String strOptString6 = jSONObjectB.optString("bd_did", "");
        String strOptString7 = jSONObjectB.optString("cd", "");
        if (l0.b.d(strOptString5)) {
            this.f17427e.c().a(strOptString, strOptString5);
        }
        boolean zA = s1Var.a(jSONObjectB, strOptString, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7);
        if (zA) {
            e0 e0Var2 = this.f17427e;
            e0Var2.a(e0Var2.f17531m);
            if (this.f17427e.f17525e.f17881c.isReportOaidEnable()) {
                this.f17427e.a();
            }
            LogUtils.sendJsonFetcher("device_register_end", new a(strOptString3, strOptString4, strOptString5, strOptString6, strOptString, strOptString2));
        }
        return zA;
    }

    public JSONObject b(JSONObject jSONObject) {
        this.f17427e.f17524d.f17455D.debug(1, "Start to invokeRegister", new Object[0]);
        try {
            if (jSONObject.opt("oaid") instanceof String) {
                jSONObject.remove("oaid");
                s1 s1Var = this.f17427e.f17529i;
                if (s1Var != null && s1Var.e() != null) {
                    Object objOpt = this.f17427e.f17529i.e().opt("oaid");
                    if (objOpt instanceof JSONObject) {
                        jSONObject.put("oaid", objOpt);
                    }
                }
            }
            JSONObject jSONObjectB = o3.b(jSONObject);
            return this.f17428f.k.a(this.f17428f.j.a(jSONObject, this.f17427e.e().getRegisterUri(), true, Level.L1), jSONObjectB);
        } catch (Throwable th) {
            this.f17427e.f17524d.f17455D.error(1, "Request to register server failed.", th, new Object[0]);
            return null;
        }
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean c() {
        JSONObject jSONObject = new JSONObject();
        l0.b.a(jSONObject, this.f17427e.f17529i.e());
        return a(jSONObject);
    }

    @Override // com.bytedance.bdtracker.c0
    public String d() {
        return GameReportHelper.REGISTER;
    }

    @Override // com.bytedance.bdtracker.c0
    public long[] e() {
        int iH = this.f17427e.f17529i.h();
        if (iH == 0) {
            return f17584i;
        }
        if (iH != 1) {
            if (iH == 2) {
                return f17582g;
            }
            this.f17427e.f17524d.f17455D.error(1, "Unknown register state", new Object[0]);
        }
        return f17583h;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public long g() {
        return this.f17427e.f17532n.f17646i ? 21600000L : 43200000L;
    }

    public JSONObject c(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectB = o3.b(jSONObject);
            return this.f17428f.k.b(this.f17427e.e().getReportOaidUri(), jSONObjectB);
        } catch (Throwable th) {
            this.f17427e.f17524d.f17455D.error(1, "Report oaid failed.", th, new Object[0]);
            return null;
        }
    }
}
