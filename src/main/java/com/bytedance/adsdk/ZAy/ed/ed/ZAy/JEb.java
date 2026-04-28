package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends uLe {
    public JEb() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.LT);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        Object objZAy2 = this.ZAy.ZAy(map);
        if (objZAy2 == null || (objZAy = this.ed.ZAy(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.ZAy.ed.ys.ZAy.pc.ZAy(objZAy2, (Number) objZAy);
    }
}
