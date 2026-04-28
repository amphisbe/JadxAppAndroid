package u4;

import E4.C0404b;
import E4.b0;
import J9.A;
import W9.p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.RewardBoxTaskModel;
import com.formal.shortsky.R;
import i4.C3677h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;
import q4.C4268e;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f37801b;

    public /* synthetic */ f(j jVar, int i7) {
        this.f37800a = i7;
        this.f37801b = jVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37800a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                j this$0 = this.f37801b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new h(onRefresh, this$0, null), 3);
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                j this$02 = this.f37801b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", RewardBoxTaskModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(RewardBoxTaskModel.class), new C4268e(2, 10));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(RewardBoxTaskModel.class), new C4268e(2, 11));
                }
                dVar.o(new int[]{R.id.btn}, new f(this$02, 2));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                j this$03 = this.f37801b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                RewardBoxTaskModel rewardBoxTaskModel = (RewardBoxTaskModel) onClick.r();
                if (!rewardBoxTaskModel.getDoneState()) {
                    String type = rewardBoxTaskModel.getType();
                    if (Intrinsics.areEqual(type, RewardBoxTaskModel.TYPE_WATCH_DRAMA)) {
                        C0404b.k(onClick.f36878t);
                        this$03.c();
                    } else if (Intrinsics.areEqual(type, RewardBoxTaskModel.TYPE_INVITE_COUNT)) {
                        b0.p(new C3677h(19));
                    }
                }
                break;
        }
        return A.f4453a;
    }
}
