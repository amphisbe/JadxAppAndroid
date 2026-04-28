package v4;

import androidx.view.LifecycleOwnerKt;
import b4.t3;
import com.drake.brv.PageRefreshLayout;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4520D f38179b;

    public /* synthetic */ y(C4520D c4520d, int i7) {
        this.f38178a = i7;
        this.f38179b = c4520d;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f38178a) {
            case 0:
                t8.f it = (t8.f) obj;
                C4520D this$0 = this.f38179b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                it.c();
                this$0.t();
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C4520D this$02 = this.f38179b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (zBooleanValue) {
                    PageRefreshLayout.F(((t3) this$02.m()).f11575r);
                }
                break;
            default:
                PageRefreshLayout onRefresh = (PageRefreshLayout) obj;
                C4520D this$03 = this.f38179b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$03), null, null, new C4517A(onRefresh, this$03, null), 3);
                break;
        }
        return J9.A.f4453a;
    }
}
