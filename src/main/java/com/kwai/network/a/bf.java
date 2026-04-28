package com.kwai.network.a;

import android.graphics.PointF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class bf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ue f21820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf<PointF, PointF> f21821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final we f21822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final re f21823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final te f21824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final re f21825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final re f21826g;

    public bf() {
        this(new ue(), new ue(), new we(), new re(), new te(), new re(), new re());
    }

    @Override // com.kwai.network.a.ff
    @Nullable
    public ad a(pc pcVar, vf vfVar) {
        return null;
    }

    public ue b() {
        return this.f21820a;
    }

    @Nullable
    public re c() {
        return this.f21826g;
    }

    public te d() {
        return this.f21824e;
    }

    public cf<PointF, PointF> e() {
        return this.f21821b;
    }

    public re f() {
        return this.f21823d;
    }

    public we g() {
        return this.f21822c;
    }

    @Nullable
    public re h() {
        return this.f21825f;
    }

    public bf(ue ueVar, cf<PointF, PointF> cfVar, we weVar, re reVar, te teVar, @Nullable re reVar2, @Nullable re reVar3) {
        this.f21820a = ueVar;
        this.f21821b = cfVar;
        this.f21822c = weVar;
        this.f21823d = reVar;
        this.f21824e = teVar;
        this.f21825f = reVar2;
        this.f21826g = reVar3;
    }

    public ee a() {
        return new ee(this);
    }
}
