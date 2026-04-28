package w4;

import com.example.shortsky.modules.point.PointTaskActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38540b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(PointTaskActivity pointTaskActivity, N9.d dVar) {
        super(2, dVar);
        this.f38540b = pointTaskActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new w(this.f38540b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38539a;
        J9.A a3 = J9.A.f4453a;
        if (i7 == 0) {
            I4.d.u(obj);
            E eL = this.f38540b.l();
            this.f38539a = 1;
            eL.getClass();
            if (a3 == aVar) {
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
