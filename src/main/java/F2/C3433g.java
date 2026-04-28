package f2;

import J9.A;
import W9.p;
import ob.InterfaceC4131A;
import p2.C4192d;

/* JADX INFO: renamed from: f2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3433g extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f31749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2.h f31750c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3433g(k kVar, p2.h hVar, N9.d dVar) {
        super(2, dVar);
        this.f31749b = kVar;
        this.f31750c = hVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3433g(this.f31749b, this.f31750c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3433g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f31748a;
        k kVar = this.f31749b;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f31748a = 1;
            obj = k.a(kVar, this.f31750c, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        if (((p2.i) obj) instanceof C4192d) {
            kVar.getClass();
        }
        return obj;
    }
}
