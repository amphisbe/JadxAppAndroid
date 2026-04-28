package com.bytedance.sdk.openadsdk.JXf;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile ed ZAy;
    private final lw<com.bytedance.sdk.openadsdk.pc.ZAy> ed = uLe.JXf();

    private ed() {
    }

    public static ed ZAy() {
        if (ZAy == null) {
            synchronized (ed.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ed();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ZAy(String str, List<FilterWord> list, String str2) {
        ZAy(str, list, null, null, str2);
    }

    public void ZAy(String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        this.ed.ZAy(str, list, jSONObject, str2, str3);
    }
}
