package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f13936f = Arrays.asList(MimeTypes.VIDEO_MP4, "video/webm", MimeTypes.VIDEO_H263, "video/x-matroska");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13937a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f13939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f13940d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List f13938b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f13941e = System.currentTimeMillis();

    public f7(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        this.f13937a = kVar;
        this.f13939c = jSONObject;
        this.f13940d = jSONObject2;
    }

    public List a() {
        return this.f13938b;
    }

    public JSONObject b() {
        return this.f13939c;
    }

    public long c() {
        return this.f13941e;
    }

    public int d() {
        return this.f13938b.size();
    }

    public JSONObject e() {
        return this.f13940d;
    }

    public List f() {
        List<String> listExplode = CollectionUtils.explode(JsonUtils.getString(this.f13939c, "vast_preferred_video_types", null));
        return !listExplode.isEmpty() ? listExplode : f13936f;
    }

    public int g() {
        return a7.a(JsonUtils.getInt(this.f13939c, "video_completion_percent", -1));
    }
}
