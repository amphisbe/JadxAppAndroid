package com.kwai.network.a;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class ce extends qd<PointF, PointF> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f21873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qd<Float, Float> f21874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qd<Float, Float> f21875i;

    public ce(qd<Float, Float> qdVar, qd<Float, Float> qdVar2) {
        super(Collections.emptyList());
        this.f21873g = new PointF();
        this.f21874h = qdVar;
        this.f21875i = qdVar2;
        a(d());
    }

    @Override // com.kwai.network.a.qd
    public void a(float f5) {
        this.f21874h.a(f5);
        this.f21875i.a(f5);
        this.f21873g.set(this.f21874h.f().floatValue(), this.f21875i.f().floatValue());
        for (int i7 = 0; i7 < this.f23100a.size(); i7++) {
            this.f23100a.get(i7).a();
        }
    }

    @Override // com.kwai.network.a.qd
    public PointF f() {
        return this.f21873g;
    }

    @Override // com.kwai.network.a.qd
    public PointF a(yg<PointF> ygVar, float f5) {
        return this.f21873g;
    }
}
