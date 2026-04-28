package I4;

import J9.A;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.facebook.internal.L;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends Lambda implements W9.p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3955f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, int i7) {
        super(2);
        this.f3954e = i7;
        this.f3955f = obj;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3954e) {
            case 0:
                L.M(new A0.p(8, (Integer) obj2, (List) this.f3955f));
                break;
            default:
                StateLayout onRefresh = (StateLayout) obj;
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) this.f3955f;
                if (pageRefreshLayout.f19156Y0) {
                    pageRefreshLayout.f4774B = false;
                }
                pageRefreshLayout.v(M8.b.Refreshing);
                pageRefreshLayout.E(pageRefreshLayout);
                break;
        }
        return A.f4453a;
    }
}
