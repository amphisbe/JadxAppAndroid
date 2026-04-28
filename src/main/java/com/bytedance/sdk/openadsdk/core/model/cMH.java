package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private String ZAy;
    private List<String> ed;

    public cMH(String str) {
        this.ZAy = "";
        this.ed = new ArrayList();
        HashMap<String, Object> map = TextUtils.isEmpty(str) ? new HashMap<>() : ZAy(str);
        try {
            this.ZAy = (String) map.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) map.get("auto_test_hosts"));
            this.ed = new ArrayList();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                this.ed.add(jSONArray.optString(i7));
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("AutoTestModel", e2.getMessage());
        }
    }

    public String ZAy() {
        return this.ZAy;
    }

    public List<String> ed() {
        return this.ed;
    }

    private static final HashMap<String, Object> ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
