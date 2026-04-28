package o4;

import J9.A;
import androidx.recyclerview.widget.RecyclerView;
import b4.I0;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.help.HelpCenterActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: o4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4114g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HelpCenterActivity f35444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StateLayout f35445c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4114g(HelpCenterActivity helpCenterActivity, StateLayout stateLayout, N9.d dVar) {
        super(2, dVar);
        this.f35444b = helpCenterActivity;
        this.f35445c = stateLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4114g(this.f35444b, this.f35445c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4114g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35443a;
        HelpCenterActivity helpCenterActivity = this.f35444b;
        if (i7 == 0) {
            I4.d.u(obj);
            this.f35443a = 1;
            obj = HelpCenterActivity.s(helpCenterActivity, this);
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
        StateLayout stateLayout = this.f35445c;
        if (list != null) {
            int i9 = HelpCenterActivity.f19326d;
            RecyclerView rv = ((I0) helpCenterActivity.j()).f10789u;
            Intrinsics.checkNotNullExpressionValue(rv, "rv");
            fc.a.z(rv, list);
            StateLayout.g(stateLayout);
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
