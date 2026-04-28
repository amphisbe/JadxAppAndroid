package com.kwai.network.a;

import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ue implements cf<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<yg<PointF>> f23393a;

    public ue() {
        this.f23393a = Collections.singletonList(new yg(new PointF(0.0f, 0.0f)));
    }

    @Override // com.kwai.network.a.cf
    public qd<PointF, PointF> a() {
        return this.f23393a.get(0).c() ? new zd(this.f23393a) : new yd(this.f23393a);
    }

    public ue(List<yg<PointF>> list) {
        this.f23393a = list;
    }
}
