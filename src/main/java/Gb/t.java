package Gb;

import J9.C0493b;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends P9.i implements W9.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ C0493b f3453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Aa.e f3454d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Aa.e eVar, N9.d dVar) {
        super(3, dVar);
        this.f3454d = eVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        t tVar = new t(this.f3454d, (N9.d) obj3);
        tVar.f3453c = (C0493b) obj;
        return tVar.invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f3452b;
        if (i7 == 0) {
            I4.d.u(obj);
            C0493b c0493b = this.f3453c;
            Aa.e eVar = this.f3454d;
            byte bX = ((y) eVar.f274c).x();
            if (bX == 1) {
                return eVar.g(true);
            }
            if (bX == 0) {
                return eVar.g(false);
            }
            if (bX != 6) {
                if (bX == 8) {
                    return eVar.f();
                }
                y.s((y) eVar.f274c, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f3452b = 1;
            obj = Aa.e.d(eVar, c0493b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return (Fb.j) obj;
    }
}
