package Qa;

import Ia.f;
import K9.r;
import K9.w;
import java.util.ArrayList;
import java.util.Iterator;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import na.C4051G;
import xa.C4619i;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {
    public final void a(InterfaceC3811f thisDescriptor, ArrayList result, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c5, "c");
        Iterator<E> it = w.f4882a.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).a(thisDescriptor, result, c5);
        }
    }

    public final void b(InterfaceC3811f thisDescriptor, f name, ArrayList result, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c5, "c");
        Iterator<E> it = w.f4882a.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).b(thisDescriptor, name, result, c5);
        }
    }

    public final void c(InterfaceC3811f thisDescriptor, f name, L9.c result, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c5, "c");
        Iterator<E> it = w.f4882a.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).c(thisDescriptor, name, result, c5);
        }
    }

    public final void d(C4619i thisDescriptor, f name, ArrayList result, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c5, "c");
        Iterator<E> it = w.f4882a.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).d(thisDescriptor, name, result, c5);
        }
    }

    public final ArrayList e(InterfaceC3811f thisDescriptor, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c5, "c");
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            r.o0(((a) ((e) it.next())).e(thisDescriptor, c5), arrayList);
        }
        return arrayList;
    }

    public final ArrayList f(InterfaceC3811f thisDescriptor, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c5, "c");
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            r.o0(((a) ((e) it.next())).f(thisDescriptor, c5), arrayList);
        }
        return arrayList;
    }

    public final ArrayList g(C4619i thisDescriptor, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c5, "c");
        w wVar = w.f4882a;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            r.o0(((a) ((e) it.next())).g(thisDescriptor, c5), arrayList);
        }
        return arrayList;
    }

    public final C4051G h(InterfaceC3811f thisDescriptor, C4051G propertyDescriptor, A5.e c5) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(propertyDescriptor, "propertyDescriptor");
        Intrinsics.checkNotNullParameter(c5, "c");
        Iterator<E> it = w.f4882a.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((a) ((e) it.next())).h(thisDescriptor, propertyDescriptor, c5);
        }
        return propertyDescriptor;
    }
}
