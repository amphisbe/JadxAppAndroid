package com.bytedance.sdk.openadsdk.ycf.ed;

import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    private final float JXf;
    private final int ZAy;
    private final int ed;

    public ZAy(int i7, int i9, float f5) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = f5;
    }

    public static JSONObject ZAy(ZAy zAy) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", zAy.ZAy);
        jSONObject.put("height", zAy.ed);
        jSONObject.put(TextureRenderKeys.KEY_IS_ALPHA, zAy.JXf);
        return jSONObject;
    }
}
