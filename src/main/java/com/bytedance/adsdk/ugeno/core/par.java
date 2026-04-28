package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par {
    private JSONObject JXf;
    private Context ZAy;
    private JSONObject ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Map<String, Object> f17231pc;

    public void ZAy(Context context) {
        this.ZAy = context;
    }

    public void ed(JSONObject jSONObject) {
        this.JXf = jSONObject;
    }

    public void ZAy(JSONObject jSONObject) {
        this.ed = jSONObject;
    }

    public Map<String, Object> ed() {
        return this.f17231pc;
    }

    public JSONObject ZAy() {
        return this.JXf;
    }

    public void ZAy(Map<String, Object> map) {
        this.f17231pc = map;
    }
}
