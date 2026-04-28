package com.bytedance.sdk.component.adexpress.dynamic.pc;

import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private float CjQ;
    private float HFI;
    private ys JEb;
    private float JXf;
    private List<List<CjQ>> QgL;
    private String TH;
    private String ZAy;
    private boolean bzE;
    private List<CjQ> cMH;
    private float ed;
    private CjQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18211pc;
    private float qQ;
    private float ys;
    private Map<String, String> GEA = new HashMap();
    private Map<Integer, String> NJ = new HashMap();

    public float CjQ() {
        return this.HFI;
    }

    public float GEA() {
        HFI hfiYs = this.JEb.ys();
        return (hfiYs.QgL() * 2.0f) + hfiYs.NJ() + hfiYs.GEA() + TH();
    }

    public float HFI() {
        return this.ed;
    }

    public float JEb() {
        return this.qQ;
    }

    public String JXf() {
        return this.ZAy;
    }

    public float NJ() {
        HFI hfiYs = this.JEb.ys();
        return (hfiYs.QgL() * 2.0f) + hfiYs.bzE() + hfiYs.uLe() + bzE();
    }

    public CjQ QgL() {
        return this.par;
    }

    public int TH() {
        HFI hfiYs = this.JEb.ys();
        return hfiYs.uk() + hfiYs.RW();
    }

    public Map<String, String> VN() {
        return this.GEA;
    }

    public boolean YF() {
        List<CjQ> list = this.cMH;
        return list == null || list.size() <= 0;
    }

    public String ZAy() {
        return this.TH;
    }

    public boolean blP() {
        return this.bzE;
    }

    public int bzE() {
        HFI hfiYs = this.JEb.ys();
        return hfiYs.yZ() + hfiYs.Zv();
    }

    public ys cMH() {
        return this.JEb;
    }

    public Map<Integer, String> ed() {
        return this.NJ;
    }

    public String hjQ() {
        return this.JEb.ys().hjQ();
    }

    public boolean lw() {
        return TextUtils.equals(this.JEb.ys().Ztl(), "flex");
    }

    public void nZD() {
        List<List<CjQ>> list = this.QgL;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<CjQ> list2 : this.QgL) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.QgL = arrayList;
    }

    public List<CjQ> par() {
        return this.cMH;
    }

    public float pc() {
        return this.f18211pc;
    }

    public float qQ() {
        return this.JXf;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.ZAy + "', x=" + this.ed + ", y=" + this.JXf + ", width=" + this.HFI + ", height=" + this.qQ + ", remainWidth=" + this.CjQ + ", rootBrick=" + this.JEb + ", childrenBrickUnits=" + this.cMH + '}';
    }

    public List<List<CjQ>> uLe() {
        return this.QgL;
    }

    public boolean ycf() {
        return this.JEb.ys().TGa() < 0 || this.JEb.ys().igG() < 0 || this.JEb.ys().Gse() < 0 || this.JEb.ys().Yh() < 0;
    }

    public float ys() {
        return this.ys;
    }

    public void HFI(float f5) {
        this.qQ = f5;
    }

    public void JXf(float f5) {
        this.ed = f5;
    }

    public void ZAy(String str) {
        this.TH = str;
    }

    public void ed(String str) {
        this.ZAy = str;
    }

    public void pc(float f5) {
        this.JXf = f5;
    }

    public void qQ(float f5) {
        this.CjQ = f5;
    }

    public void ys(float f5) {
        this.HFI = f5;
    }

    public void JXf(String str) {
        this.JEb.ys().HFI(str);
    }

    public void ZAy(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    this.NJ.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void ed(float f5) {
        this.ys = f5;
    }

    public void ed(List<List<CjQ>> list) {
        this.QgL = list;
    }

    public void ZAy(float f5) {
        this.f18211pc = f5;
    }

    public void ZAy(ys ysVar) {
        this.JEb = ysVar;
    }

    public void ZAy(List<CjQ> list) {
        this.cMH = list;
    }

    public void ZAy(CjQ cjQ) {
        this.par = cjQ;
    }

    public void ZAy(boolean z3) {
        this.bzE = z3;
    }

    public void ZAy(String str, String str2) {
        this.GEA.put(str, str2);
    }

    public String ZAy(int i7) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.JEb.ed());
        sb2.append(":");
        sb2.append(this.ZAy);
        if (this.JEb.ys() != null) {
            sb2.append(":");
            sb2.append(this.JEb.ys().gK());
        }
        sb2.append(":");
        sb2.append(i7);
        return sb2.toString();
    }
}
