package qb;

import a5.AbstractC0702b;

/* JADX INFO: loaded from: classes4.dex */
public final class D extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f36450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f36451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f36452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e2, long j, long j9, N9.d dVar) {
        super(2, dVar);
        this.f36450c = e2;
        this.f36451d = j;
        this.f36452e = j9;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        D d9 = new D(this.f36450c, this.f36451d, this.f36452e, dVar);
        d9.f36449b = obj;
        return d9;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((x) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36448a;
        if (i7 != 0) {
            if (i7 != 1 && i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            return J9.A.f4453a;
        }
        I4.d.u(obj);
        x xVar = (x) this.f36449b;
        int iOrdinal = this.f36450c.ordinal();
        if (iOrdinal == 0) {
            w wVar = (w) xVar;
            wVar.getClass();
            this.f36448a = 1;
            AbstractC0702b.d(this.f36451d, this.f36452e, wVar, this);
            return aVar;
        }
        if (iOrdinal != 1) {
            throw new A0.f();
        }
        w wVar2 = (w) xVar;
        wVar2.getClass();
        this.f36448a = 2;
        AbstractC0702b.c(this.f36451d, this.f36452e, wVar2, this);
        return aVar;
    }
}
