package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    public static final qQ ZAy = new qQ(null);
    public static String ed = "";
    public boolean HFI;
    public String JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public boolean f18593pc;
    public boolean ys;

    public qQ(String str) {
        this.JXf = "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js";
        this.f18593pc = true;
        this.ys = true;
        this.HFI = true;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("performance_js");
            String strOptString = jSONObjectOptJSONObject.optString("url", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/3p_monitor.9db44671.js");
            if (!TextUtils.isEmpty(strOptString)) {
                this.JXf = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("execute_time");
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i7));
            }
            this.f18593pc = arrayList.contains("load_finish");
            this.HFI = arrayList.contains("load_fail");
            this.ys = arrayList.contains("load");
        } catch (Exception unused) {
        }
    }
}
