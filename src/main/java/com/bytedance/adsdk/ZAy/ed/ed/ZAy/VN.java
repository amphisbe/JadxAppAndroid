package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import com.mbridge.msdk.video.bt.component.e;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class VN implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    private final String ZAy;

    public VN(String str) {
        this.ZAy = str;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        return e.i(new StringBuilder("'"), this.ZAy, "'");
    }

    public String toString() {
        return ed();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.HFI.STRING;
    }
}
