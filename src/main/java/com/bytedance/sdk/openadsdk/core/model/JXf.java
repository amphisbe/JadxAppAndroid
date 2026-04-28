package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public String HFI;
    public int JXf = 1;
    public String ZAy;
    public int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public ArrayList<Integer> f18535pc;
    public int qQ;
    public AdSlot ys;

    public int JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public int ed() {
        return this.ed;
    }

    public AdSlot pc() {
        return this.ys;
    }

    public ArrayList<Integer> ys() {
        return this.f18535pc;
    }

    public void JXf(int i7) {
        this.qQ = i7;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(int i7) {
        this.JXf = i7;
    }

    public void ZAy(int i7) {
        this.ed = i7;
    }

    public void ed(String str) {
        this.HFI = str;
    }

    public void ZAy(AdSlot adSlot) {
        this.ys = adSlot;
    }

    public void ZAy(ArrayList<Integer> arrayList) {
        this.f18535pc = arrayList;
    }

    public static void ZAy(JXf jXf) {
        int iEd;
        if (jXf == null || jXf.pc() == null || (iEd = jXf.ed()) >= 0 || iEd == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy();
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.model.JXf.1
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IPortraitService.FROM, JXf.this.JXf());
                jSONObject.put("err_code", JXf.this.ed());
                jSONObject.put("err_msg", JXf.this.HFI);
                jSONObject.put("ext_from", JXf.this.qQ);
                jSONObject.put("server_res_str", JXf.this.ZAy());
                if (JXf.this.ys() != null && JXf.this.ys().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) JXf.this.ys()).toString());
                }
                return com.bytedance.sdk.openadsdk.GEA.ZAy.pc.ed().ZAy("rd_client_custom_error").ZAy(JXf.this.pc().getDurationSlotType()).ed(jSONObject.toString());
            }
        });
    }
}
