package sb;

import J9.A;
import rb.C4367d;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4367d f37313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C4367d c4367d, N9.d dVar) {
        super(2, dVar);
        this.f37313c = c4367d;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        g gVar = new g(this.f37313c, dVar);
        gVar.f37312b = obj;
        return gVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC4369f) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37311a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4369f interfaceC4369f = (InterfaceC4369f) this.f37312b;
            this.f37311a = 1;
            if (this.f37313c.d(interfaceC4369f, this) == aVar) {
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
