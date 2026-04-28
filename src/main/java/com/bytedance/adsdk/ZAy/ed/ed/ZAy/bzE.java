package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends uLe {
    public bzE() {
        super(com.bytedance.adsdk.ZAy.ed.pc.JXf.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        Object objZAy = this.ZAy.ZAy(map);
        Object objZAy2 = this.ed.ZAy(map);
        return (objZAy == null && objZAy2 == null) ? Boolean.FALSE : (objZAy != null || objZAy2 == null) ? (objZAy == null || objZAy2 != null) ? ((objZAy instanceof Number) && (objZAy2 instanceof Number)) ? Boolean.valueOf(!com.bytedance.adsdk.ZAy.ed.ys.ZAy.ed.ZAy((Number) objZAy, (Number) objZAy2)) : Boolean.valueOf(!objZAy.equals(objZAy2)) : Boolean.TRUE : Boolean.TRUE;
    }
}
