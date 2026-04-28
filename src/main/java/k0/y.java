package k0;

import kotlin.jvm.internal.Ref;
import rb.C4386x;
import rb.InterfaceC4369f;
import rb.h0;

/* JADX INFO: loaded from: classes.dex */
public final class y extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K f33657c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(K k, N9.d dVar) {
        super(2, dVar);
        this.f33657c = k;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        y yVar = new y(this.f33657c, dVar);
        yVar.f33656b = obj;
        return yVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC4369f) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33655a;
        J9.A a3 = J9.A.f4453a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            return a3;
        }
        I4.d.u(obj);
        InterfaceC4369f interfaceC4369f = (InterfaceC4369f) this.f33656b;
        K k = this.f33657c;
        L l9 = (L) k.f33607g.getValue();
        if (!(l9 instanceof C3737c)) {
            k.f33609i.C(new p(l9));
        }
        v vVar = new v(l9, null);
        this.f33655a = 1;
        if (interfaceC4369f instanceof h0) {
            throw ((h0) interfaceC4369f).f37095a;
        }
        k.f33607g.collect(new C4386x(new Ref.BooleanRef(), new x(interfaceC4369f, 0), vVar), this);
        return aVar;
    }
}
