package com.kwai.network.a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f22669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f22670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ps f22671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterator f22672d;

    public m(o oVar, p pVar, ps psVar, Iterator it) {
        this.f22669a = oVar;
        this.f22670b = pVar;
        this.f22671c = psVar;
        this.f22672d = it;
    }

    @Override // com.kwai.network.a.p
    public void a(Object obj) {
        u uVar = (u) obj;
        if (this.f22669a.f22878d) {
            this.f22670b.a(this.f22671c.f23053a, null);
        } else {
            this.f22670b.a(uVar);
            this.f22669a.a(this.f22672d, this.f22671c, this.f22670b);
        }
    }

    @Override // com.kwai.network.a.p
    public void a(Object obj, Object obj2) {
        Object obj3 = (v) obj;
        u uVar = (u) obj2;
        p pVar = this.f22670b;
        if (obj3 == null) {
            obj3 = this.f22671c.f23053a;
        }
        pVar.a(obj3, uVar);
    }

    @Override // com.kwai.network.a.p
    public void a() {
        if (this.f22669a.f22878d) {
            this.f22670b.a(this.f22671c.f23053a, null);
        } else {
            this.f22669a.a(this.f22672d, this.f22671c, this.f22670b);
        }
    }
}
