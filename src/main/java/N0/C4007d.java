package n0;

import W9.p;
import k0.InterfaceC3743i;
import k0.K;
import kotlin.jvm.internal.Intrinsics;
import rb.InterfaceC4368e;

/* JADX INFO: renamed from: n0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4007d implements InterfaceC3743i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f34862a;

    public C4007d(K delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34862a = delegate;
    }

    @Override // k0.InterfaceC3743i
    public final Object a(p pVar, N9.d dVar) {
        return this.f34862a.a(new C4006c(pVar, null), dVar);
    }

    @Override // k0.InterfaceC3743i
    public final InterfaceC4368e getData() {
        return this.f34862a.f33604d;
    }
}
