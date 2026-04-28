package v4;

import E4.l0;
import androidx.view.ViewModelLazy;
import b4.p3;
import c4.C1045J;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;
import com.example.shortsky.model.CollectAddModel;
import com.example.shortsky.model.CollectRecommendModel;
import com.example.shortsky.model.VideoModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o4.C4113f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lv4/x;", "LP3/d;", "Lb4/p3;", "Lv4/a;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoCollectFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCollectFragment.kt\ncom/example/shortsky/modules/mine/VideoCollectFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ListKtx.kt\ncom/example/shortsky/common/ktx/ListKtxKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 8 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 9 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n*L\n1#1,322:1\n172#2,9:323\n59#3,4:332\n63#3:337\n16#3:338\n64#3:339\n65#3:341\n20#3,2:431\n13402#4:336\n13403#4:340\n7#5:342\n7#5:344\n7#5:346\n7#5:348\n1#6:343\n1#6:345\n1#6:347\n1#6:349\n1#6:401\n1#6:406\n15#7,4:350\n15#7,4:354\n243#8,6:358\n705#8,4:397\n705#8,4:402\n243#8,6:407\n243#8,6:413\n243#8,6:419\n243#8,6:425\n1161#9,11:364\n1161#9,11:375\n1161#9,11:386\n*S KotlinDebug\n*F\n+ 1 VideoCollectFragment.kt\ncom/example/shortsky/modules/mine/VideoCollectFragment\n*L\n51#1:323,9\n162#1:332,4\n162#1:337\n162#1:338\n162#1:339\n162#1:341\n211#1:431,2\n162#1:336\n162#1:340\n226#1:342\n247#1:344\n262#1:346\n266#1:348\n226#1:343\n247#1:345\n262#1:347\n266#1:349\n135#1:401\n146#1:406\n70#1:350,4\n85#1:354,4\n89#1:358,6\n135#1:397,4\n146#1:402,4\n74#1:407,6\n75#1:413,6\n76#1:419,6\n77#1:425,6\n83#1:364,11\n101#1:375,11\n111#1:386,11\n*E\n"})
public final class x extends P3.d<p3> implements InterfaceC4521a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f38177G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(p.class), new v(this, 0), new w(this), new v(this, 1));
    public boolean H = true;

    @Override // v4.InterfaceC4521a
    public final void i() {
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        r3.d dVarN = fc.a.n(rv);
        if (dVarN.f36888D.size() > 0) {
            new C1045J(null, com.example.shortsky.common.language.e.a("remove_tips"), null, null, new r(this, 4), new E4.r(6, this, dVarN), 13).q();
        }
    }

    @Override // v4.InterfaceC4521a
    public final void j() {
        ShapeRecyclerView rv = ((p3) m()).f11478s;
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
        Object next;
        boolean z7 = false;
        if (!isResumed()) {
            return false;
        }
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        List listQ = fc.a.q(rv);
        if (listQ != null) {
            Iterator it = listQ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next instanceof VideoModel) {
                    break;
                }
            }
            obj = (VideoModel) (next instanceof VideoModel ? next : null);
        }
        if (obj != null) {
            ShapeRecyclerView rv2 = ((p3) m()).f11478s;
            Intrinsics.checkNotNullExpressionValue(rv2, "rv");
            fc.a.n(rv2).s(z3);
            if (!z3) {
                ShapeRecyclerView rv3 = ((p3) m()).f11478s;
                Intrinsics.checkNotNullExpressionValue(rv3, "rv");
                fc.a.n(rv3).c(false);
            }
            CollectAddModel collectAddModelU = u();
            if (collectAddModelU != null) {
                collectAddModelU.setShow(!z3);
            }
            CollectRecommendModel collectRecommendModelV = v();
            z7 = true;
            if (collectRecommendModelV != null) {
                collectRecommendModelV.setShow(!z3);
            }
        }
        return z7;
    }

    @Override // P3.d
    public final void l() {
        ShapeRecyclerView shapeRecyclerView = ((p3) m()).f11478s;
        HoverGridLayoutManager hoverGridLayoutManager = new HoverGridLayoutManager(requireContext(), 3);
        hoverGridLayoutManager.setSpanSizeLookup(new s(this));
        shapeRecyclerView.setLayoutManager(hoverGridLayoutManager);
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.m(rv, new C4524d(1));
        fc.a.C(rv, new q(this, 3));
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((p3) m()).f11477r;
        r block = new r(this, 3);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        pageRefreshLayout.D(new C4113f(18));
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final P3.e o() {
        return (p) this.f38177G.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        O3.d.a("list_native");
        super.onDestroy();
    }

    @Override // P3.d, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.n(rv).notifyDataSetChanged();
        w();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.video_collect_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new r(this, 1));
        Observable observable = LiveEventBus.get(new String[]{"collect_history"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        l0.f2296d.observe(getViewLifecycleOwner(), new A4.d(new r(this, 2)));
    }

    public final void t() {
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        r3.d dVarN = fc.a.n(rv);
        dVarN.s(false);
        dVarN.c(false);
        ((p) this.f38177G.getValue()).f38158c.setValue(Boolean.FALSE);
        CollectAddModel collectAddModelU = u();
        if (collectAddModelU != null) {
            collectAddModelU.setShow(true);
        }
        CollectRecommendModel collectRecommendModelV = v();
        if (collectRecommendModelV != null) {
            collectRecommendModelV.setShow(true);
        }
    }

    public final CollectAddModel u() {
        Object next;
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        List listQ = fc.a.q(rv);
        if (listQ == null) {
            return null;
        }
        Iterator it = listQ.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null ? next instanceof CollectAddModel : true) {
                break;
            }
        }
        return (CollectAddModel) (next instanceof CollectAddModel ? next : null);
    }

    public final CollectRecommendModel v() {
        Object next;
        ShapeRecyclerView rv = ((p3) m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        List listQ = fc.a.q(rv);
        if (listQ == null) {
            return null;
        }
        Iterator it = listQ.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null ? next instanceof CollectRecommendModel : true) {
                break;
            }
        }
        return (CollectRecommendModel) (next instanceof CollectRecommendModel ? next : null);
    }

    public final void w() {
        Object next;
        p pVar = (p) this.f38177G.getValue();
        ShapeRecyclerView rv = ((p3) m()).f11478s;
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
        if (pVar.f38163h != 0) {
            return;
        }
        pVar.f38159d.setValue(Boolean.valueOf(z3));
    }

    public final void x() {
        List list;
        if (v() != null || (list = (List) l0.f2296d.getValue()) == null || this.H || list.isEmpty()) {
            return;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "<this>");
        List listE1 = K9.t.e1(list2);
        Collections.shuffle(listE1);
        PageRefreshLayout.z(((p3) m()).f11477r, Yb.l.X(new CollectRecommendModel(K9.t.Z0(listE1, 6))), new C4524d(4));
    }
}
