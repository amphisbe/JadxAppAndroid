package La;

import ka.InterfaceC3807b;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3807b f5407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3807b f5408b;

    public b(InterfaceC3807b interfaceC3807b, InterfaceC3807b interfaceC3807b2) {
        this.f5407a = interfaceC3807b;
        this.f5408b = interfaceC3807b2;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3817l interfaceC3817l = (InterfaceC3817l) obj2;
        InterfaceC3807b a3 = this.f5407a;
        Intrinsics.checkNotNullParameter(a3, "$a");
        InterfaceC3807b b8 = this.f5408b;
        Intrinsics.checkNotNullParameter(b8, "$b");
        return Boolean.valueOf(Intrinsics.areEqual((InterfaceC3817l) obj, a3) && Intrinsics.areEqual(interfaceC3817l, b8));
    }
}
