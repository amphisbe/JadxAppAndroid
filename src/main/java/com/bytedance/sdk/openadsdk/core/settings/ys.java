package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.VN;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface ys {
    public static final ed<JSONObject> ZAy = new ed<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ys.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JSONObject ed(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e2) {
                VN.ZAy("ISettingsDataRepository", "", e2);
                return null;
            }
        }
    };
    public static final ed<Set<String>> ed = new ed<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ys.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ed
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Set<String> ed(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i7 = 0; i7 < length; i7++) {
                    hashSet.add(jSONArray.getString(i7));
                }
            } catch (Exception e2) {
                VN.ZAy("ISettingsDataRepository", "", e2);
            }
            return hashSet;
        }
    };

    public interface ZAy {
        ZAy ZAy(String str);

        ZAy ZAy(String str, float f5);

        ZAy ZAy(String str, int i7);

        ZAy ZAy(String str, long j);

        ZAy ZAy(String str, String str2);

        ZAy ZAy(String str, boolean z3);

        void ZAy();
    }

    public interface ed<T> {
        T ed(String str);
    }

    void ZAy(JSONObject jSONObject);
}
