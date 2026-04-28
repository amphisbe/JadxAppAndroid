package e4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.AbstractC0888f0;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: e4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Le4/n;", "LP3/d;", "Lb4/f0;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExchangeRecordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExchangeRecordFragment.kt\ncom/example/shortsky/modules/coin/ExchangeRecordFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,52:1\n106#2,15:53\n31#3,6:68\n13#3,6:74\n470#4:80\n243#5,6:81\n*S KotlinDebug\n*F\n+ 1 ExchangeRecordFragment.kt\ncom/example/shortsky/modules/coin/ExchangeRecordFragment\n*L\n22#1:53,15\n27#1:68,6\n28#1:74,6\n29#1:80\n31#1:81,6\n*E\n"})
public final class C3366n extends P3.d<AbstractC0888f0> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f31436G;

    public C3366n() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 15), 16));
        this.f31436G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C3368p.class), new C3357e(gVarK, 1), new C3365m(this, gVarK), new C3364l(gVarK));
    }

    @Override // P3.d
    public final void l() {
        RecyclerView rv = ((AbstractC0888f0) m()).f11222s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.m(rv, new W3.a(22));
        fc.a.C(rv, new B4.d(13));
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0888f0) m()).f11221r;
        A4.a block = new A4.a(this, 11);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final P3.e o() {
        return (C3368p) this.f31436G.getValue();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.exchange_record_fragment;
    }
}
