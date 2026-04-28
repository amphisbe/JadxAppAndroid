package ea;

import ka.InterfaceC3798M;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3400q implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3809d f31592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31593b;

    public C3400q(InterfaceC3809d interfaceC3809d, int i7) {
        this.f31592a = interfaceC3809d;
        this.f31593b = i7;
    }

    @Override // W9.a
    public final Object invoke() {
        InterfaceC3809d descriptor = this.f31592a;
        Intrinsics.checkNotNullParameter(descriptor, "$descriptor");
        Object obj = descriptor.w().get(this.f31593b);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (InterfaceC3798M) obj;
    }
}
