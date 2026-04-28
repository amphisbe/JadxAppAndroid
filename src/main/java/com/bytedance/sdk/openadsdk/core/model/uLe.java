package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class uLe {
    private ZAy ZAy;

    public uLe(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable")) == null) {
            return;
        }
        this.ZAy = new ZAy(jSONObjectOptJSONObject.optJSONObject("components"));
    }

    public static boolean ZAy(hjQ hjq) {
        uLe uleXn;
        ZAy zAy;
        return (hjq == null || (uleXn = hjq.Xn()) == null || (zAy = uleXn.ZAy) == null || !zAy.ZAy()) ? false : true;
    }

    public static ZAy ed(hjQ hjq) {
        uLe uleXn;
        if (hjq == null || (uleXn = hjq.Xn()) == null) {
            return null;
        }
        return uleXn.ZAy;
    }

    public static class ZAy {
        C0130ZAy ZAy;
        C0130ZAy ed;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.uLe$ZAy$ZAy, reason: collision with other inner class name */
        public static class C0130ZAy {
            String ZAy;

            public C0130ZAy(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.ZAy = jSONObject.optString("entry");
            }

            public boolean ZAy() {
                return !TextUtils.isEmpty(this.ZAy);
            }
        }

        public ZAy(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.ZAy = new C0130ZAy(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.ed = new C0130ZAy(jSONObject.optJSONObject("horizontal"));
            }
        }

        public boolean ZAy() {
            C0130ZAy c0130ZAy = this.ed;
            if (c0130ZAy != null && c0130ZAy.ZAy()) {
                return true;
            }
            C0130ZAy c0130ZAy2 = this.ZAy;
            return c0130ZAy2 != null && c0130ZAy2.ZAy();
        }

        public String ZAy(boolean z3) {
            if (z3) {
                C0130ZAy c0130ZAy = this.ZAy;
                if (c0130ZAy != null) {
                    return c0130ZAy.ZAy;
                }
                return "";
            }
            C0130ZAy c0130ZAy2 = this.ed;
            if (c0130ZAy2 != null) {
                return c0130ZAy2.ZAy;
            }
            return "";
        }
    }
}
