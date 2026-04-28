package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends uLe {
    public CjQ() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.LT_EQ);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        if (this.ZAy.ZAy(map) == null || (objZAy = this.ed.ZAy(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf.ZAy(r0, (Number) objZAy)).booleanValue());
    }
}
