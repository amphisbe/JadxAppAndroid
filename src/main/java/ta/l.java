package ta;

import k6.AbstractC3777b;
import ka.InterfaceC3800O;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements La.h {
    @Override // La.h
    public La.f a() {
        return La.f.f5413c;
    }

    @Override // La.h
    public La.g b(InterfaceC3807b superDescriptor, InterfaceC3807b subDescriptor, InterfaceC3811f interfaceC3811f) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        boolean z3 = subDescriptor instanceof InterfaceC3800O;
        La.g gVar = La.g.f5417c;
        if (!z3 || !(superDescriptor instanceof InterfaceC3800O)) {
            return gVar;
        }
        InterfaceC3800O interfaceC3800O = (InterfaceC3800O) subDescriptor;
        InterfaceC3800O interfaceC3800O2 = (InterfaceC3800O) superDescriptor;
        return !Intrinsics.areEqual(interfaceC3800O.getName(), interfaceC3800O2.getName()) ? gVar : (AbstractC3777b.p(interfaceC3800O) && AbstractC3777b.p(interfaceC3800O2)) ? La.g.f5415a : (AbstractC3777b.p(interfaceC3800O) || AbstractC3777b.p(interfaceC3800O2)) ? La.g.f5416b : gVar;
    }
}
