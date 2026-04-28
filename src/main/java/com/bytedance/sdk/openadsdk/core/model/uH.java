package com.bytedance.sdk.openadsdk.core.model;

import android.content.Intent;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uH {
    private int CjQ;
    private String HFI;
    private String JEb;
    private int JXf;
    private String ZAy;
    private String cMH;
    private String ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18560pc;
    private String qQ;
    private String ys;

    public boolean CjQ() {
        return this.par == 1;
    }

    public void HFI(String str) {
        this.ZAy = str;
    }

    public String JEb() {
        return this.JXf == 2 ? this.ed : this.ZAy;
    }

    public String JXf() {
        return this.JEb;
    }

    public String ZAy() {
        return this.qQ;
    }

    public JSONObject cMH() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.ZAy)) {
                jSONObject.put("market_dpl", this.ZAy);
            }
            if (!TextUtils.isEmpty(this.ed)) {
                jSONObject.put("market_dpl_auto", this.ed);
            }
            if (!TextUtils.isEmpty(this.ys)) {
                jSONObject.put("market_pkg", this.ys);
            }
            if (!TextUtils.isEmpty(this.qQ)) {
                jSONObject.put("app_pkg", this.qQ);
            }
            if (!TextUtils.isEmpty(this.HFI)) {
                jSONObject.put("regex", this.HFI);
            }
            jSONObject.put("exec_type", this.JXf);
            jSONObject.put("oem_vendor_type", this.f18560pc);
            jSONObject.put("overlay", this.CjQ);
            jSONObject.put("gp_card", this.par);
            if (!TextUtils.isEmpty(this.JEb)) {
                jSONObject.put("caller_id", this.JEb);
            }
            if (!TextUtils.isEmpty(this.cMH)) {
                jSONObject.put("ext_map", this.cMH);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("OemModel", th.getMessage());
            return null;
        }
    }

    public int ed() {
        return this.CjQ;
    }

    public String pc() {
        return this.ys;
    }

    public void qQ(String str) {
        this.ed = str;
    }

    public String ys() {
        return this.HFI;
    }

    public int HFI() {
        return this.f18560pc;
    }

    public void JXf(String str) {
        this.cMH = str;
    }

    public void ZAy(String str) {
        this.qQ = str;
    }

    public void ed(int i7) {
        this.CjQ = i7;
    }

    public void pc(String str) {
        this.ys = str;
    }

    public boolean qQ() {
        return this.f18560pc == 1;
    }

    public void ys(String str) {
        this.HFI = str;
    }

    public void JXf(int i7) {
        this.JXf = i7;
    }

    public void ZAy(int i7) {
        this.par = i7;
    }

    public void ed(String str) {
        this.JEb = str;
    }

    public void pc(int i7) {
        this.f18560pc = i7;
    }

    public static uH ZAy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        uH uHVar = new uH();
        try {
            uHVar.HFI(jSONObject.optString("market_dpl", ""));
            uHVar.qQ(jSONObject.optString("market_dpl_auto", ""));
            uHVar.JXf(jSONObject.optInt("exec_type", 0));
            uHVar.pc(jSONObject.optInt("oem_vendor_type", 0));
            uHVar.pc(jSONObject.optString("market_pkg", ""));
            uHVar.ys(jSONObject.optString("regex", ""));
            uHVar.ed(jSONObject.optInt("overlay", 1));
            uHVar.ed(jSONObject.optString("caller_id", ""));
            uHVar.JXf(jSONObject.optString("ext_map", null));
            uHVar.ZAy(jSONObject.optInt("gp_card", 0));
            uHVar.ZAy(jSONObject.optString("app_pkg", ""));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf("OemModel", th.getMessage());
        }
        return uHVar;
    }

    public void ZAy(Intent intent) {
        if (TextUtils.isEmpty(this.cMH)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.cMH);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    intent.putExtra(next, (String) obj);
                } else if (obj instanceof Integer) {
                    intent.putExtra(next, (Integer) obj);
                } else if (obj instanceof Boolean) {
                    intent.putExtra(next, (Boolean) obj);
                } else if (obj instanceof Long) {
                    intent.putExtra(next, (Long) obj);
                } else if (obj instanceof Double) {
                    intent.putExtra(next, (Double) obj);
                } else if (obj instanceof Float) {
                    intent.putExtra(next, (Float) obj);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
