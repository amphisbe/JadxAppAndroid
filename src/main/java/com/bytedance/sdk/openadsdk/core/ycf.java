package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ycf implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene ZAy;

    public ycf(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.ZAy = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i7) {
        zJF.ZAy(1, this.ZAy, i7);
        return com.bytedance.sdk.component.utils.ZAy.ZAy(jSONObject);
    }
}
