package x1;

import J9.A;
import P9.j;
import W9.p;
import ob.InterfaceC4131A;
import z1.C4739b;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f38694b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, N9.d dVar) {
        super(2, dVar);
        this.f38694b = gVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new e(this.f38694b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38693a;
        if (i7 == 0) {
            I4.d.u(obj);
            C4739b c4739b = this.f38694b.f38697a;
            this.f38693a = 1;
            if (c4739b.e(null, this) == aVar) {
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
