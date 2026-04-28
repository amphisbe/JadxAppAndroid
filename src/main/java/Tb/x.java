package tb;

import ob.AbstractC4133C;
import ob.AbstractC4135a;

/* JADX INFO: loaded from: classes4.dex */
public class x extends AbstractC4135a implements P9.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N9.d f37689d;

    public x(N9.d dVar, N9.i iVar) {
        super(iVar, true);
        this.f37689d = dVar;
    }

    @Override // ob.p0
    public final boolean L() {
        return true;
    }

    @Override // P9.d
    public final P9.d getCallerFrame() {
        N9.d dVar = this.f37689d;
        if (dVar instanceof P9.d) {
            return (P9.d) dVar;
        }
        return null;
    }

    @Override // ob.p0
    public void q(Object obj) {
        AbstractC4469g.i(fc.a.t(this.f37689d), AbstractC4133C.y(obj));
    }

    @Override // ob.p0
    public void r(Object obj) {
        this.f37689d.resumeWith(AbstractC4133C.y(obj));
    }
}
