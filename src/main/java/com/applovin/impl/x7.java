package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.vodsetting.Module;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class x7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f16276c;

    public x7(JSONObject jSONObject) {
        this.f16274a = JsonUtils.getString(jSONObject, "user_type", Module.ALL);
        this.f16275b = JsonUtils.getString(jSONObject, TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Module.ALL);
        this.f16276c = JsonUtils.getStringList(jSONObject, "segments", null);
    }

    public String a() {
        return this.f16274a;
    }

    public String b() {
        return this.f16275b;
    }

    public List c() {
        return this.f16276c;
    }
}
