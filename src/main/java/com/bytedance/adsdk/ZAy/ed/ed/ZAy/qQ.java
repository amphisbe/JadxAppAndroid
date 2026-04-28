package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    private final Object ZAy;

    public qQ(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.ZAy = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.ZAy = Boolean.FALSE;
        } else {
            if (!str.equalsIgnoreCase("null")) {
                throw new IllegalArgumentException();
            }
            this.ZAy = null;
        }
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        Object obj = this.ZAy;
        return obj != null ? obj.toString() : "NULL";
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.ZAy + "]";
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.CONSTANT;
    }
}
