package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private ycf HFI;
    private int JEb;
    private String JXf;
    private hjQ QgL;
    private String ZAy;
    private lw cMH;
    private int ed;
    private String par;
    private hjQ ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private List<hjQ> f18547pc = new ArrayList();
    private JSONObject qQ = new JSONObject();
    private volatile boolean CjQ = false;

    public boolean CjQ() {
        return this.CjQ;
    }

    public hjQ GEA() {
        return this.ys;
    }

    public hjQ HFI() {
        if (this.f18547pc.size() > 0) {
            return this.f18547pc.get(0);
        }
        return null;
    }

    public void JEb() {
        this.CjQ = false;
    }

    public int JXf() {
        return this.ed;
    }

    public ycf QgL() {
        return this.HFI;
    }

    public JSONObject TH() {
        try {
            JSONObject jSONObject = new JSONObject();
            lw lwVarQQ = qQ();
            if (lwVarQQ != null) {
                jSONObject.put("loop_config", lwVarQQ.par());
            }
            ycf ycfVarQgL = QgL();
            if (ycfVarQgL != null) {
                jSONObject.put("multi_ad_config", ycfVarQgL.uLe());
            }
            List<hjQ> list = this.f18547pc;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i7 = 0; i7 < this.f18547pc.size(); i7++) {
                    jSONArray.put(this.f18547pc.get(i7).Hfu());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("multi_ad_style", this.JEb);
            jSONObject.put("request_id", this.ZAy);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public JSONObject ZAy() {
        return this.qQ;
    }

    public String bzE() {
        return this.par;
    }

    public boolean cMH() {
        return this.JEb == 1;
    }

    public String ed() {
        hjQ hjqHFI = HFI();
        return hjqHFI != null ? hjqHFI.Ud() : "";
    }

    public hjQ par() {
        return this.QgL;
    }

    public List<hjQ> pc() {
        return this.f18547pc;
    }

    public lw qQ() {
        return this.cMH;
    }

    public boolean ys() {
        List<hjQ> list = this.f18547pc;
        return list != null && list.size() > 0;
    }

    public void JXf(String str) {
        this.par = str;
    }

    public void ZAy(JSONObject jSONObject) {
        this.qQ = jSONObject;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ed(String str) {
        this.JXf = str;
    }

    public void ZAy(hjQ hjq) {
        this.f18547pc.add(hjq);
        if (this.QgL == null) {
            this.QgL = hjq;
        }
    }

    public void ed(int i7) {
        this.JEb = i7;
    }

    public static ZAy ed(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            ZAy zAy = new ZAy();
            zAy.ZAy(lw.ZAy(jSONObject.optJSONObject("loop_config")));
            zAy.ed(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    hjQ hjqZAy = com.bytedance.sdk.openadsdk.core.ed.ZAy(jSONArrayOptJSONArray.optJSONObject(i7), null, null, zAy, i7);
                    if (hjqZAy != null) {
                        arrayList.add(hjqZAy);
                    }
                }
                zAy.ZAy(arrayList);
            }
            zAy.ZAy(jSONObject.optString("request_id", ""));
            String strOptString = jSONObject.optString("multi_ad_config");
            if (!TextUtils.isEmpty(strOptString)) {
                zAy.ZAy(ycf.ZAy(strOptString));
            }
            return zAy;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.ZAy("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public void ZAy(List<hjQ> list) {
        this.f18547pc = list;
        if (list.isEmpty()) {
            return;
        }
        this.QgL = list.get(0);
    }

    public static Map<String, hjQ> ZAy(ZAy zAy) {
        if (zAy == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (hjQ hjq : zAy.pc()) {
            if (!TextUtils.isEmpty(hjq.HhT())) {
                map.put(hjq.HhT(), hjq);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public void ZAy(lw lwVar) {
        this.cMH = lwVar;
    }

    public void ZAy(ycf ycfVar) {
        this.HFI = ycfVar;
    }

    public void ed(hjQ hjq) {
        this.ys = hjq;
    }
}
