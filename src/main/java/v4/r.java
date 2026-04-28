package v4;

import a.AbstractC0687a;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.n3;
import b4.p3;
import b4.r3;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.CollectRecommendModel;
import h0.AbstractC3574m;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import n7.C4041c;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f38167b;

    public /* synthetic */ r(x xVar, int i7) {
        this.f38166a = i7;
        this.f38167b = xVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        n3 n3Var;
        r3 r3Var = null;
        J9.A a3 = J9.A.f4453a;
        x this$0 = this.f38167b;
        switch (this.f38166a) {
            case 0:
                r3.b onBind = (r3.b) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
                AbstractC3574m abstractC3574m = onBind.f36881w;
                if (abstractC3574m == null) {
                    try {
                        Object objInvoke = n3.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                        if (!(objInvoke instanceof n3)) {
                            objInvoke = null;
                        }
                        n3Var = (n3) objInvoke;
                        onBind.f36881w = n3Var;
                    } catch (InvocationTargetException unused) {
                        n3Var = null;
                    }
                    break;
                } else {
                    if (!(abstractC3574m instanceof n3)) {
                        abstractC3574m = null;
                    }
                    n3Var = (n3) abstractC3574m;
                }
                if (n3Var != null) {
                    N activity = this$0.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activity, "requireActivity(...)");
                    FrameLayout root = n3Var.f11448r;
                    Intrinsics.checkNotNullExpressionValue(root, "adFl");
                    C4041c c4041c = new C4041c();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("list_native", "position");
                    Intrinsics.checkNotNullParameter(root, "root");
                    Intrinsics.checkNotNullParameter("list_native", "destroyKey");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter("list_native", "position");
                    Intrinsics.checkNotNullParameter(root, "root");
                    Intrinsics.checkNotNullParameter("list_native", "destroyKey");
                    AbstractC0687a.s(activity, root, 0, c4041c);
                }
                AbstractC3574m abstractC3574m2 = onBind.f36881w;
                if (abstractC3574m2 == null) {
                    try {
                        Object objInvoke2 = r3.class.getMethod("B", View.class).invoke(null, onBind.itemView);
                        if (!(objInvoke2 instanceof r3)) {
                            objInvoke2 = null;
                        }
                        r3 r3Var2 = (r3) objInvoke2;
                        onBind.f36881w = r3Var2;
                        r3Var = r3Var2;
                    } catch (InvocationTargetException unused2) {
                    }
                } else {
                    r3Var = (r3) (abstractC3574m2 instanceof r3 ? abstractC3574m2 : null);
                }
                if (r3Var != null) {
                    RecyclerView recommendRv = r3Var.f11532r;
                    Intrinsics.checkNotNullExpressionValue(recommendRv, "recommendRv");
                    fc.a.z(recommendRv, ((CollectRecommendModel) onBind.r()).getList());
                }
                return a3;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue) {
                    PageRefreshLayout.F(((p3) this$0.m()).f11477r);
                }
                return a3;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.x();
                return a3;
            case 3:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                this$0.H = true;
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new u(onRefresh, this$0, null), 3);
                return a3;
            case 4:
                t8.f it = (t8.f) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                it.c();
                this$0.t();
                return a3;
            default:
                return Boolean.valueOf(this$0.H);
        }
    }
}
