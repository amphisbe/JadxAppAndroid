package h2;

import J9.A;
import P9.j;
import W9.p;
import dc.C3335f;
import java.io.IOException;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: h2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3591e extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3592f f32601a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3591e(C3592f c3592f, N9.d dVar) {
        super(2, dVar);
        this.f32601a = c3592f;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3591e(this.f32601a, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3591e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        C3592f c3592f = this.f32601a;
        synchronized (c3592f) {
            if (!c3592f.f32612l || c3592f.f32613m) {
                return A.f4453a;
            }
            try {
                c3592f.q();
            } catch (IOException unused) {
                c3592f.f32614n = true;
            }
            try {
                if (c3592f.f32611i >= 2000) {
                    c3592f.u();
                }
            } catch (IOException unused2) {
                c3592f.f32615o = true;
                c3592f.j = U8.b.c(new C3335f());
            }
            return A.f4453a;
        }
    }
}
