package com.bytedance.adsdk.ZAy;

import com.bytedance.adsdk.ugeno.JXf.ZAy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements com.bytedance.adsdk.ugeno.JXf.ZAy {

    public static class ZAy implements ZAy.InterfaceC0057ZAy {
        private com.bytedance.adsdk.ZAy.ed.ZAy ZAy;
        private String ed;

        private ZAy(String str) {
            this.ed = str;
            this.ZAy = com.bytedance.adsdk.ZAy.ed.ZAy.ZAy(str);
        }

        public static ZAy ZAy(String str) {
            return new ZAy(str);
        }

        @Override // com.bytedance.adsdk.ugeno.JXf.ZAy.InterfaceC0057ZAy
        public Object ZAy(JSONObject jSONObject) {
            com.bytedance.adsdk.ZAy.ed.ZAy zAy = this.ZAy;
            if (zAy == null) {
                return this.ed;
            }
            Object objZAy = zAy.ZAy(jSONObject);
            return objZAy instanceof String ? objZAy : objZAy instanceof com.bytedance.adsdk.ZAy.ed.ZAy.ZAy ? String.valueOf(par.ZAy((com.bytedance.adsdk.ZAy.ed.ZAy.ZAy) objZAy)) : String.valueOf(objZAy);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.JXf.ZAy
    public ZAy.InterfaceC0057ZAy ZAy(String str) {
        return ZAy.ZAy(str);
    }
}
