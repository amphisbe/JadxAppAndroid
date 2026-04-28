package y4;

import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f39361a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(s sVar, N9.d dVar) {
        super(1, dVar);
        this.f39361a = sVar;
    }

    @Override // P9.a
    public final N9.d create(N9.d dVar) {
        return new j(this.f39361a, dVar);
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        ((j) create((N9.d) obj)).invokeSuspend(J9.A.f4453a);
        return Boolean.TRUE;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        s sVar = this.f39361a;
        LifecycleOwner viewLifecycleOwner = sVar.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new i(sVar, null), 3);
        return Boolean.TRUE;
    }
}
