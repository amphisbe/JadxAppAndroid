package ia;

import K9.p;
import K9.q;
import K9.t;
import K9.w;
import Za.AbstractC0663b;
import Za.AbstractC0664c;
import Za.G;
import Za.K;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import ka.C3804T;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: ia.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3685b extends AbstractC0663b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3686c f33240c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3685b(C3686c c3686c) {
        super(c3686c.f33243e);
        this.f33240c = c3686c;
    }

    @Override // Za.AbstractC0671j
    public final Collection b() {
        List listF0;
        Iterable iterableX;
        C3686c c3686c = this.f33240c;
        k kVar = c3686c.f33245g;
        C3690g c3690g = C3690g.f33250c;
        if (Intrinsics.areEqual(kVar, c3690g)) {
            listF0 = Yb.l.X(C3686c.f33241l);
        } else {
            boolean zAreEqual = Intrinsics.areEqual(kVar, C3691h.f33251c);
            int i7 = c3686c.f33246h;
            if (zAreEqual) {
                listF0 = p.f0(C3686c.f33242m, new Ia.b(ha.p.f32924l, c3690g.a(i7)));
            } else {
                C3693j c3693j = C3693j.f33253c;
                if (Intrinsics.areEqual(kVar, c3693j)) {
                    listF0 = Yb.l.X(C3686c.f33241l);
                } else {
                    if (!Intrinsics.areEqual(kVar, C3692i.f33252c)) {
                        int i9 = kb.a.f34041a;
                        Intrinsics.checkNotNullParameter("should not be called", PglCryptUtils.KEY_MESSAGE);
                        throw new IllegalStateException("should not be called");
                    }
                    listF0 = p.f0(C3686c.f33242m, new Ia.b(ha.p.f32920f, c3693j.a(i7)));
                }
            }
        }
        InterfaceC3787B interfaceC3787BD = c3686c.f33244f.d();
        List<Ia.b> list = listF0;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        for (Ia.b bVar : list) {
            InterfaceC3811f interfaceC3811fR = Yb.l.R(interfaceC3787BD, bVar);
            if (interfaceC3811fR == null) {
                throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
            }
            int size = interfaceC3811fR.l().getParameters().size();
            List list2 = c3686c.k;
            Intrinsics.checkNotNullParameter(list2, "<this>");
            if (size < 0) {
                throw new IllegalArgumentException(AbstractC4549a.e(size, "Requested element count ", " is less than zero.").toString());
            }
            if (size == 0) {
                iterableX = w.f4882a;
            } else {
                int size2 = list2.size();
                if (size >= size2) {
                    iterableX = t.c1(list2);
                } else if (size == 1) {
                    iterableX = Yb.l.X(t.L0(list2));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list2 instanceof RandomAccess) {
                        for (int i10 = size2 - size; i10 < size2; i10++) {
                            arrayList2.add(list2.get(i10));
                        }
                    } else {
                        ListIterator listIterator = list2.listIterator(size2 - size);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                    }
                    iterableX = arrayList2;
                }
            }
            Iterable iterable = iterableX;
            ArrayList arrayList3 = new ArrayList(q.k0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList3.add(new G(((W) it.next()).f()));
            }
            K.f8938b.getClass();
            arrayList.add(AbstractC0664c.t(K.f8939c, interfaceC3811fR, arrayList3));
        }
        return t.c1(arrayList);
    }

    @Override // Za.AbstractC0663b, Za.P
    public final InterfaceC3814i d() {
        return this.f33240c;
    }

    @Override // Za.P
    public final boolean f() {
        return true;
    }

    @Override // Za.P
    public final List getParameters() {
        return this.f33240c.k;
    }

    @Override // Za.AbstractC0671j
    public final C3804T i() {
        return C3804T.f33986c;
    }

    @Override // Za.AbstractC0663b
    /* JADX INFO: renamed from: o */
    public final InterfaceC3811f d() {
        return this.f33240c;
    }

    public final String toString() {
        return this.f33240c.toString();
    }
}
