package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f13690b;

    private b4(String str, Map map) {
        this.f13689a = str;
        this.f13690b = map;
    }

    public static b4 a(String str) {
        return a(str, null);
    }

    public String b() {
        return this.f13689a;
    }

    public String toString() {
        return "PendingReward{result='" + this.f13689a + "'params='" + this.f13690b + "'}";
    }

    public static b4 a(String str, Map map) {
        return new b4(str, map);
    }

    public Map a() {
        return this.f13690b;
    }
}
