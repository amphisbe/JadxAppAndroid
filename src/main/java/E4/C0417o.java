package E4;

import ob.InterfaceC4131A;

/* JADX INFO: renamed from: E4.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0417o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0418p f2302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0419q f2304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0417o(C0418p c0418p, boolean z3, C0419q c0419q, N9.d dVar) {
        super(2, dVar);
        this.f2302c = c0418p;
        this.f2303d = z3;
        this.f2304e = c0419q;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C0417o c0417o = new C0417o(this.f2302c, this.f2303d, this.f2304e, dVar);
        c0417o.f2301b = obj;
        return c0417o;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0417o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2300a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f2301b;
            this.f2300a = 1;
            obj = this.f2302c.invoke(interfaceC4131A, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        if (!this.f2303d) {
            this.f2304e.f2308a.put("play_task", bool);
        }
        return J9.A.f4453a;
    }
}
