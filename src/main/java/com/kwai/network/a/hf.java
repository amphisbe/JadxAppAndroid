package com.kwai.network.a;

import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public class hf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jf f22275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f22276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final se f22277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final te f22278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ve f22279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ve f22280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22281g;

    public hf(String str, jf jfVar, Path.FillType fillType, se seVar, te teVar, ve veVar, ve veVar2, re reVar, re reVar2) {
        this.f22275a = jfVar;
        this.f22276b = fillType;
        this.f22277c = seVar;
        this.f22278d = teVar;
        this.f22279e = veVar;
        this.f22280f = veVar2;
        this.f22281g = str;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new fd(pcVar, vfVar, this);
    }

    public Path.FillType b() {
        return this.f22276b;
    }

    public se c() {
        return this.f22277c;
    }

    public jf d() {
        return this.f22275a;
    }

    public String e() {
        return this.f22281g;
    }

    public te f() {
        return this.f22278d;
    }

    public ve g() {
        return this.f22279e;
    }

    public ve a() {
        return this.f22280f;
    }
}
