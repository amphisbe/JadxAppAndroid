package com.bytedance.sdk.component.ZAy;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.ZAy.qQ;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy {
    protected CjQ JXf;
    protected Context ZAy;
    protected TH ed;
    qQ qQ;
    protected String ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected Handler f18153pc = new Handler(Looper.getMainLooper());
    protected volatile boolean HFI = false;
    private final Map<String, qQ> CjQ = new HashMap();

    public abstract Context ZAy(cMH cmh);

    public abstract String ZAy();

    public abstract void ZAy(String str);

    public void ed() {
        this.qQ.ZAy();
        Iterator<qQ> it = this.CjQ.values().iterator();
        while (it.hasNext()) {
            it.next().ZAy();
        }
        this.f18153pc.removeCallbacksAndMessages(null);
        this.HFI = true;
    }

    public abstract void ed(cMH cmh);

    public void invokeMethod(final String str) {
        if (this.HFI) {
            return;
        }
        this.f18153pc.post(new Runnable() { // from class: com.bytedance.sdk.component.ZAy.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                NJ njZAy;
                if (ZAy.this.HFI) {
                    return;
                }
                try {
                    njZAy = ZAy.this.ZAy(new JSONObject(str));
                } catch (Exception unused) {
                    njZAy = null;
                }
                if (!NJ.ZAy(njZAy)) {
                    ZAy.this.ZAy(njZAy);
                    return;
                }
                Objects.toString(njZAy);
                if (njZAy != null) {
                    ZAy.this.ed(ycf.ZAy(new YF(njZAy.ZAy, "Failed to parse invocation.")), njZAy);
                }
            }
        });
    }

    public void ZAy(String str, NJ nj) {
        ZAy(str);
    }

    public final void ZAy(NJ nj) {
        String strZAy;
        if (this.HFI || (strZAy = ZAy()) == null) {
            return;
        }
        qQ qQVarEd = ed(nj.qQ);
        if (qQVarEd == null) {
            nj.toString();
            if (this.ed != null) {
                ZAy();
            }
            ed(ycf.ZAy(new YF(-4, e.i(new StringBuilder("Namespace "), nj.qQ, " unknown."))), nj);
            return;
        }
        HFI hfi = new HFI();
        hfi.ed = strZAy;
        hfi.ZAy = this.ZAy;
        hfi.JXf = qQVarEd;
        try {
            qQ.ZAy ZAy = qQVarEd.ZAy(nj, hfi);
            if (ZAy == null) {
                nj.toString();
                if (this.ed != null) {
                    ZAy();
                }
                ed(ycf.ZAy(new YF(-2, "Function " + nj.f18150pc + " is not registered.")), nj);
                return;
            }
            if (ZAy.ZAy) {
                ed(ZAy.ed, nj);
            }
            if (this.ed != null) {
                ZAy();
            }
        } catch (Exception e2) {
            nj.toString();
            ed(ycf.ZAy(e2), nj);
        }
    }

    public final void ed(String str, NJ nj) {
        JSONObject jSONObject;
        if (this.HFI || TextUtils.isEmpty(nj.HFI)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            JEb.ZAy(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        ZAy(GEA.ZAy().ZAy("__msg_type", TextureRenderKeys.KEY_IS_CALLBACK).ZAy("__callback_id", nj.HFI).ZAy("__params", jSONObject).ed(), nj);
    }

    private qQ ed(String str) {
        if (!TextUtils.equals(str, this.ys) && !TextUtils.isEmpty(str)) {
            return this.CjQ.get(str);
        }
        return this.qQ;
    }

    public final void ZAy(cMH cmh, nZD nzd) {
        this.ZAy = ZAy(cmh);
        this.JXf = cmh.f18155pc;
        this.ed = cmh.JEb;
        this.qQ = new qQ(cmh, this, nzd);
        this.ys = cmh.par;
        ed(cmh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NJ ZAy(JSONObject jSONObject) {
        String strOptString;
        if (this.HFI) {
            return null;
        }
        String strOptString2 = jSONObject.optString("__callback_id");
        String strOptString3 = jSONObject.optString("func");
        if (ZAy() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String strValueOf = "";
            try {
                Object objOpt = jSONObject.opt(MetricsSQLiteCacheKt.METRICS_PARAMS);
                if (objOpt == null) {
                    strOptString = strValueOf;
                } else if (objOpt instanceof JSONObject) {
                    strOptString = String.valueOf((JSONObject) objOpt);
                } else {
                    if (objOpt instanceof String) {
                        strValueOf = (String) objOpt;
                    } else {
                        strValueOf = String.valueOf(objOpt);
                    }
                    strOptString = strValueOf;
                }
            } catch (Throwable unused) {
                strOptString = jSONObject.optString(MetricsSQLiteCacheKt.METRICS_PARAMS);
            }
            String string2 = jSONObject.getString("JSSDK");
            String strOptString4 = jSONObject.optString("namespace");
            return NJ.ZAy().ZAy(string2).ed(string).JXf(strOptString3).pc(strOptString).ys(strOptString2).HFI(strOptString4).qQ(jSONObject.optString("__iframe_url")).ZAy();
        } catch (JSONException unused2) {
            return NJ.ZAy(strOptString2, -1);
        }
    }
}
