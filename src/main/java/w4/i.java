package w4;

import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f38492b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, N9.d dVar) {
        super(2, dVar);
        this.f38492b = lVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new i(this.f38492b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
        return O9.a.f6161a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38491a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        I4.d.u(obj);
        do {
            l lVar = this.f38492b;
            P3.g gVar = (P3.g) lVar.f6312b.getValue();
            if ((gVar != null ? gVar.f6318a : null) == P3.f.f6316d && lVar.f()) {
                P3.e.c(lVar);
            }
            this.f38491a = 1;
        } while (AbstractC4133C.k(500L, this) != aVar);
        return aVar;
    }
}
