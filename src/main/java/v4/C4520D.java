package v4;

import androidx.view.ViewModelLazy;
import b4.t3;
import c4.C1045J;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.VideoModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o4.C4113f;

/* JADX INFO: renamed from: v4.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lv4/D;", "LP3/d;", "Lb4/t3;", "Lv4/a;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoHistoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoHistoryFragment.kt\ncom/example/shortsky/modules/mine/VideoHistoryFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ListKtx.kt\ncom/example/shortsky/common/ktx/ListKtxKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,210:1\n172#2,9:211\n59#3,4:220\n63#3:225\n16#3:226\n64#3:227\n65#3:229\n20#3,2:243\n13402#4:224\n13403#4:228\n7#5:230\n1#6:231\n1#6:236\n705#7,4:232\n243#7,6:237\n*S KotlinDebug\n*F\n+ 1 VideoHistoryFragment.kt\ncom/example/shortsky/modules/mine/VideoHistoryFragment\n*L\n36#1:211,9\n98#1:220,4\n98#1:225\n98#1:226\n98#1:227\n98#1:229\n129#1:243,2\n98#1:224\n98#1:228\n143#1:230\n143#1:231\n88#1:236\n88#1:232,4\n42#1:237,6\n*E\n"})
public final class C4520D extends P3.d<t3> implements InterfaceC4521a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f38127G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(p.class), new C4518B(this, 0), new C4519C(this), new C4518B(this, 1));

    @Override // v4.InterfaceC4521a
    public final void i() {
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        r3.d dVarN = fc.a.n(rv);
        if (dVarN.f36888D.size() > 0) {
            new C1045J(null, com.example.shortsky.common.language.e.a("remove_tips"), null, null, new y(this, 0), new E4.r(7, this, dVarN), 13).q();
        }
    }

    @Override // v4.InterfaceC4521a
    public final void j() {
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        r3.d dVarN = fc.a.n(rv);
        if (dVarN.j()) {
            dVarN.d();
        } else {
            dVarN.c(true);
        }
    }

    @Override // v4.InterfaceC4521a
    public final boolean k(boolean z3) {
        if (!isResumed()) {
            return false;
        }
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        List listQ = fc.a.q(rv);
        if (listQ != null && listQ.isEmpty()) {
            return false;
        }
        ShapeRecyclerView rv2 = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv2, "rv");
        fc.a.n(rv2).s(z3);
        if (!z3) {
            ShapeRecyclerView rv3 = ((t3) m()).f11576s;
            Intrinsics.checkNotNullExpressionValue(rv3, "rv");
            fc.a.n(rv3).c(false);
        }
        return true;
    }

    @Override // P3.d
    public final void l() {
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.C(rv, new A4.f(this, 12));
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((t3) m()).f11575r;
        y block = new y(this, 2);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        pageRefreshLayout.D(new C4113f(19));
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final P3.e o() {
        return (p) this.f38127G.getValue();
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.n(rv).notifyDataSetChanged();
        u();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.video_history_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new y(this, 1));
        Observable observable = LiveEventBus.get(new String[]{"play_history"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
    }

    public final void t() {
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        r3.d dVarN = fc.a.n(rv);
        dVarN.s(false);
        dVarN.c(false);
        ((p) this.f38127G.getValue()).f38158c.setValue(Boolean.FALSE);
    }

    public final void u() {
        Object next;
        p pVar = (p) this.f38127G.getValue();
        ShapeRecyclerView rv = ((t3) m()).f11576s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        List listQ = fc.a.q(rv);
        if (listQ != null) {
            Iterator it = listQ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof VideoModel) {
                        break;
                    }
                }
            }
            obj = (VideoModel) (next instanceof VideoModel ? next : null);
        }
        boolean z3 = obj != null;
        if (1 != pVar.f38163h) {
            return;
        }
        pVar.f38159d.setValue(Boolean.valueOf(z3));
    }
}
