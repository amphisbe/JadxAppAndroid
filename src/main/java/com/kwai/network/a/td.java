package com.kwai.network.a;

import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class td extends vd<gf> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gf f23323g;

    public td(List<yg<gf>> list) {
        super(list);
        gf gfVar = list.get(0).f23841b;
        int iA = gfVar != null ? gfVar.a() : 0;
        this.f23323g = new gf(new float[iA], new int[iA]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.qd
    public Object a(yg ygVar, float f5) {
        gf gfVar = this.f23323g;
        gf gfVar2 = (gf) ygVar.f23841b;
        gf gfVar3 = (gf) ygVar.f23842c;
        gfVar.getClass();
        if (gfVar2.f22175b.length != gfVar3.f22175b.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(gfVar2.f22175b.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(AbstractC3879d.p(sb2, gfVar3.f22175b.length, ")"));
        }
        for (int i7 = 0; i7 < gfVar2.f22175b.length; i7++) {
            gfVar.f22174a[i7] = u8.a(gfVar2.f22174a[i7], gfVar3.f22174a[i7], f5);
            gfVar.f22175b[i7] = u8.a(f5, gfVar2.f22175b[i7], gfVar3.f22175b[i7]);
        }
        return this.f23323g;
    }
}
