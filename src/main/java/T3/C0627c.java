package T3;

import E4.i0;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: T3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0627c extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0628d f7512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f7513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0627c(C0628d c0628d, i0 i0Var, N9.d dVar) {
        super(2, dVar);
        this.f7512c = c0628d;
        this.f7513d = i0Var;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C0627c c0627c = new C0627c(this.f7512c, this.f7513d, dVar);
        c0627c.f7511b = obj;
        return c0627c;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0627c) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4131A interfaceC4131A;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f7510a;
        C0628d c0628d = this.f7512c;
        if (i7 == 0) {
            I4.d.u(obj);
            interfaceC4131A = (InterfaceC4131A) this.f7511b;
            this.f7511b = interfaceC4131A;
            this.f7510a = 1;
            if (AbstractC4133C.k(500, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                c0628d.f7516c = null;
                return J9.A.f4453a;
            }
            interfaceC4131A = (InterfaceC4131A) this.f7511b;
            I4.d.u(obj);
        }
        this.f7511b = null;
        this.f7510a = 2;
        if (this.f7513d.invoke(interfaceC4131A, this) == aVar) {
            return aVar;
        }
        c0628d.f7516c = null;
        return J9.A.f4453a;
    }
}
