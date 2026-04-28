package n0;

import J9.A;
import P9.j;
import W9.p;

/* JADX INFO: renamed from: n0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4006c extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f34861c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4006c(p pVar, N9.d dVar) {
        super(2, dVar);
        this.f34861c = (j) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C4006c c4006c = new C4006c(this.f34861c, dVar);
        c4006c.f34860b = obj;
        return c4006c;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4006c) create((C4005b) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P9.j, W9.p] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f34859a;
        if (i7 == 0) {
            I4.d.u(obj);
            C4005b c4005b = (C4005b) this.f34860b;
            this.f34859a = 1;
            obj = this.f34861c.invoke(c4005b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        C4005b c4005b2 = (C4005b) obj;
        c4005b2.f34858b.set(true);
        return c4005b2;
    }
}
