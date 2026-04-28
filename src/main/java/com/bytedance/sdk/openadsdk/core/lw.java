package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.hjQ;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface lw<T> {

    public interface ZAy {
        void ZAy(int i7, String str);

        void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf);
    }

    public interface ed {
        void ZAy(int i7, String str);

        void ZAy(hjQ.ed edVar);
    }

    com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ZAy();

    com.bytedance.sdk.openadsdk.pc.ys ZAy(JSONObject jSONObject, String str, boolean z3);

    JSONObject ZAy(JSONObject jSONObject);

    void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, int i7, VN vn);

    void ZAy(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.Vgq vgq, int i7, ZAy zAy);

    void ZAy(String str);

    void ZAy(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3);

    void ZAy(JSONObject jSONObject, ed edVar);

    void ZAy(JSONObject jSONObject, String str);

    com.bytedance.sdk.openadsdk.pc.ys ed(JSONObject jSONObject);
}
