package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends uLe {
    public HFI() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.GT);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy;
        Object objZAy2 = this.ZAy.ZAy(map);
        if (objZAy2 == null || (objZAy = this.ed.ZAy(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.ZAy.ed.ys.ZAy.JXf.ZAy(objZAy2, (Number) objZAy);
    }
}
