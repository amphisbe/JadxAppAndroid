package sb;

import J9.A;
import ob.AbstractC4165u;
import ob.EnumC4132B;
import ob.InterfaceC4131A;
import rb.C4367d;
import rb.InterfaceC4369f;
import rb.W;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4369f f37306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4367d f37307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC4369f interfaceC4369f, C4367d c4367d, N9.d dVar) {
        super(2, dVar);
        this.f37306c = interfaceC4369f;
        this.f37307d = c4367d;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        e eVar = new e(this.f37306c, this.f37307d, dVar);
        eVar.f37305b = obj;
        return eVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f37304a;
        A a3 = A.f4453a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f37305b;
            C4367d c4367d = this.f37307d;
            int i9 = c4367d.f37072b;
            if (i9 == -3) {
                i9 = -2;
            }
            EnumC4132B enumC4132B = EnumC4132B.f35553c;
            W9.p fVar = new f(c4367d, null);
            qb.w wVar = new qb.w(AbstractC4165u.b(interfaceC4131A, c4367d.f37071a), Yb.d.F(i9, 4, c4367d.f37073c));
            wVar.b0(enumC4132B, wVar, fVar);
            this.f37304a = 1;
            Object objH = W.h(this.f37306c, wVar, true, this);
            if (objH != aVar) {
                objH = a3;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return a3;
    }
}
