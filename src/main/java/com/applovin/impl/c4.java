package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13755c;

    public c4(String str, String str2, Context context) {
        this.f13753a = str.replace("android.permission.", "");
        this.f13754b = str2;
        this.f13755c = AbstractC1104k0.a(str, context);
    }

    public String a() {
        return this.f13754b;
    }

    public String b() {
        return this.f13753a;
    }

    public boolean c() {
        return this.f13755c;
    }
}
