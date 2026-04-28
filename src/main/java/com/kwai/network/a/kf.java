package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public class kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f22517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xe f22518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final te f22519c;

    public enum a {
        MaskModeAdd,
        MaskModeSubtract,
        MaskModeIntersect
    }

    public kf(a aVar, xe xeVar, te teVar) {
        this.f22517a = aVar;
        this.f22518b = xeVar;
        this.f22519c = teVar;
    }

    public xe a() {
        return this.f22518b;
    }

    public te b() {
        return this.f22519c;
    }
}
