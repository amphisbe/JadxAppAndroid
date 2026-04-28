package xa;

import java.util.Collection;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xa.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4606A implements jb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4606A f38778a = new C4606A();

    @Override // jb.b
    public final Iterable k(Object obj) {
        int i7 = C4608C.f38782p;
        Collection collectionE = ((InterfaceC3811f) obj).l().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
        lb.f fVarW = lb.k.W(K9.t.u0(collectionE), C4622l.f38833f);
        Intrinsics.checkNotNullParameter(fVarW, "<this>");
        return new Cb.j(fVarW, 3);
    }
}
