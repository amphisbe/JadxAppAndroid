package C4;

import J9.A;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0964y;
import com.drake.statelayout.StateLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StateLayout f888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f889c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(StateLayout stateLayout, k kVar, N9.d dVar) {
        super(2, dVar);
        this.f888b = stateLayout;
        this.f889c = kVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new j(this.f888b, this.f889c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f887a;
        if (i7 == 0) {
            I4.d.u(obj);
            q qVar = q.f917a;
            this.f887a = 1;
            obj = qVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        List list = (List) obj;
        StateLayout stateLayout = this.f888b;
        if (list != null) {
            int i9 = k.f890y;
            RecyclerView rv = ((AbstractC0964y) this.f889c.getBinding()).f11690v;
            Intrinsics.checkNotNullExpressionValue(rv, "rv");
            fc.a.z(rv, list);
            if (list.isEmpty()) {
                StateLayout.h(stateLayout);
            } else {
                StateLayout.g(stateLayout);
            }
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
