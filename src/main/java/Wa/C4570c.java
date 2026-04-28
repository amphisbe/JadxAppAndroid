package wa;

import Ia.f;
import K9.t;
import Ya.j;
import ha.o;
import i4.C3670a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;
import la.InterfaceC3861h;
import lb.g;
import lb.k;
import lb.q;
import qa.C4286d;
import za.InterfaceC4749b;

/* JADX INFO: renamed from: wa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4570c implements InterfaceC3861h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.e f38624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4749b f38625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f38627d;

    public C4570c(A5.e c5, InterfaceC4749b annotationOwner, boolean z3) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.f38624a = c5;
        this.f38625b = annotationOwner;
        this.f38626c = z3;
        this.f38627d = ((C4568a) c5.f190b).f38600a.c(new Aa.b(this, 24));
    }

    @Override // la.InterfaceC3861h
    public final InterfaceC3855b d(Ia.c fqName) {
        InterfaceC3855b interfaceC3855b;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        InterfaceC4749b interfaceC4749b = this.f38625b;
        C4286d c4286dA = interfaceC4749b.a(fqName);
        if (c4286dA != null && (interfaceC3855b = (InterfaceC3855b) this.f38627d.invoke(c4286dA)) != null) {
            return interfaceC3855b;
        }
        f fVar = ua.c.f37875a;
        return ua.c.a(fqName, interfaceC4749b, this.f38624a);
    }

    @Override // la.InterfaceC3861h
    public final boolean f(Ia.c cVar) {
        return com.bumptech.glide.c.p(this, cVar);
    }

    @Override // la.InterfaceC3861h
    public final boolean isEmpty() {
        return this.f38625b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC4749b interfaceC4749b = this.f38625b;
        q qVarV = k.V(t.u0(interfaceC4749b.getAnnotations()), this.f38627d);
        f fVar = ua.c.f37875a;
        g gVarX = k.X(qVarV, ua.c.a(o.f32901m, interfaceC4749b, this.f38624a));
        Intrinsics.checkNotNullParameter(gVarX, "<this>");
        lb.f fVarO = k.O(gVarX, new C3670a(15));
        Intrinsics.checkNotNull(fVarO, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return new lb.e(fVarO);
    }
}
