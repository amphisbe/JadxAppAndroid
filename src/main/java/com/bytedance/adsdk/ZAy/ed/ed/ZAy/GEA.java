package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GEA implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    private Number ZAy;

    public GEA(String str) {
        if (str.indexOf(46) < 0) {
            try {
                this.ZAy = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                this.ZAy = Long.valueOf(str);
            }
        } else {
            Float fValueOf = Float.valueOf(str);
            this.ZAy = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.ZAy = Double.valueOf(str);
            }
        }
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        return this.ZAy.toString();
    }

    public String toString() {
        return ed();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.NUMBER;
    }
}
