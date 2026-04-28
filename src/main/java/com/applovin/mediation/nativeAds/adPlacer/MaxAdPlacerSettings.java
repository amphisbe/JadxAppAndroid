package com.applovin.mediation.nativeAds.adPlacer;

import com.applovin.impl.sdk.o;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f16510c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16511d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16512e = 256;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16513f = 4;

    public MaxAdPlacerSettings(String str) {
        this.f16508a = str;
    }

    public void addFixedPosition(int i7) {
        this.f16510c.add(Integer.valueOf(i7));
    }

    public String getAdUnitId() {
        return this.f16508a;
    }

    public Set<Integer> getFixedPositions() {
        return this.f16510c;
    }

    public int getMaxAdCount() {
        return this.f16512e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f16513f;
    }

    public String getPlacement() {
        return this.f16509b;
    }

    public int getRepeatingInterval() {
        return this.f16511d;
    }

    public boolean hasValidPositioning() {
        return !this.f16510c.isEmpty() || isRepeatingEnabled();
    }

    public boolean isRepeatingEnabled() {
        return this.f16511d >= 2;
    }

    public void resetFixedPositions() {
        this.f16510c.clear();
    }

    public void setMaxAdCount(int i7) {
        this.f16512e = i7;
    }

    public void setMaxPreloadedAdCount(int i7) {
        this.f16513f = i7;
    }

    public void setPlacement(String str) {
        this.f16509b = str;
    }

    public void setRepeatingInterval(int i7) {
        if (i7 >= 2) {
            this.f16511d = i7;
            o.g("MaxAdPlacerSettings", "Repeating interval set to " + i7);
            return;
        }
        this.f16511d = 0;
        o.j("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + i7 + ", which is less than minimum value of 2");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MaxAdPlacerSettings{adUnitId='");
        sb2.append(this.f16508a);
        sb2.append("', fixedPositions=");
        sb2.append(this.f16510c);
        sb2.append(", repeatingInterval=");
        sb2.append(this.f16511d);
        sb2.append(", maxAdCount=");
        sb2.append(this.f16512e);
        sb2.append(", maxPreloadedAdCount=");
        return e.h(sb2, this.f16513f, '}');
    }
}
