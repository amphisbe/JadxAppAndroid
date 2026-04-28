package X6;

import kotlin.jvm.internal.Intrinsics;
import n0.C4005b;
import n0.C4008e;

/* JADX INFO: loaded from: classes3.dex */
public final class C extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8327b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(String str, N9.d dVar) {
        super(2, dVar);
        this.f8327b = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C c5 = new C(this.f8327b, dVar);
        c5.f8326a = obj;
        return c5;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C c5 = (C) create((C4005b) obj, (N9.d) obj2);
        J9.A a3 = J9.A.f4453a;
        c5.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        C4005b c4005b = (C4005b) this.f8326a;
        C4008e key = z.f8477a;
        c4005b.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        c4005b.b(key, this.f8327b);
        return J9.A.f4453a;
    }
}
