package B4;

import J9.A;
import W9.p;
import com.example.shortsky.modules.test.TestActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TestActivity f497b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TestActivity testActivity, N9.d dVar) {
        super(2, dVar);
        this.f497b = testActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new h(this.f497b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f496a;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f496a = 1;
            if (TestActivity.s(this.f497b, this) == aVar) {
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
