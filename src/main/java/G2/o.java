package g2;

import dc.InterfaceC3339j;

/* JADX INFO: loaded from: classes.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32197a = true;

    @Override // g2.g
    public final h a(j2.m mVar, p2.l lVar) {
        InterfaceC3339j interfaceC3339jL = mVar.f33403a.l();
        if (interfaceC3339jL.N(0L, n.f32189b) || interfaceC3339jL.N(0L, n.f32188a)) {
            return new p(mVar.f33403a, lVar, this.f32197a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return obj instanceof o;
    }

    public final int hashCode() {
        return o.class.hashCode();
    }
}
