package com.applovin.sdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdSize {
    public static final int SPAN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16528c;
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, "BANNER");
    public static final AppLovinAdSize LEADER = new AppLovinAdSize(-1, 90, "LEADER");
    public static final AppLovinAdSize MREC = new AppLovinAdSize(300, 250, "MREC");
    public static final AppLovinAdSize INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
    public static final AppLovinAdSize NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");

    private AppLovinAdSize(int i7, int i9, String str) {
        this.f16527b = i7;
        this.f16528c = i9;
        this.f16526a = str;
    }

    public static AppLovinAdSize fromString(String str) {
        if ("BANNER".equalsIgnoreCase(str)) {
            return BANNER;
        }
        if ("MREC".equalsIgnoreCase(str)) {
            return MREC;
        }
        if ("LEADER".equalsIgnoreCase(str)) {
            return LEADER;
        }
        if ("INTERSTITIAL".equalsIgnoreCase(str) || "INTER".equalsIgnoreCase(str)) {
            return INTERSTITIAL;
        }
        if ("NATIVE".equalsIgnoreCase(str)) {
            return NATIVE;
        }
        throw new IllegalArgumentException(Z1.a.l("Unknown Ad Size: ", str));
    }

    public int getHeight() {
        return this.f16528c;
    }

    public String getLabel() {
        return this.f16526a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.f16527b;
    }

    public String toString() {
        return getLabel();
    }
}
