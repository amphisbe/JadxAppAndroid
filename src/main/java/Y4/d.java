package y4;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import b4.D2;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.WDReward;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import v4.C4524d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r3.b f39346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f39347c;

    public /* synthetic */ d(r3.b bVar, s sVar, int i7) {
        this.f39345a = i7;
        this.f39346b = bVar;
        this.f39347c = sVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        D2 d22;
        J9.A a3 = J9.A.f4453a;
        s this$0 = this.f39347c;
        r3.b this_onCreate = this.f39346b;
        int i7 = 2;
        switch (this.f39345a) {
            case 0:
                r3.d setup = (r3.d) obj;
                RecyclerView it = (RecyclerView) obj2;
                Intrinsics.checkNotNullParameter(this_onCreate, "$this_onCreate");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup, "$this$setup");
                Intrinsics.checkNotNullParameter(it, "it");
                A4.f fVar = new A4.f(this_onCreate, 14);
                if (Modifier.isInterface(RewardTaskModel.class.getModifiers())) {
                    setup.f36898s.put(Reflection.typeOf(RewardTaskModel.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(fVar, 2));
                } else {
                    setup.f36897r.put(Reflection.typeOf(RewardTaskModel.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(fVar, 2));
                }
                C4674b block = new C4674b(this$0, i7);
                setup.getClass();
                Intrinsics.checkNotNullParameter(block, "block");
                setup.f36891l = block;
                setup.o(new int[]{R.id.task_btn, R.id.watch_drama_btn}, new C4674b(this$0, 3));
                C4524d block2 = new C4524d(14);
                Intrinsics.checkNotNullParameter(block2, "block");
                setup.f36892m = block2;
                return a3;
            case 1:
                r3.d setup2 = (r3.d) obj;
                RecyclerView it2 = (RecyclerView) obj2;
                Intrinsics.checkNotNullParameter(this_onCreate, "$this_onCreate");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(setup2, "$this$setup");
                Intrinsics.checkNotNullParameter(it2, "it");
                d dVar = new d(this_onCreate, this$0, i7);
                if (Modifier.isInterface(WDReward.class.getModifiers())) {
                    setup2.f36898s.put(Reflection.typeOf(WDReward.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(dVar, 2));
                } else {
                    setup2.f36897r.put(Reflection.typeOf(WDReward.class), (W9.p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(dVar, 2));
                }
                C4673a block3 = new C4673a(this$0, 4);
                setup2.getClass();
                Intrinsics.checkNotNullParameter(block3, "block");
                setup2.f36892m = block3;
                setup2.o(new int[]{R.id.sll_get}, new C4674b(this$0, 5));
                return a3;
            default:
                WDReward addType = (WDReward) obj;
                int iIntValue = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(this_onCreate, "$this_onCreate");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(addType, "$this$addType");
                AbstractC3574m abstractC3574m = this_onCreate.f36881w;
                if (abstractC3574m == null) {
                    Object objInvoke = D2.class.getMethod("B", View.class).invoke(null, this_onCreate.itemView);
                    if (objInvoke == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskWatchItemBinding");
                    }
                    d22 = (D2) objInvoke;
                    this_onCreate.f36881w = d22;
                } else {
                    d22 = (D2) abstractC3574m;
                }
                RecyclerView rv = d22.f10631r;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                List listQ = fc.a.q(rv);
                Object obj3 = listQ != null ? listQ.get(iIntValue) : null;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.example.shortsky.model.WDReward");
                WDReward wDReward = (WDReward) obj3;
                return Integer.valueOf(Intrinsics.areEqual(wDReward, this$0.o().f39337q) ? R.layout.reward_task_watch_item_sub_start : wDReward.isGet() ? R.layout.reward_task_watch_item_sub_get : wDReward.isFinish() ? R.layout.reward_task_watch_item_sub_finish : R.layout.reward_task_watch_item_sub);
        }
    }
}
