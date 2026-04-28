package sb;

import J9.A;
import ob.InterfaceC4131A;
import rb.C4376m;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4376m f37337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(C4376m c4376m, InterfaceC4369f interfaceC4369f, N9.d dVar) {
        super(2, dVar);
        this.f37337c = c4376m;
        this.f37338d = interfaceC4369f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        o oVar = new o(this.f37337c, this.f37338d, dVar);
        oVar.f37336b = obj;
        return oVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37335a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f37336b;
            this.f37335a = 1;
            if (this.f37337c.invoke(interfaceC4131A, this.f37338d, this) == aVar) {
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
