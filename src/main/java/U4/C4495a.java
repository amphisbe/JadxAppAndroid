package u4;

import E4.C0420s;
import J9.A;
import W9.p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.formal.shortsky.R;
import i4.C3677h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;
import q4.C4268e;

/* JADX INFO: renamed from: u4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4495a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f37785b;

    public /* synthetic */ C4495a(e eVar, int i7) {
        this.f37784a = i7;
        this.f37785b = eVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37784a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                e this$0 = this.f37785b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new d(onRefresh, this$0, null), 3);
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                e this$02 = this.f37785b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", InviteExtraRewardsModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(InviteExtraRewardsModel.class), new C4268e(2, 8));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(InviteExtraRewardsModel.class), new C4268e(2, 9));
                }
                dVar.o(new int[]{R.id.btn}, new C4495a(this$02, 2));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).intValue();
                e this$03 = this.f37785b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                InviteExtraRewardsModel inviteExtraRewardsModel = (InviteExtraRewardsModel) onClick.r();
                inviteExtraRewardsModel.handleState(new C3677h(17), new C3677h(18), new C0420s(6, this$03, inviteExtraRewardsModel));
                break;
        }
        return A.f4453a;
    }
}
