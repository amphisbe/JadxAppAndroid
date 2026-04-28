package ha;

import Za.C0674m;
import Za.f0;
import ja.C3726n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3827v;
import na.C4045A;
import na.C4059O;
import na.C4070h;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4045A f32930a;

    static {
        bb.l lVar = bb.l.f11908a;
        C3726n c3726n = new C3726n(bb.l.f11909b, p.f32920f, 1);
        EnumC3812g enumC3812g = EnumC3812g.f34002a;
        Ia.f fVarF = p.f32921g.f();
        Ya.b bVar = Ya.l.f8686e;
        C4045A c4045a = new C4045A(c3726n, fVarF, bVar);
        c4045a.f35041h = EnumC3786A.f33965e;
        C3821p c3821p = AbstractC3822q.f34021e;
        if (c3821p == null) {
            C4045A.D(9);
            throw null;
        }
        c4045a.f35042i = c3821p;
        List listX = Yb.l.X(C4059O.J0(c4045a, f0.f8985d, Ia.f.e("T"), 0, bVar));
        if (listX == null) {
            C4045A.D(14);
            throw null;
        }
        if (c4045a.k != null) {
            throw new IllegalStateException("Type parameters are already set for " + c4045a.getName());
        }
        ArrayList arrayList = new ArrayList(listX);
        c4045a.k = arrayList;
        c4045a.j = new C0674m(c4045a, arrayList, c4045a.f35043l, c4045a.f35044m);
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            C4045A.D(13);
            throw null;
        }
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            ((C4070h) ((InterfaceC3827v) it.next())).f35159g = c4045a.f();
        }
        f32930a = c4045a;
    }
}
