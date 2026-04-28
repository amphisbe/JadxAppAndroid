package Z6;

import J9.A;
import W9.p;
import kotlin.jvm.internal.Intrinsics;
import n0.C4005b;
import n0.C4008e;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4008e f8906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f8907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Object obj, C4008e c4008e, o oVar, N9.d dVar) {
        super(2, dVar);
        this.f8905b = obj;
        this.f8906c = c4008e;
        this.f8907d = oVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        n nVar = new n(this.f8905b, this.f8906c, this.f8907d, dVar);
        nVar.f8904a = obj;
        return nVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((C4005b) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        nVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        C4005b c4005b = (C4005b) this.f8904a;
        C4008e key = this.f8906c;
        Object obj2 = this.f8905b;
        if (obj2 != null) {
            c4005b.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            c4005b.b(key, obj2);
        } else {
            c4005b.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            if (c4005b.f34858b.get()) {
                throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
            }
            c4005b.f34857a.remove(key);
        }
        o.a(this.f8907d, c4005b);
        return A.f4453a;
    }
}
