package k0;

import java.util.List;

/* JADX INFO: renamed from: k0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3739e extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f33615c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3739e(List list, N9.d dVar) {
        super(2, dVar);
        this.f33615c = list;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C3739e c3739e = new C3739e(this.f33615c, dVar);
        c3739e.f33614b = obj;
        return c3739e;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3739e) create((C) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33613a;
        if (i7 == 0) {
            I4.d.u(obj);
            C c5 = (C) this.f33614b;
            this.f33613a = 1;
            if (T8.a.b(this.f33615c, c5, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return J9.A.f4453a;
    }
}
