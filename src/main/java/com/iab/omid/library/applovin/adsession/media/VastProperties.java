package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.utils.d;
import com.iab.omid.library.applovin.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f20757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f20759d;

    private VastProperties(boolean z3, Float f5, boolean z7, Position position) {
        this.f20756a = z3;
        this.f20757b = f5;
        this.f20758c = z7;
        this.f20759d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z3, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(false, null, z3, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f5, boolean z3, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f5), z3, position);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f20756a);
            if (this.f20756a) {
                jSONObject.put("skipOffset", this.f20757b);
            }
            jSONObject.put("autoPlay", this.f20758c);
            jSONObject.put("position", this.f20759d);
        } catch (JSONException e2) {
            d.a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f20759d;
    }

    public Float getSkipOffset() {
        return this.f20757b;
    }

    public boolean isAutoPlay() {
        return this.f20758c;
    }

    public boolean isSkippable() {
        return this.f20756a;
    }
}
