package w4;

import androidx.view.LifecycleOwnerKt;
import com.example.shortsky.modules.point.PointTaskActivity;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PointTaskActivity f38534a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(PointTaskActivity pointTaskActivity, N9.d dVar) {
        super(1, dVar);
        this.f38534a = pointTaskActivity;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new t(this.f38534a, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        ((t) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
        return Boolean.TRUE;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        PointTaskActivity pointTaskActivity = this.f38534a;
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(pointTaskActivity), null, null, new s(pointTaskActivity, null), 3);
        return Boolean.TRUE;
    }
}
