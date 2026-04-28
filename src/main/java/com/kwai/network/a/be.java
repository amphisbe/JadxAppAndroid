package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class be extends qd<pf, Path> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final pf f21818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f21819h;

    public be(List<yg<pf>> list) {
        super(list);
        this.f21818g = new pf();
        this.f21819h = new Path();
    }

    @Override // com.kwai.network.a.qd
    public Path a(yg<pf> ygVar, float f5) {
        pf pfVar = ygVar.f23841b;
        pf pfVar2 = ygVar.f23842c;
        pf pfVar3 = this.f21818g;
        if (pfVar3.f23030b == null) {
            pfVar3.f23030b = new PointF();
        }
        pfVar3.f23031c = pfVar.f23031c || pfVar2.f23031c;
        if (pfVar.f23029a.size() != pfVar2.f23029a.size()) {
            kc.d("Curves must have the same number of control points. Shape 1: " + pfVar.f23029a.size() + "\tShape 2: " + pfVar2.f23029a.size());
        }
        if (pfVar3.f23029a.isEmpty()) {
            int iMin = Math.min(pfVar.f23029a.size(), pfVar2.f23029a.size());
            for (int i7 = 0; i7 < iMin; i7++) {
                pfVar3.f23029a.add(new ie());
            }
        }
        PointF pointF = pfVar.f23030b;
        PointF pointF2 = pfVar2.f23030b;
        float fA = u8.a(pointF.x, pointF2.x, f5);
        float fA2 = u8.a(pointF.y, pointF2.y, f5);
        if (pfVar3.f23030b == null) {
            pfVar3.f23030b = new PointF();
        }
        pfVar3.f23030b.set(fA, fA2);
        for (int size = pfVar3.f23029a.size() - 1; size >= 0; size--) {
            ie ieVar = pfVar.f23029a.get(size);
            ie ieVar2 = pfVar2.f23029a.get(size);
            PointF pointF3 = ieVar.f22345a;
            PointF pointF4 = ieVar.f22346b;
            PointF pointF5 = ieVar.f22347c;
            PointF pointF6 = ieVar2.f22345a;
            PointF pointF7 = ieVar2.f22346b;
            PointF pointF8 = ieVar2.f22347c;
            pfVar3.f23029a.get(size).f22345a.set(u8.a(pointF3.x, pointF6.x, f5), u8.a(pointF3.y, pointF6.y, f5));
            pfVar3.f23029a.get(size).f22346b.set(u8.a(pointF4.x, pointF7.x, f5), u8.a(pointF4.y, pointF7.y, f5));
            pfVar3.f23029a.get(size).f22347c.set(u8.a(pointF5.x, pointF8.x, f5), u8.a(pointF5.y, pointF8.y, f5));
        }
        pf pfVar4 = this.f21818g;
        Path path = this.f21819h;
        path.reset();
        PointF pointF9 = pfVar4.f23030b;
        path.moveTo(pointF9.x, pointF9.y);
        PointF pointF10 = new PointF(pointF9.x, pointF9.y);
        for (int i9 = 0; i9 < pfVar4.f23029a.size(); i9++) {
            ie ieVar3 = pfVar4.f23029a.get(i9);
            PointF pointF11 = ieVar3.f22345a;
            PointF pointF12 = ieVar3.f22346b;
            PointF pointF13 = ieVar3.f22347c;
            if (pointF11.equals(pointF10) && pointF12.equals(pointF13)) {
                path.lineTo(pointF13.x, pointF13.y);
            } else {
                path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
            }
            pointF10.set(pointF13.x, pointF13.y);
        }
        if (pfVar4.f23031c) {
            path.close();
        }
        return this.f21819h;
    }
}
