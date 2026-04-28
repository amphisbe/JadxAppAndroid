package sb;

import J9.A;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(InterfaceC4369f interfaceC4369f, N9.d dVar) {
        super(2, dVar);
        this.f37353c = interfaceC4369f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        y yVar = new y(this.f37353c, dVar);
        yVar.f37352b = obj;
        return yVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create(obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37351a;
        if (i7 == 0) {
            I4.d.u(obj);
            Object obj2 = this.f37352b;
            this.f37351a = 1;
            if (this.f37353c.emit(obj2, this) == aVar) {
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
