package com.kwai.network.a;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ie> f23029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f23030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23031c;

    public pf() {
        this.f23029a = new ArrayList();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f23029a.size());
        sb2.append("closed=");
        return Z1.a.o(sb2, this.f23031c, '}');
    }

    public pf(PointF pointF, boolean z3, List<ie> list) {
        ArrayList arrayList = new ArrayList();
        this.f23029a = arrayList;
        this.f23030b = pointF;
        this.f23031c = z3;
        arrayList.addAll(list);
    }
}
