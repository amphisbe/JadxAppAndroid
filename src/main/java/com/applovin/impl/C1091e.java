package com.applovin.impl;

import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1091e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f13821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f13822d;

    public C1091e(String str, String str2) {
        this(str, str2, null, false);
    }

    public String a() {
        return this.f13820b;
    }

    public Map b() {
        return this.f13821c;
    }

    public String c() {
        return this.f13819a;
    }

    public boolean d() {
        return this.f13822d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.f13819a + "', backupUrl='" + this.f13820b + "', headers='" + this.f13821c + "', shouldFireInWebView='" + this.f13822d + "'}";
    }

    public C1091e(String str, String str2, Map map, boolean z3) {
        this.f13819a = str;
        this.f13820b = str2;
        this.f13821c = map;
        this.f13822d = z3;
    }
}
