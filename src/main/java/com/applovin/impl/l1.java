package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14251d;

    public l1(Object obj, long j) {
        this.f14249b = obj;
        this.f14248a = j;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) obj;
            this.f14250c = bVar.getAdZone().d() != null ? bVar.getAdZone().d().getLabel() : null;
            this.f14251d = "AppLovin";
        } else if (obj instanceof q2) {
            q2 q2Var = (q2) obj;
            this.f14250c = q2Var.getFormat().getLabel();
            this.f14251d = q2Var.getNetworkName();
        }
    }

    public Object a() {
        return this.f14249b;
    }

    public long b() {
        return this.f14248a;
    }

    public String c() {
        String str = this.f14250c;
        return str != null ? str : "Unknown";
    }

    public String d() {
        String str = this.f14251d;
        return str != null ? str : "Unknown";
    }
}
