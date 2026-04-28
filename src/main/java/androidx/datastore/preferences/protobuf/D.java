package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f9739c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(Object obj, long j, int i7) {
        List list;
        List list2 = (List) q0.f9848c.i(obj, j);
        if (list2.isEmpty()) {
            List b8 = list2 instanceof C ? new B(i7) : ((list2 instanceof W) && (list2 instanceof InterfaceC0745w)) ? ((InterfaceC0745w) list2).mutableCopyWithCapacity(i7) : new ArrayList(i7);
            q0.r(obj, j, b8);
            return b8;
        }
        if (f9739c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i7);
            arrayList.addAll(list2);
            q0.r(obj, j, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof l0)) {
                if (!(list2 instanceof W) || !(list2 instanceof InterfaceC0745w)) {
                    return list2;
                }
                InterfaceC0745w interfaceC0745w = (InterfaceC0745w) list2;
                if (((AbstractC0725b) interfaceC0745w).f9784a) {
                    return list2;
                }
                InterfaceC0745w interfaceC0745wMutableCopyWithCapacity = interfaceC0745w.mutableCopyWithCapacity(list2.size() + i7);
                q0.r(obj, j, interfaceC0745wMutableCopyWithCapacity);
                return interfaceC0745wMutableCopyWithCapacity;
            }
            B b10 = new B(list2.size() + i7);
            b10.addAll((l0) list2);
            q0.r(obj, j, b10);
            list = b10;
        }
        return list;
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) q0.f9848c.i(obj, j);
        if (list instanceof C) {
            objUnmodifiableList = ((C) list).getUnmodifiableView();
        } else {
            if (f9739c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof W) && (list instanceof InterfaceC0745w)) {
                AbstractC0725b abstractC0725b = (AbstractC0725b) ((InterfaceC0745w) list);
                if (abstractC0725b.f9784a) {
                    abstractC0725b.f9784a = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        q0.r(obj, j, objUnmodifiableList);
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public final void b(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2, long j) {
        List list = (List) q0.f9848c.i(abstractC0743u2, j);
        List listD = d(abstractC0743u, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        q0.r(abstractC0743u, j, list);
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public final List c(Object obj, long j) {
        return d(obj, j, 10);
    }
}
