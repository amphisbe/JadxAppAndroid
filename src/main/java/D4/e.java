package D4;

import J9.A;
import W9.p;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1438b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(WithdrawActivity withdrawActivity, N9.d dVar) {
        super(2, dVar);
        this.f1438b = withdrawActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new e(this.f1438b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f1437a;
        if (i7 == 0) {
            I4.d.u(obj);
            l lVarL = this.f1438b.l();
            this.f1437a = 1;
            if (lVarL.d(this) == aVar) {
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
