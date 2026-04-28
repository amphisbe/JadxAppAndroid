package com.applovin.impl.mediation;

import com.applovin.impl.q2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2 f14723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f14726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f14729g;

    public MaxAdWaterfallInfoImpl(q2 q2Var, long j, List<MaxNetworkResponseInfo> list, String str) {
        this(q2Var, q2Var.R(), q2Var.S(), j, list, q2Var.Q(), str);
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.f14727e;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.f14723a;
    }

    public String getMCode() {
        return this.f14729g;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.f14724b;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.f14726d;
    }

    public List<String> getPostbackUrls() {
        return this.f14728f;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.f14725c;
    }

    public String toString() {
        return "MaxAdWaterfallInfo{name=" + this.f14724b + ", testName=" + this.f14725c + ", networkResponses=" + this.f14726d + ", latencyMillis=" + this.f14727e + '}';
    }

    public MaxAdWaterfallInfoImpl(q2 q2Var, String str, String str2, long j, List<MaxNetworkResponseInfo> list, List<String> list2, String str3) {
        this.f14723a = q2Var;
        this.f14724b = str;
        this.f14725c = str2;
        this.f14726d = list;
        this.f14727e = j;
        this.f14728f = list2;
        this.f14729g = str3;
    }
}
