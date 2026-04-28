package T3;

import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: T3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0625a extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0626b f7505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P9.j f7506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0625a(C0626b c0626b, W9.p pVar, N9.d dVar) {
        super(2, dVar);
        this.f7505c = c0626b;
        this.f7506d = (P9.j) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C0625a c0625a = new C0625a(this.f7505c, this.f7506d, dVar);
        c0625a.f7504b = obj;
        return c0625a;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0625a) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r7v6, types: [P9.j, W9.p] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4131A interfaceC4131A;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f7503a;
        if (i7 == 0) {
            I4.d.u(obj);
            interfaceC4131A = (InterfaceC4131A) this.f7504b;
            long j = this.f7505c.f7508b;
            this.f7504b = interfaceC4131A;
            this.f7503a = 1;
            if (AbstractC4133C.k(j, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                return J9.A.f4453a;
            }
            interfaceC4131A = (InterfaceC4131A) this.f7504b;
            I4.d.u(obj);
        }
        this.f7504b = null;
        this.f7503a = 2;
        if (this.f7506d.invoke(interfaceC4131A, this) == aVar) {
            return aVar;
        }
        return J9.A.f4453a;
    }
}
