package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1116q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f15261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final JSONObject f15262b;

    /* JADX INFO: renamed from: com.applovin.impl.q0$a */
    public enum a {
        NONE(0),
        IS_AL_GDPR(1000),
        IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT(1001),
        HAS_TERMS_OF_SERVICE_URI(1002);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f15268a;

        a(int i7) {
            this.f15268a = i7;
        }

        public int b() {
            return this.f15268a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.q0$b */
    public enum b {
        ALERT,
        POST_ALERT,
        EVENT,
        REINIT,
        CMP_LOAD,
        CMP_SHOW,
        DECISION
    }

    public C1116q0(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        this.f15261a = kVar;
        this.f15262b = jSONObject;
    }

    public static C1116q0 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        b bVarC = c(JsonUtils.getString(jSONObject, "type", null));
        return bVarC == b.ALERT ? new C1117r0(jSONObject, kVar) : bVarC == b.EVENT ? new C1121t0(jSONObject, kVar) : new C1116q0(jSONObject, kVar);
    }

    public int b() {
        return JsonUtils.getInt(this.f15262b, "id", -1);
    }

    public b c() {
        return c(JsonUtils.getString(this.f15262b, "type", null));
    }

    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + "}";
    }

    private static b c(String str) {
        if ("alert".equalsIgnoreCase(str)) {
            return b.ALERT;
        }
        if ("post_alert".equalsIgnoreCase(str)) {
            return b.POST_ALERT;
        }
        if (NotificationCompat.CATEGORY_EVENT.equalsIgnoreCase(str)) {
            return b.EVENT;
        }
        if ("cmp_load".equalsIgnoreCase(str)) {
            return b.CMP_LOAD;
        }
        if ("cmp_show".equalsIgnoreCase(str)) {
            return b.CMP_SHOW;
        }
        if ("decision".equalsIgnoreCase(str)) {
            return b.DECISION;
        }
        if ("reinit".equalsIgnoreCase(str)) {
            return b.REINIT;
        }
        throw new IllegalArgumentException(Z1.a.l("Invalid type provided: ", str));
    }

    public String b(String str) {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f15262b, str, (JSONObject) null);
        JSONArray jSONArrayU = Z1.a.u("replacements", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            String string = JsonUtils.getObjectAtIndex(jSONArrayU, i7, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(string)) {
                String str2 = (String) this.f15261a.B().K().get(TTVideoEngineInterface.PLAY_API_KEY_APPNAME);
                if (StringUtils.isValidString(str2)) {
                    arrayList.add(str2);
                } else {
                    arrayList.add(com.applovin.impl.sdk.k.a("THIS_APP"));
                }
            } else {
                arrayList.add(string);
            }
        }
        return com.applovin.impl.sdk.k.a(JsonUtils.getString(jSONObject, "key", null), arrayList);
    }

    public a a() {
        return a(JsonUtils.getString(this.f15262b, "decision_type", null));
    }

    public int a(Boolean bool) {
        int i7 = JsonUtils.getInt(this.f15262b, "destination_state_id", -1);
        if (i7 > 0) {
            return i7;
        }
        if (bool != null) {
            return bool.booleanValue() ? JsonUtils.getInt(this.f15262b, "destination_state_id_true", -1) : JsonUtils.getInt(this.f15262b, "destination_state_id_false", -1);
        }
        throw new IllegalStateException(AbstractC3879d.k(i7, "Decision needed for state: "));
    }

    private static a a(String str) {
        if ("is_al_gdpr".equalsIgnoreCase(str)) {
            return a.IS_AL_GDPR;
        }
        if ("is_eligible_for_terms_and_privacy_policy_alert".equalsIgnoreCase(str)) {
            return a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT;
        }
        if ("has_terms_of_service_uri".equalsIgnoreCase(str)) {
            return a.HAS_TERMS_OF_SERVICE_URI;
        }
        return a.NONE;
    }
}
