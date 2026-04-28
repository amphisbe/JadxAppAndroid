package com.kwai.network.a;

import com.kwai.network.a.qd;
import com.kwai.network.a.uf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pd implements ad, qd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<qd.a> f23022b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uf.a f23023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qd<?, Float> f23024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qd<?, Float> f23025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qd<?, Float> f23026f;

    public pd(vf vfVar, uf ufVar) {
        this.f23021a = ufVar.b();
        this.f23023c = ufVar.e();
        qd<Float, Float> qdVarA = ufVar.d().a();
        this.f23024d = qdVarA;
        qd<Float, Float> qdVarA2 = ufVar.a().a();
        this.f23025e = qdVarA2;
        qd<Float, Float> qdVarA3 = ufVar.c().a();
        this.f23026f = qdVarA3;
        vfVar.a(qdVarA);
        vfVar.a(qdVarA2);
        vfVar.a(qdVarA3);
        qdVarA.a(this);
        qdVarA2.a(this);
        qdVarA3.a(this);
    }

    @Override // com.kwai.network.a.qd.a
    public void a() {
        for (int i7 = 0; i7 < this.f23022b.size(); i7++) {
            this.f23022b.get(i7).a();
        }
    }

    @Override // com.kwai.network.a.ad
    public String getName() {
        return this.f23021a;
    }

    @Override // com.kwai.network.a.ad
    public void a(List<ad> list, List<ad> list2) {
    }
}
