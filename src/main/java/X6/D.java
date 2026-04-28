package X6;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import k0.InterfaceC3743i;
import n0.C4010g;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes3.dex */
public final class D extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f8329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e2, String str, N9.d dVar) {
        super(2, dVar);
        this.f8329b = e2;
        this.f8330c = str;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new D(this.f8329b, this.f8330c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((D) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8328a;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                C0661y c0661y = E.f8331e;
                Context context = this.f8329b.f8333a;
                c0661y.getClass();
                InterfaceC3743i interfaceC3743i = (InterfaceC3743i) E.f8332f.a(context, C0661y.f8476a[0]);
                C c5 = new C(this.f8330c, null);
                this.f8328a = 1;
                if (interfaceC3743i.a(new C4010g(c5, null), this) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
        } catch (IOException e2) {
            Log.w("FirebaseSessionsRepo", "Failed to update session Id: " + e2);
        }
        return J9.A.f4453a;
    }
}
