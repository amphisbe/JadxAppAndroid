package y4;

import E4.b0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.B2;
import b4.D2;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RewardTaskTypeModel;
import com.example.shortsky.model.SignModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;
import v4.C4524d;

/* JADX INFO: renamed from: y4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4674b implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f39342b;

    public /* synthetic */ C4674b(s sVar, int i7) {
        this.f39341a = i7;
        this.f39342b = sVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        B2 b22;
        D2 d22;
        int i7 = 3;
        int i9 = 2;
        s this$0 = this.f39342b;
        J9.A a3 = J9.A.f4453a;
        switch (this.f39341a) {
            case 0:
                r3.b onCreate = (r3.b) obj;
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onCreate, "$this$onCreate");
                AbstractC3574m abstractC3574m = onCreate.f36881w;
                if (abstractC3574m == null) {
                    Object objInvoke = B2.class.getMethod("B", View.class).invoke(null, onCreate.itemView);
                    if (objInvoke == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskTypeItemBinding");
                    }
                    b22 = (B2) objInvoke;
                    onCreate.f36881w = b22;
                } else {
                    b22 = (B2) abstractC3574m;
                }
                RecyclerView rv = b22.f10602r;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                fc.a.v(rv, 11);
                fc.a.m(rv, new C4524d(13));
                fc.a.C(rv, new d(onCreate, this$0, 0));
                return a3;
            case 1:
                r3.d dVar = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", SignModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(SignModel.class), new w4.m(2, 6));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(SignModel.class), new w4.m(2, 7));
                }
                C4673a block = new C4673a(this$0, i7);
                dVar.getClass();
                Intrinsics.checkNotNullParameter(block, "block");
                dVar.f36892m = block;
                return a3;
            case 2:
                r3.b onCreate2 = (r3.b) obj;
                int iIntValue = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onCreate2, "$this$onCreate");
                if (iIntValue == R.layout.rewards_task_watch_item) {
                    AbstractC3574m abstractC3574m2 = onCreate2.f36881w;
                    if (abstractC3574m2 == null) {
                        Object objInvoke2 = D2.class.getMethod("B", View.class).invoke(null, onCreate2.itemView);
                        if (objInvoke2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.example.shortsky.databinding.RewardsTaskWatchItemBinding");
                        }
                        d22 = (D2) objInvoke2;
                        onCreate2.f36881w = d22;
                    } else {
                        d22 = (D2) abstractC3574m2;
                    }
                    RecyclerView rv2 = d22.f10631r;
                    Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                    fc.a.v(rv2, 14);
                    fc.a.m(rv2, new C4524d(15));
                    fc.a.C(rv2, new d(onCreate2, this$0, 1));
                }
                return a3;
            case 3:
                r3.b onClick = (r3.b) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                RewardTaskModel rewardTaskModel = (RewardTaskModel) onClick.r();
                if (iIntValue2 == R.id.task_btn) {
                    b0.p(new e(this$0, rewardTaskModel, 0));
                } else if (iIntValue2 == R.id.watch_drama_btn) {
                    b0.p(new e(this$0, rewardTaskModel, 1));
                }
                return a3;
            case 4:
                r3.d dVar2 = (r3.d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar2, "$this$setup", (RecyclerView) obj2, "it", RewardTaskTypeModel.class)) {
                    dVar2.f36898s.put(Reflection.typeOf(RewardTaskTypeModel.class), new w4.m(2, 4));
                } else {
                    dVar2.f36897r.put(Reflection.typeOf(RewardTaskTypeModel.class), new w4.m(2, 5));
                }
                C4674b block2 = new C4674b(this$0, 0);
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(block2, "block");
                dVar2.f36891l = block2;
                C4524d block3 = new C4524d(12);
                Intrinsics.checkNotNullParameter(block3, "block");
                dVar2.f36892m = block3;
                return a3;
            case 5:
                ((Integer) obj2).getClass();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter((r3.b) obj, "$this$onClick");
                b0.p(new c(this$0, i9));
                return a3;
            case 6:
                StateLayout onRefresh = (StateLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new g(this$0, null), 3);
                return a3;
            default:
                c4.y dialog = (c4.y) obj;
                String code = (String) obj2;
                s this$02 = this.f39342b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(code, "code");
                com.facebook.appevents.g.u(this$02, new A4.j(code, dialog, this$02, null, 8));
                return a3;
        }
    }
}
