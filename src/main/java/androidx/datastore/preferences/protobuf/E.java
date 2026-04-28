package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E extends F {
    @Override // androidx.datastore.preferences.protobuf.F
    public final void a(Object obj, long j) {
        ((AbstractC0725b) ((InterfaceC0745w) q0.f9848c.i(obj, j))).f9784a = false;
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public final void b(AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2, long j) {
        p0 p0Var = q0.f9848c;
        InterfaceC0745w interfaceC0745wMutableCopyWithCapacity = (InterfaceC0745w) p0Var.i(abstractC0743u, j);
        InterfaceC0745w interfaceC0745w = (InterfaceC0745w) p0Var.i(abstractC0743u2, j);
        int size = interfaceC0745wMutableCopyWithCapacity.size();
        int size2 = interfaceC0745w.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0725b) interfaceC0745wMutableCopyWithCapacity).f9784a) {
                interfaceC0745wMutableCopyWithCapacity = interfaceC0745wMutableCopyWithCapacity.mutableCopyWithCapacity(size2 + size);
            }
            interfaceC0745wMutableCopyWithCapacity.addAll(interfaceC0745w);
        }
        if (size > 0) {
            interfaceC0745w = interfaceC0745wMutableCopyWithCapacity;
        }
        q0.r(abstractC0743u, j, interfaceC0745w);
    }

    @Override // androidx.datastore.preferences.protobuf.F
    public final List c(Object obj, long j) {
        InterfaceC0745w interfaceC0745w = (InterfaceC0745w) q0.f9848c.i(obj, j);
        if (((AbstractC0725b) interfaceC0745w).f9784a) {
            return interfaceC0745w;
        }
        int size = interfaceC0745w.size();
        InterfaceC0745w interfaceC0745wMutableCopyWithCapacity = interfaceC0745w.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        q0.r(obj, j, interfaceC0745wMutableCopyWithCapacity);
        return interfaceC0745wMutableCopyWithCapacity;
    }
}
