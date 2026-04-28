package com.applovin.impl;

import com.amazon.device.ads.DTBAdSize;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1126w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DTBAdSize f16205b;

    /* JADX INFO: renamed from: com.applovin.impl.w$a */
    public enum a {
        VIDEO,
        DISPLAY,
        INTERSTITIAL
    }

    public C1126w(String str, JSONObject jSONObject, MaxAdFormat maxAdFormat) {
        this.f16204a = str;
        this.f16205b = a(JsonUtils.getInt(jSONObject, "type", a(maxAdFormat).ordinal()), maxAdFormat, str);
    }

    public DTBAdSize a() {
        return this.f16205b;
    }

    private a a(MaxAdFormat maxAdFormat) {
        return maxAdFormat.isAdViewAd() ? a.DISPLAY : a.INTERSTITIAL;
    }

    private DTBAdSize a(int i7, MaxAdFormat maxAdFormat, String str) {
        try {
            if (a.VIDEO.ordinal() == i7) {
                return new DTBAdSize.DTBVideo(320, 480, str);
            }
            if (a.DISPLAY.ordinal() == i7) {
                return new DTBAdSize(maxAdFormat.getSize().getWidth(), maxAdFormat.getSize().getHeight(), str);
            }
            if (a.INTERSTITIAL.ordinal() == i7) {
                return new DTBAdSize.DTBInterstitialAdSize(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
