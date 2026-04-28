package com.applovin.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.C1114p0;
import com.applovin.impl.a7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16535b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16540g;
    private final AppLovinTermsAndPrivacyPolicyFlowSettings j;
    private k k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16543l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16537d = true;
    private final Map<String, Object> localSettings = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f16541h = Z1.a.s();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f16542i = Z1.a.s();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16536c = true;

    public AppLovinSdkSettings(Context context) {
        this.f16543l = "";
        if (context == null) {
            o.h("AppLovinSdkSettings", "context cannot be null. Please provide a valid context.");
        }
        Context contextD = a7.d(context);
        this.f16534a = a7.k(contextD);
        this.j = C1114p0.a(contextD);
        this.f16543l = contextD.getPackageName();
        a(contextD);
    }

    private void a(Context context) {
        int identifier = context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName());
        if (identifier == 0) {
            return;
        }
        String strA = a7.a(identifier, context, (k) null);
        this.f16541h.putAll(JsonUtils.tryToStringMap(StringUtils.isValidString(strA) ? JsonUtils.jsonObjectFromJsonString(strA, new JSONObject()) : new JSONObject()));
    }

    public void attachAppLovinSdk(k kVar) {
        this.k = kVar;
        if (StringUtils.isValidString(this.f16538e)) {
            kVar.s0().a(Arrays.asList(this.f16538e.split(",")));
            this.f16538e = null;
        }
        if (this.f16539f != null) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("AppLovinSdkSettings", "Setting user id: " + this.f16539f);
            }
            kVar.w0().a(this.f16539f);
            this.f16539f = null;
        }
        if (StringUtils.isValidString(this.f16540g)) {
            l.a(this.f16540g, kVar);
            this.f16540g = null;
        }
        for (Map.Entry entry : this.f16542i.entrySet()) {
            kVar.v0().a(y1.j, "preInitExtraParameter", CollectionUtils.hashMap("details", ((String) entry.getKey()) + ":" + ((String) entry.getValue())));
        }
        this.f16542i.clear();
    }

    public Map<String, String> getExtraParameters() {
        Map<String, String> map;
        synchronized (this.f16541h) {
            map = CollectionUtils.map(this.f16541h);
        }
        return map;
    }

    public AppLovinTermsAndPrivacyPolicyFlowSettings getTermsAndPrivacyPolicyFlowSettings() {
        return this.j;
    }

    public String getUserIdentifier() {
        k kVar = this.k;
        return kVar == null ? this.f16539f : kVar.w0().e();
    }

    public boolean isCreativeDebuggerEnabled() {
        return this.f16536c;
    }

    public boolean isMuted() {
        return this.f16535b;
    }

    public boolean isVerboseLoggingEnabled() {
        return this.f16534a;
    }

    public void setCreativeDebuggerEnabled(boolean z3) {
        o.e("AppLovinSdkSettings", "setCreativeDebuggerEnabled(creativeDebuggerEnabled=" + z3 + ")");
        if (this.f16536c == z3) {
            return;
        }
        this.f16536c = z3;
        k kVar = this.k;
        if (kVar == null) {
            return;
        }
        if (z3) {
            kVar.z().l();
        } else {
            kVar.z().k();
        }
    }

    public void setExtraParameter(String str, String str2) {
        o.e("AppLovinSdkSettings", AbstractC4549a.i("setExtraParameter(key=", str, ", value=", str2, ")"));
        if (TextUtils.isEmpty(str)) {
            o.h("AppLovinSdkSettings", "Failed to set extra parameter for null or empty key: " + str);
            return;
        }
        String strTrim = str2 != null ? str2.trim() : null;
        if ("test_mode_network".equalsIgnoreCase(str)) {
            if (this.k == null) {
                this.f16538e = strTrim;
            } else if (StringUtils.isValidString(strTrim)) {
                this.k.s0().a(Arrays.asList(strTrim.split(",")));
            } else {
                this.k.s0().a((String) null);
            }
        } else if ("fan".equals(str) || "esc".equals(str)) {
            if (!this.f16543l.startsWith("com.unity.")) {
                return;
            }
        } else if ("disable_all_logs".equals(str)) {
            o.a(Boolean.parseBoolean(strTrim));
        } else if ("package_name_override".equals(str)) {
            k kVar = this.k;
            if (kVar != null) {
                l.a(strTrim, kVar);
            } else {
                this.f16540g = strTrim;
            }
        }
        if (this.k != null) {
            this.k.v0().a(y1.j, "postInitExtraParameter", CollectionUtils.hashMap("details", str + ":" + str2));
        } else {
            this.f16542i.put(str, strTrim);
        }
        this.f16541h.put(str, strTrim);
    }

    public void setMuted(boolean z3) {
        o.e("AppLovinSdkSettings", "setMuted(muted=" + z3 + ")");
        this.f16535b = z3;
    }

    public void setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(boolean z3) {
        o.e("AppLovinSdkSettings", "setShouldFailAdDisplayIfDontKeepActivitiesIsEnabled(shouldFailAdDisplayIfDontKeepActivitiesIsEnabled=" + z3 + ")");
        this.f16537d = z3;
    }

    public void setUserIdentifier(String str) {
        o.e("AppLovinSdkSettings", "setUserIdentifier(userIdentifier=" + str + ")");
        if (StringUtils.isValidString(str) && str.length() > a7.b(8)) {
            o.h("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + a7.b(8) + " maximum)");
        }
        k kVar = this.k;
        if (kVar == null) {
            this.f16539f = str;
            return;
        }
        kVar.O();
        if (o.a()) {
            Z1.a.y("Setting user id: ", str, this.k.O(), "AppLovinSdkSettings");
        }
        this.k.w0().a(str);
    }

    public void setVerboseLogging(boolean z3) {
        o.e("AppLovinSdkSettings", "setVerboseLogging(isVerboseLoggingEnabled=" + z3 + ")");
        if (!a7.k()) {
            this.f16534a = z3;
            return;
        }
        o.h("AppLovinSdkSettings", "Ignoring setting of verbose logging - it is configured from Android manifest already.");
        if (a7.k(null) != z3) {
            o.h("AppLovinSdkSettings", "Attempted to programmatically set verbose logging flag to value different from value configured in Android Manifest.");
        }
    }

    public boolean shouldFailAdDisplayIfDontKeepActivitiesIsEnabled() {
        return this.f16537d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AppLovinSdkSettings{isVerboseLoggingEnabled=");
        sb2.append(this.f16534a);
        sb2.append(", muted=");
        sb2.append(this.f16535b);
        sb2.append(", creativeDebuggerEnabled=");
        return Z1.a.o(sb2, this.f16536c, '}');
    }
}
