package p4;

import E4.b0;
import com.example.shortsky.modules.main.MainActivity;
import i4.C3677h;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35991a;

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new j(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35991a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f35991a = 1;
            if (AbstractC4133C.k(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        boolean z3 = (b0.f2233b.getFacebookState() || b0.f2233b.getGoogleState()) ? false : true;
        if ((AbstractC4667b.i() instanceof MainActivity) && z3 && com.facebook.appevents.i.b(2, "MainLogin")) {
            b0.p(new C3677h(1));
        }
        return J9.A.f4453a;
    }
}
