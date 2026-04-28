package com.bytedance.sdk.openadsdk.pc;

import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy implements com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ed {
    private static final Set<String> cMH = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> par = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.1
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put("errorCode", GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE);
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };
    private int CjQ;
    private String GEA;
    private final String HFI;
    private int JEb;
    private boolean JXf;
    private String NJ;
    private final AtomicBoolean QgL;
    private JSONObject TH;
    private com.bytedance.sdk.openadsdk.pc.ed.ZAy VN;
    private String YF;
    public final String ZAy;
    private String blP;
    private String bzE;
    protected final JSONObject ed;
    private int hjQ;
    private String lw;
    private String nZD;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f18652pc;
    private int qQ;
    private String uLe;
    private String ycf;
    private long ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pc.ZAy$ZAy, reason: collision with other inner class name */
    public static final class C0147ZAy {
        private String CjQ;
        private com.bytedance.sdk.openadsdk.pc.ed.ZAy GEA;
        private String HFI;
        private String JEb;
        private String JXf;
        private final long NJ;
        private final int QgL;
        private String TH;
        private String VN;
        private int YF;
        public int ZAy;
        private boolean blP;
        private com.bytedance.sdk.openadsdk.pc.ed.ed bzE;
        private JSONObject cMH;
        private String ed;
        private String par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18653pc;
        private String qQ;
        private int uLe;
        private String ys;

        public C0147ZAy(long j, hjQ hjq) {
            this.uLe = -1;
            this.YF = -1;
            this.ZAy = -1;
            if (hjq != null) {
                this.blP = Ztl.ed(hjq);
                this.uLe = hjq.qld();
                this.YF = hjq.iXK();
                this.ZAy = hjq.GZ();
            }
            this.NJ = j;
            this.QgL = com.bytedance.sdk.component.utils.YF.JXf(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        }

        public C0147ZAy CjQ(String str) {
            this.VN = str;
            return this;
        }

        public C0147ZAy HFI(String str) {
            this.JEb = str;
            return this;
        }

        public C0147ZAy JXf(String str) {
            this.f18653pc = str;
            return this;
        }

        public C0147ZAy ed(String str) {
            this.JXf = str;
            return this;
        }

        public C0147ZAy pc(String str) {
            this.ys = str;
            return this;
        }

        public C0147ZAy qQ(String str) {
            this.qQ = str;
            return this;
        }

        public C0147ZAy ys(String str) {
            this.CjQ = str;
            return this;
        }

        public C0147ZAy ZAy(String str) {
            this.TH = str;
            return this;
        }

        public C0147ZAy ZAy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.cMH = jSONObject;
            return this;
        }

        public void ZAy(com.bytedance.sdk.openadsdk.pc.ed.ZAy zAy) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy(this.f18653pc, this.VN, this.qQ, this.JXf);
            this.GEA = zAy;
            final ZAy zAy2 = new ZAy(this);
            try {
                com.bytedance.sdk.openadsdk.pc.ed.ed edVar = this.bzE;
                if (edVar != null) {
                    edVar.ZAy(zAy2.ed, this.NJ);
                } else {
                    new com.bytedance.sdk.openadsdk.pc.ed.JXf().ZAy(zAy2.ed, this.NJ);
                }
            } catch (Throwable unused) {
            }
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                Dvk.JXf(new com.bytedance.sdk.component.CjQ.CjQ("dispatchEvent") { // from class: com.bytedance.sdk.openadsdk.pc.ZAy.ZAy.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(zAy2);
                    }
                });
            } else {
                com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy(zAy2);
            }
        }
    }

    public ZAy(String str, JSONObject jSONObject) {
        this.HFI = "adiff";
        this.QgL = new AtomicBoolean(false);
        this.TH = new JSONObject();
        this.ZAy = str;
        this.ed = jSONObject;
    }

    private void HFI() {
        JSONObject jSONObject = this.TH;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            String strOptString2 = this.TH.optString("category");
            String strOptString3 = this.TH.optString("log_extra");
            if (ZAy(this.uLe, this.NJ, this.lw)) {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "0")) {
                    return;
                }
                if (!TextUtils.isEmpty(strOptString2) && !ed(strOptString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, "0")) && (TextUtils.isEmpty(this.uLe) || TextUtils.equals(this.uLe, "0"))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.NJ) || !ed(this.NJ)) && (TextUtils.isEmpty(strOptString2) || !ed(strOptString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.lw) && TextUtils.isEmpty(strOptString3)) {
                    return;
                }
            }
        } else if (!ZAy(this.uLe, this.NJ, this.lw)) {
            return;
        }
        this.f18652pc = com.bytedance.sdk.openadsdk.pc.ZAy.pc.ZAy.incrementAndGet();
    }

    private boolean ZAy(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0") || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.getClass();
        switch (str2) {
        }
        return false;
    }

    private boolean ed(String str) {
        str.getClass();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    private void qQ() throws JSONException {
        this.ed.putOpt("app_log_url", this.ycf);
        this.ed.putOpt(ITTVideoEngineEventSource.KEY_TAG, this.bzE);
        this.ed.putOpt("label", this.GEA);
        this.ed.putOpt("category", this.NJ);
        if (!TextUtils.isEmpty(this.uLe)) {
            try {
                this.ed.putOpt(AppMeasurementSdk.ConditionalUserProperty.VALUE, Long.valueOf(Long.parseLong(this.uLe)));
            } catch (NumberFormatException unused) {
                this.ed.putOpt(AppMeasurementSdk.ConditionalUserProperty.VALUE, 0L);
            }
        }
        if (!TextUtils.isEmpty(this.blP)) {
            try {
                this.ed.putOpt("ext_value", Long.valueOf(Long.parseLong(this.blP)));
            } catch (Exception unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.lw)) {
            this.ed.putOpt("log_extra", this.lw);
        }
        if (!TextUtils.isEmpty(this.nZD)) {
            try {
                this.ed.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.nZD)));
            } catch (NumberFormatException unused3) {
            }
        }
        ZAy(this.ed, this.GEA);
        try {
            this.ed.putOpt("nt", Integer.valueOf(this.hjQ));
        } catch (Exception unused4) {
        }
        Iterator<String> itKeys = this.TH.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.ed.putOpt(next, this.TH.opt(next));
        }
    }

    public JSONObject JXf() {
        if (this.QgL.get()) {
            return this.ed;
        }
        try {
            qQ();
            if (this.ed.has("ad_extra_data")) {
                Object objOpt = this.ed.opt("ad_extra_data");
                if (objOpt != null) {
                    try {
                        if (objOpt instanceof JSONObject) {
                            this.ed.put("ad_extra_data", ZAy((JSONObject) objOpt).toString());
                        } else if (objOpt instanceof String) {
                            this.ed.put("ad_extra_data", ZAy(new JSONObject((String) objOpt)).toString());
                        }
                    } catch (JSONException e2) {
                        VN.JXf("AdEvent", "json error", e2.getMessage());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.ZAy);
                    if (this.JXf) {
                        jSONObject.put("interaction_method", this.qQ);
                        jSONObject.put("real_interaction_method", this.CjQ);
                        jSONObject.put("image_mode", this.JEb);
                    }
                    this.ed.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e10) {
                    VN.JXf("AdEvent", "json error", e10.getMessage());
                }
            }
            this.QgL.set(true);
        } catch (Throwable unused) {
        }
        return this.ed;
    }

    public String pc() {
        return this.ZAy;
    }

    public boolean ys() {
        Set<String> setPar;
        if (this.ed == null || (setPar = com.bytedance.sdk.openadsdk.core.uLe.pc().par()) == null) {
            return false;
        }
        String strOptString = this.ed.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return setPar.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.GEA)) {
            return false;
        }
        return setPar.contains(this.GEA);
    }

    private void ed(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : par.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object objOpt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(par.get(str), objOpt);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private JSONObject ZAy(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.ZAy);
            }
            if (this.JXf) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.qQ);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.CjQ);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.JEb);
                }
            }
            if (com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("replace_log_extra_key", false)) {
                ed(jSONObject);
            }
            jSONObject.put("pangle_client_unique_id", "pangle-" + this.ZAy + "-" + System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            VN.JXf("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    public ZAy(C0147ZAy c0147ZAy) {
        this.HFI = "adiff";
        this.QgL = new AtomicBoolean(false);
        this.TH = new JSONObject();
        if (!TextUtils.isEmpty(c0147ZAy.ed)) {
            this.ZAy = c0147ZAy.ed;
        } else {
            this.ZAy = zJF.ZAy();
        }
        this.VN = c0147ZAy.GEA;
        this.lw = c0147ZAy.HFI;
        this.bzE = c0147ZAy.JXf;
        this.GEA = c0147ZAy.f18653pc;
        if (!TextUtils.isEmpty(c0147ZAy.ys)) {
            this.NJ = c0147ZAy.ys;
        } else {
            this.NJ = "app_union";
        }
        this.nZD = c0147ZAy.par;
        this.uLe = c0147ZAy.CjQ;
        this.blP = c0147ZAy.JEb;
        this.YF = c0147ZAy.qQ;
        this.hjQ = c0147ZAy.QgL;
        this.ycf = c0147ZAy.TH;
        this.TH = c0147ZAy.cMH = c0147ZAy.cMH != null ? c0147ZAy.cMH : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.ed = jSONObject;
        if (!TextUtils.isEmpty(c0147ZAy.TH)) {
            try {
                jSONObject.put("app_log_url", c0147ZAy.TH);
            } catch (JSONException e2) {
                VN.JXf("AdEvent", e2.getMessage());
            }
        }
        this.qQ = c0147ZAy.uLe;
        this.CjQ = c0147ZAy.YF;
        this.JEb = c0147ZAy.ZAy;
        this.JXf = c0147ZAy.blP;
        this.ys = System.currentTimeMillis();
        HFI();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ed
    public long ed() {
        return this.f18652pc;
    }

    public JSONObject ZAy(boolean z3) {
        JSONObject jSONObjectJXf = JXf();
        try {
            if (z3) {
                JSONObject jSONObject = new JSONObject(jSONObjectJXf.toString());
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MetricsSQLiteCacheKt.METRICS_PARAMS);
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.remove("app_log_url");
                }
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObjectJXf.toString());
            jSONObject2.remove("app_log_url");
            return jSONObject2;
        } catch (JSONException e2) {
            VN.JXf("AdEvent", e2.getMessage());
            return jSONObjectJXf;
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ed
    public JSONObject ZAy(String str) {
        return JXf();
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ed
    public long ZAy() {
        return this.ys;
    }

    private static void ZAy(JSONObject jSONObject, String str) {
        try {
            Set<String> set = cMH;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            VN.JXf("AdEvent", th);
        }
    }
}
