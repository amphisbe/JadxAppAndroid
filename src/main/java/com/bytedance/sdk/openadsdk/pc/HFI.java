package com.bytedance.sdk.openadsdk.pc;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HFI extends ZAy {
    public static final SimpleDateFormat JXf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public HFI(String str, JSONObject jSONObject) {
        super(str, jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.pc.ZAy
    public JSONObject JXf() {
        return this.ed;
    }
}
