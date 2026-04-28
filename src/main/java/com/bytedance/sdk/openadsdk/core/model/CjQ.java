package com.bytedance.sdk.openadsdk.core.model;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private int HFI;
    private List<Integer> JXf;
    private int ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18533pc;
    private int qQ;
    private List<String> ys;

    public int HFI() {
        return this.f18533pc;
    }

    public int JXf() {
        return this.ZAy;
    }

    public void ZAy(int i7) {
        this.HFI = i7;
    }

    public void ed(int i7) {
        this.qQ = i7;
    }

    public int pc() {
        return this.ed;
    }

    public JSONObject qQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.ZAy);
            jSONObject.put("interceptor_y", this.ed);
            if (this.JXf != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Integer> it = this.JXf.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.f18533pc);
            if (this.ys != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.ys.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.HFI);
            jSONObject.put("boc_index", this.qQ);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
        return jSONObject;
    }

    public List<Integer> ys() {
        return this.JXf;
    }

    public void JXf(int i7) {
        this.ZAy = i7;
    }

    public int ZAy() {
        int i7 = this.qQ;
        if (i7 >= 2) {
            return i7;
        }
        return 0;
    }

    public List<String> ed() {
        return this.ys;
    }

    public void pc(int i7) {
        this.ed = i7;
    }

    public void ys(int i7) {
        this.f18533pc = i7;
    }

    public void ZAy(List<String> list) {
        this.ys = list;
    }

    public void ed(List<Integer> list) {
        this.JXf = list;
    }
}
