package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class par extends uLe {
    public par() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.MINUS);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        Object objZAy2 = this.ZAy.ZAy(map);
        if (objZAy2 == null || (objZAy = this.ed.ZAy(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.ZAy.ed.ys.ZAy.ys.ZAy((Number) objZAy2, (Number) objZAy);
    }
}
