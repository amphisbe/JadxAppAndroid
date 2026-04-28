package sb;

import J9.A;
import rb.C4367d;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4367d f37310c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(C4367d c4367d, N9.d dVar) {
        super(2, dVar);
        this.f37310c = c4367d;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        f fVar = new f(this.f37310c, dVar);
        fVar.f37309b = obj;
        return fVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((qb.x) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37308a;
        if (i7 == 0) {
            I4.d.u(obj);
            qb.x xVar = (qb.x) this.f37309b;
            this.f37308a = 1;
            if (this.f37310c.b(xVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
