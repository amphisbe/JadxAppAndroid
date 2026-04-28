package com.bytedance.sdk.openadsdk.core.par;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private double CjQ;
    private String HFI;
    private int JEb;
    JXf JXf;
    private String QgL;
    private int cMH;
    ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private String f18575pc;
    private String qQ;
    private String ys;
    final com.bytedance.sdk.openadsdk.core.model.pc ZAy = new com.bytedance.sdk.openadsdk.core.model.pc();
    private String par = "VAST_ACTION_BUTTON";

    private JSONArray GEA() {
        Set<cMH> setEd = this.ZAy.ed();
        if (setEd == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (cMH cmh : setEd) {
            if (cmh != null) {
                jSONArray.put(cmh.pc());
            }
        }
        return jSONArray;
    }

    public double CjQ() {
        return this.CjQ;
    }

    public String HFI() {
        return this.HFI;
    }

    public String JEb() {
        JXf jXf;
        String str = this.HFI;
        if (!TextUtils.isEmpty(this.QgL)) {
            String str2 = this.QgL;
            this.QgL = null;
            return str2;
        }
        String str3 = this.par;
        str3.getClass();
        if (str3.equals("VAST_ICON")) {
            ed edVar = this.ed;
            if (edVar != null && !TextUtils.isEmpty(edVar.CjQ)) {
                str = this.ed.CjQ;
            }
        } else if (str3.equals("VAST_END_CARD") && (jXf = this.JXf) != null && !TextUtils.isEmpty(jXf.CjQ)) {
            str = this.JXf.CjQ;
        }
        this.par = "VAST_ACTION_BUTTON";
        return str;
    }

    public JXf JXf() {
        return this.JXf;
    }

    public int QgL() {
        return this.cMH;
    }

    public Set<cMH> TH() {
        return this.ZAy.ed();
    }

    public pc ZAy() {
        return this.ZAy.ZAy();
    }

    public com.bytedance.sdk.openadsdk.core.model.pc bzE() {
        return this.ZAy;
    }

    public JSONObject cMH() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        pc pcVarZAy = this.ZAy.ZAy();
        if (pcVarZAy != null) {
            jSONObject.put("videoTrackers", pcVarZAy.ZAy());
        }
        ed edVar = this.ed;
        if (edVar != null) {
            jSONObject.put("vastIcon", edVar.ZAy());
        }
        JXf jXf = this.JXf;
        if (jXf != null) {
            jSONObject.put("endCard", jXf.ZAy());
        }
        jSONObject.put(CampaignEx.JSON_KEY_TITLE, this.f18575pc);
        jSONObject.put("description", this.ys);
        jSONObject.put("clickThroughUrl", this.HFI);
        jSONObject.put("videoUrl", this.qQ);
        jSONObject.put("videDuration", this.CjQ);
        jSONObject.put("videoWidth", this.JEb);
        jSONObject.put("videoHeight", this.cMH);
        jSONObject.put("viewabilityVendor", GEA());
        return jSONObject;
    }

    public ed ed() {
        return this.ed;
    }

    public int par() {
        return this.JEb;
    }

    public String pc() {
        return this.f18575pc;
    }

    public String qQ() {
        return this.qQ;
    }

    public String ys() {
        return this.ys;
    }

    public void HFI(String str) {
        this.QgL = str;
    }

    public void JXf(String str) {
        this.HFI = str;
    }

    public void ZAy(ed edVar) {
        if (edVar != null) {
            edVar.ZAy(this.qQ);
        }
        this.ed = edVar;
    }

    public void ed(String str) {
        this.ys = str;
    }

    public void pc(String str) {
        this.qQ = str;
    }

    public void ys(String str) {
        this.par = str;
    }

    public void ed(int i7) {
        this.cMH = i7;
    }

    public void ZAy(JXf jXf) {
        if (jXf != null) {
            jXf.ZAy(this.qQ);
        }
        this.JXf = jXf;
    }

    public void ZAy(String str) {
        this.f18575pc = str;
    }

    public void ZAy(double d9) {
        this.CjQ = d9;
    }

    public static ZAy ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ZAy zAy = new ZAy();
        pc pcVarZAy = zAy.ZAy.ZAy();
        if (pcVarZAy == null) {
            pcVarZAy = new pc();
            zAy.ZAy.ZAy(pcVarZAy);
        }
        pcVarZAy.ZAy(jSONObject.optJSONObject("videoTrackers"));
        zAy.ed = ed.ZAy(jSONObject.optJSONObject("vastIcon"));
        zAy.JXf = JXf.ed(jSONObject.optJSONObject("endCard"));
        zAy.f18575pc = jSONObject.optString(CampaignEx.JSON_KEY_TITLE);
        zAy.ys = jSONObject.optString("description");
        zAy.HFI = jSONObject.optString("clickThroughUrl");
        zAy.qQ = jSONObject.optString("videoUrl");
        zAy.CjQ = jSONObject.optDouble("videDuration");
        zAy.JEb = jSONObject.optInt("videoWidth");
        zAy.JEb = jSONObject.optInt("videoHeight");
        Set<cMH> setEd = zAy.ZAy.ed();
        if (setEd == null) {
            setEd = new HashSet<>();
            zAy.ZAy.ZAy(setEd);
        }
        setEd.addAll(cMH.ZAy(jSONObject.optJSONArray("viewabilityVendor")));
        return zAy;
    }

    public void ZAy(hjQ hjq) {
        this.ZAy.ZAy(hjq);
        ed edVar = this.ed;
        if (edVar != null) {
            edVar.ZAy(hjq);
        }
        JXf jXf = this.JXf;
        if (jXf != null) {
            jXf.ZAy(hjq);
        }
    }

    public void ZAy(int i7) {
        this.JEb = i7;
    }

    public void ZAy(Set<cMH> set) {
        this.ZAy.ed(set);
    }
}
