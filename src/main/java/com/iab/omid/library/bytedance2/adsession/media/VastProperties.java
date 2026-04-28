package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f20886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f20888d;

    private VastProperties(boolean z3, Float f5, boolean z7, Position position) {
        this.f20885a = z3;
        this.f20886b = f5;
        this.f20887c = z7;
        this.f20888d = position;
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
            jSONObject.put("skippable", this.f20885a);
            if (this.f20885a) {
                jSONObject.put("skipOffset", this.f20886b);
            }
            jSONObject.put("autoPlay", this.f20887c);
            jSONObject.put("position", this.f20888d);
        } catch (JSONException e2) {
            d.a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f20888d;
    }

    public Float getSkipOffset() {
        return this.f20886b;
    }

    public boolean isAutoPlay() {
        return this.f20887c;
    }

    public boolean isSkippable() {
        return this.f20885a;
    }
}
