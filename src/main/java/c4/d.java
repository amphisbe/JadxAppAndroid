package C4;

import J9.A;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0956w;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.vip.BuyVipActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StateLayout f873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BuyVipActivity f874c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(StateLayout stateLayout, BuyVipActivity buyVipActivity, N9.d dVar) {
        super(2, dVar);
        this.f873b = stateLayout;
        this.f874c = buyVipActivity;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new d(this.f873b, this.f874c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f872a;
        if (i7 == 0) {
            I4.d.u(obj);
            q qVar = q.f917a;
            this.f872a = 1;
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
        StateLayout stateLayout = this.f873b;
        if (list != null) {
            int i9 = BuyVipActivity.f19378d;
            BuyVipActivity buyVipActivity = this.f874c;
            RecyclerView rv = ((AbstractC0956w) buyVipActivity.j()).f11632t;
            Intrinsics.checkNotNullExpressionValue(rv, "rv");
            fc.a.z(rv, list);
            if (list.isEmpty()) {
                StateLayout.h(stateLayout);
            } else {
                StateLayout.g(stateLayout);
                RecyclerView rv2 = ((AbstractC0956w) buyVipActivity.j()).f11632t;
                Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                fc.a.n(rv2).p(0, true);
            }
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
