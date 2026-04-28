package com.applovin.impl;

import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f13668a;

    public b1(JSONObject jSONObject) {
        this.f13668a = jSONObject;
    }

    public Integer a() {
        return JsonUtils.getInteger(this.f13668a, "dark_mode_toolbar_color", null);
    }

    public String b() {
        return JsonUtils.getString(this.f13668a, "digital_asset_link_url", null);
    }

    public Boolean c() {
        return JsonUtils.getBoolean(this.f13668a, "instant_apps_enabled", null);
    }

    public String d() {
        return JsonUtils.getString(this.f13668a, Constants.REFERRER, null);
    }

    public Integer e() {
        return JsonUtils.getInteger(this.f13668a, "session_url_relation", null);
    }

    public Integer f() {
        return JsonUtils.getInteger(this.f13668a, "share_state", null);
    }

    public Boolean g() {
        return JsonUtils.getBoolean(this.f13668a, "should_show_title", null);
    }

    public Integer h() {
        return JsonUtils.getInteger(this.f13668a, "toolbar_color", null);
    }

    public Boolean i() {
        return JsonUtils.getBoolean(this.f13668a, "url_bar_hiding_enabled", null);
    }
}
