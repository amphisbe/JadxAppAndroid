package na;

import sa.EnumC4419c;

/* JADX INFO: renamed from: na.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4076n implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4077o f35124b;

    public /* synthetic */ C4076n(C4077o c4077o, int i7) {
        this.f35123a = i7;
        this.f35124b = c4077o;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f35123a) {
            case 0:
                Ia.f fVar = (Ia.f) obj;
                C4077o c4077o = this.f35124b;
                if (fVar != null) {
                    return c4077o.j(fVar, c4077o.i().b(fVar, EnumC4419c.f37292f));
                }
                c4077o.getClass();
                C4077o.h(8);
                throw null;
            default:
                Ia.f fVar2 = (Ia.f) obj;
                C4077o c4077o2 = this.f35124b;
                if (fVar2 != null) {
                    return c4077o2.j(fVar2, c4077o2.i().d(fVar2, EnumC4419c.f37292f));
                }
                c4077o2.getClass();
                C4077o.h(4);
                throw null;
        }
    }
}
