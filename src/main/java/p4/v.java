package p4;

import T3.D;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import androidx.viewpager2.widget.ViewPager2;
import b4.F1;
import com.example.shortsky.data.TodaySignNotifyData;
import com.example.shortsky.model.TopTabModel;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.ss.texturerender.TextureRenderKeys;
import e4.C3353a;
import f4.C3437C;
import i4.C3677h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4040b;
import net.lucode.hackware.magicindicator.MagicIndicator;
import o4.C4118k;
import v4.InterfaceC4521a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lp4/v;", "LP3/d;", "Lb4/F1;", "<init>", "()V", "n7/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayListFragment.kt\ncom/example/shortsky/modules/home/PlayListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n*L\n1#1,196:1\n172#2,9:197\n54#3,12:206\n54#3,12:218\n256#4,2:230\n256#4,2:242\n256#4,2:244\n59#5,4:232\n63#5:237\n16#5:238\n64#5:239\n65#5:241\n20#5,2:253\n13402#6:236\n13403#6:240\n42#7:246\n143#7:247\n137#7,3:248\n43#7,2:251\n*S KotlinDebug\n*F\n+ 1 PlayListFragment.kt\ncom/example/shortsky/modules/home/PlayListFragment\n*L\n37#1:197,9\n41#1:206,12\n42#1:218,12\n64#1:230,2\n174#1:242,2\n179#1:244,2\n157#1:232,4\n157#1:237\n157#1:238\n157#1:239\n157#1:241\n140#1:253,2\n157#1:236\n157#1:240\n82#1:246\n82#1:247\n82#1:248,3\n82#1:251,2\n*E\n"})
public final class v extends P3.d<F1> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f36015G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(v4.p.class), new t(this, 0), new u(this), new t(this, 1));
    public ArrayList H = new ArrayList();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final D2.n f36016I = com.bumptech.glide.e.x(new C4118k(1));

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final D2.n f36017J = com.bumptech.glide.e.x(new C4118k(2));

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f36014L = {com.mbridge.msdk.video.bt.component.e.d(v.class, TextureRenderKeys.KEY_IS_INDEX, "getIndex()I", 0), com.mbridge.msdk.video.bt.component.e.d(v.class, "showBack", "getShowBack()Z", 0)};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C4040b f36013K = new C4040b();

    @Override // P3.d
    public final void l() {
        FrameLayout top = ((F1) m()).f10683A;
        Intrinsics.checkNotNullExpressionValue(top, "top");
        fc.a.B(top);
        ImageView back = ((F1) m()).f10687r;
        Intrinsics.checkNotNullExpressionValue(back, "back");
        ba.z[] zVarArr = f36014L;
        back.setVisibility(((Boolean) this.f36017J.b(this, zVarArr[1])).booleanValue() ? 0 : 8);
        ImageView back2 = ((F1) m()).f10687r;
        Intrinsics.checkNotNullExpressionValue(back2, "back");
        fc.a.A(back2, new r(this, 7));
        this.H = K9.p.h0(new TopTabModel(com.example.shortsky.common.language.e.a("list_my"), new C3677h(5), null, 4, null), new TopTabModel(com.example.shortsky.common.language.e.a("watch_history"), new C3677h(6), null, 4, null));
        ImageView search = ((F1) m()).f10695z;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        fc.a.A(search, new r(this, 8));
        FrameLayout giftBox = ((F1) m()).f10693x;
        Intrinsics.checkNotNullExpressionValue(giftBox, "giftBox");
        fc.a.A(giftBox, new r(this, 9));
        ImageView edit = ((F1) m()).f10692w;
        Intrinsics.checkNotNullExpressionValue(edit, "edit");
        fc.a.A(edit, new r(this, 10));
        TextView cancel = ((F1) m()).f10688s;
        Intrinsics.checkNotNullExpressionValue(cancel, "cancel");
        fc.a.A(cancel, new r(this, 1));
        LinearLayout delete = ((F1) m()).f10691v;
        Intrinsics.checkNotNullExpressionValue(delete, "delete");
        fc.a.A(delete, new r(this, 2));
        TextView chooseAll = ((F1) m()).f10689t;
        Intrinsics.checkNotNullExpressionValue(chooseAll, "chooseAll");
        fc.a.A(chooseAll, new r(this, 3));
        ViewPager2 viewPager2 = ((F1) m()).f10685C;
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(new C3353a(this, 1));
        viewPager2.registerOnPageChangeCallback(new s(this));
        ViewPager2 vp2 = ((F1) m()).f10685C;
        Intrinsics.checkNotNullExpressionValue(vp2, "vp2");
        D.a(vp2);
        MagicIndicator topIndicator = ((F1) m()).f10684B;
        Intrinsics.checkNotNullExpressionValue(topIndicator, "topIndicator");
        ArrayList arrayList = this.H;
        ViewPager2 vp22 = ((F1) m()).f10685C;
        Intrinsics.checkNotNullExpressionValue(vp22, "vp2");
        T3.t.b(topIndicator, arrayList, vp22);
        ((F1) m()).f10685C.setCurrentItem(((Number) this.f36016I.b(this, zVarArr[0])).intValue(), false);
    }

    @Override // P3.d
    public final void n() {
    }

    @Override // P3.d
    public final int p() {
        return R.layout.play_list_fragment;
    }

    @Override // P3.d
    public final void q() {
        o().f38158c.observe(getViewLifecycleOwner(), new C3437C(3, new r(this, 0)));
        o().f38161f.observe(getViewLifecycleOwner(), new C3437C(3, new r(this, 4)));
        t4.h.f37451c.observe(getViewLifecycleOwner(), new C3437C(3, new r(this, 5)));
        T3.f fVar = new T3.f(1, new r(this, 6));
        Observable observable = LiveEventBus.get(new String[]{"today_sign"}[0], TodaySignNotifyData.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
    }

    @Override // P3.d
    public final void r(boolean z3) {
        t4.h hVar = t4.h.f37449a;
        LinearLayout rightLayout = ((F1) m()).f10694y;
        Intrinsics.checkNotNullExpressionValue(rightLayout, "rightLayout");
        t4.h.a(rightLayout, (List) t4.h.f37451c.getValue(), "favorite");
    }

    public final InterfaceC4521a t() {
        Fragment fragmentD;
        ViewPager2 vp2 = ((F1) m()).f10685C;
        Intrinsics.checkNotNullExpressionValue(vp2, "vp2");
        AbstractC0766i0 fragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(fragmentManager, "getChildFragmentManager(...)");
        Intrinsics.checkNotNullParameter(vp2, "<this>");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        int currentItem = vp2.getCurrentItem();
        Intrinsics.checkNotNullParameter(vp2, "<this>");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        try {
            RecyclerView.Adapter adapter = vp2.getAdapter();
            fragmentD = fragmentManager.D("f" + (adapter != null ? Long.valueOf(adapter.getItemId(currentItem)) : null));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (fragmentD == null) {
            fragmentD = null;
        }
        if (fragmentD instanceof InterfaceC4521a) {
            return (InterfaceC4521a) fragmentD;
        }
        return null;
    }

    @Override // P3.d
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final v4.p o() {
        return (v4.p) this.f36015G.getValue();
    }
}
