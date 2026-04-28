package com.kwai.network.a;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class of implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final re f22941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final re f22942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bf f22943d;

    public of(String str, re reVar, re reVar2, bf bfVar) {
        this.f22940a = str;
        this.f22941b = reVar;
        this.f22942c = reVar2;
        this.f22943d = bfVar;
    }

    @Override // com.kwai.network.a.ff
    @Nullable
    public ad a(pc pcVar, vf vfVar) {
        return new md(pcVar, vfVar, this);
    }

    public String b() {
        return this.f22940a;
    }

    public re c() {
        return this.f22942c;
    }

    public bf d() {
        return this.f22943d;
    }

    public re a() {
        return this.f22941b;
    }
}
