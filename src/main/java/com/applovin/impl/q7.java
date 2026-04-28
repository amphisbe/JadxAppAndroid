package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f15349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f15351i;
    private final float j;

    public q7(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        kVar.O();
        if (com.applovin.impl.sdk.o.a()) {
            kVar.O().d("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(jSONObject));
        }
        this.f15343a = JsonUtils.getInt(jSONObject, "width", 64);
        this.f15344b = JsonUtils.getInt(jSONObject, "height", 7);
        this.f15345c = JsonUtils.getInt(jSONObject, "margin", 20);
        this.f15346d = JsonUtils.getInt(jSONObject, "gravity", 85);
        this.f15347e = JsonUtils.getBoolean(jSONObject, "tap_to_fade", Boolean.FALSE).booleanValue();
        this.f15348f = JsonUtils.getInt(jSONObject, "tap_to_fade_duration_milliseconds", 500);
        this.f15349g = JsonUtils.getInt(jSONObject, "fade_in_duration_milliseconds", 500);
        this.f15350h = JsonUtils.getInt(jSONObject, "fade_out_duration_milliseconds", 500);
        this.f15351i = JsonUtils.getFloat(jSONObject, "fade_in_delay_seconds", 1.0f);
        this.j = JsonUtils.getFloat(jSONObject, "fade_out_delay_seconds", 6.0f);
    }

    public float a() {
        return this.f15351i;
    }

    public long b() {
        return this.f15349g;
    }

    public float c() {
        return this.j;
    }

    public long d() {
        return this.f15350h;
    }

    public int e() {
        return this.f15346d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q7 q7Var = (q7) obj;
        return this.f15343a == q7Var.f15343a && this.f15344b == q7Var.f15344b && this.f15345c == q7Var.f15345c && this.f15346d == q7Var.f15346d && this.f15347e == q7Var.f15347e && this.f15348f == q7Var.f15348f && this.f15349g == q7Var.f15349g && this.f15350h == q7Var.f15350h && Float.compare(q7Var.f15351i, this.f15351i) == 0 && Float.compare(q7Var.j, this.j) == 0;
    }

    public int f() {
        return this.f15344b;
    }

    public int g() {
        return this.f15345c;
    }

    public long h() {
        return this.f15348f;
    }

    public int hashCode() {
        int i7 = ((((((((((((((this.f15343a * 31) + this.f15344b) * 31) + this.f15345c) * 31) + this.f15346d) * 31) + (this.f15347e ? 1 : 0)) * 31) + this.f15348f) * 31) + this.f15349g) * 31) + this.f15350h) * 31;
        float f5 = this.f15351i;
        int iFloatToIntBits = (i7 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f10 = this.j;
        return iFloatToIntBits + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }

    public int i() {
        return this.f15343a;
    }

    public boolean j() {
        return this.f15347e;
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.f15343a + ", heightPercentOfScreen=" + this.f15344b + ", margin=" + this.f15345c + ", gravity=" + this.f15346d + ", tapToFade=" + this.f15347e + ", tapToFadeDurationMillis=" + this.f15348f + ", fadeInDurationMillis=" + this.f15349g + ", fadeOutDurationMillis=" + this.f15350h + ", fadeInDelay=" + this.f15351i + ", fadeOutDelay=" + this.j + '}';
    }
}
