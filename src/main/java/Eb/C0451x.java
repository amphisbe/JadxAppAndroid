package Eb;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Eb.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0451x extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f2559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0452y f2560g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451x(int i7, String str, C0452y c0452y) {
        super(0);
        this.f2558e = i7;
        this.f2559f = str;
        this.f2560g = c0452y;
    }

    @Override // W9.a
    public final Object invoke() {
        int i7 = this.f2558e;
        Cb.g[] gVarArr = new Cb.g[i7];
        for (int i9 = 0; i9 < i7; i9++) {
            gVarArr[i9] = T8.a.f(this.f2559f + '.' + this.f2560g.f2479e[i9], Cb.m.f1098f, new Cb.g[0], Cb.k.f1092e);
        }
        return gVarArr;
    }
}
