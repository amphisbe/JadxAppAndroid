package w4;

import E4.C0404b;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: w4.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4555A extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f38458b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4555A(E e2, N9.d dVar) {
        super(2, dVar);
        this.f38458b = e2;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4555A(this.f38458b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        ((C4555A) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
        return O9.a.f6161a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38457a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        I4.d.u(obj);
        do {
            E e2 = this.f38458b;
            P3.g gVar = (P3.g) e2.f6312b.getValue();
            if ((gVar != null ? gVar.f6318a : null) == P3.f.f6316d) {
                long jCurrentTimeMillis = e2.f38476e - (System.currentTimeMillis() / ((long) 1000));
                e2.f38477f.setValue(com.example.shortsky.common.language.e.b("KeyLan.taskResetTip", C0404b.p(Math.max(jCurrentTimeMillis, 0L), true)));
                if (jCurrentTimeMillis < 0) {
                    P3.e.c(e2);
                }
            }
            this.f38457a = 1;
        } while (AbstractC4133C.k(500L, this) != aVar);
        return aVar;
    }
}
