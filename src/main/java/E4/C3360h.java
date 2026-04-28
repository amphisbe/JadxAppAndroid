package e4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.AbstractC0858J;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: e4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Le4/h;", "LP3/d;", "Lb4/J;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoinRecordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoinRecordFragment.kt\ncom/example/shortsky/modules/coin/CoinRecordFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,52:1\n106#2,15:53\n31#3,6:68\n13#3,6:74\n470#4:80\n243#5,6:81\n*S KotlinDebug\n*F\n+ 1 CoinRecordFragment.kt\ncom/example/shortsky/modules/coin/CoinRecordFragment\n*L\n21#1:53,15\n26#1:68,6\n27#1:74,6\n28#1:80\n30#1:81,6\n*E\n"})
public final class C3360h extends P3.d<AbstractC0858J> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f31425G;

    public C3360h() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 13), 14));
        this.f31425G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C3362j.class), new C3357e(gVarK, 0), new C3359g(this, gVarK), new C3358f(gVarK));
    }

    @Override // P3.d
    public final void l() {
        RecyclerView rv = ((AbstractC0858J) m()).f10803s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.m(rv, new W3.a(20));
        fc.a.C(rv, new B4.d(12));
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0858J) m()).f10802r;
        A4.a block = new A4.a(this, 10);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final P3.e o() {
        return (C3362j) this.f31425G.getValue();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.coin_record_fragment;
    }
}
