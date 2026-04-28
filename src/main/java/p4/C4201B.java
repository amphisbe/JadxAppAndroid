package p4;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.view.ViewModelLazy;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0904i2;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.TodaySignNotifyData;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import e4.C3353a;
import e4.C3357e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: p4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lp4/B;", "LP3/d;", "Lb4/i2;", "<init>", "()V", "e4/a", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendedFragment.kt\ncom/example/shortsky/modules/home/RecommendedFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 RxHttpKtx.kt\ncom/example/shortsky/common/net/ktx/RxHttpKtxKt\n+ 6 RxHttpExtension.kt\nrxhttp/wrapper/param/RxHttpExtensionKt\n+ 7 Utils.kt\nrxhttp/wrapper/utils/Utils\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n*L\n1#1,209:1\n106#2,15:210\n59#3,4:225\n63#3:230\n16#3:231\n64#3:232\n65#3:234\n59#3,4:235\n63#3:240\n16#3:241\n64#3:242\n65#3:244\n13402#4:229\n13403#4:233\n13402#4:239\n13403#4:243\n48#5,18:245\n66#5,2:265\n16#6:263\n85#7:264\n1557#8:267\n1628#8,3:268\n42#9:271\n143#9:272\n137#9,3:273\n43#9,2:276\n*S KotlinDebug\n*F\n+ 1 RecommendedFragment.kt\ncom/example/shortsky/modules/home/RecommendedFragment\n*L\n37#1:210,15\n102#1:225,4\n102#1:230\n102#1:231\n102#1:232\n102#1:234\n106#1:235,4\n106#1:240\n106#1:241\n106#1:242\n106#1:244\n102#1:229\n102#1:233\n106#1:239\n106#1:243\n162#1:245,18\n162#1:265,2\n162#1:263\n162#1:264\n165#1:267\n165#1:268,3\n52#1:271\n52#1:272\n52#1:273,3\n52#1:276,2\n*E\n"})
public final class C4201B extends P3.d<AbstractC0904i2> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ViewModelLazy f35972G;
    public C3353a H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f35973I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f35974J;

    public C4201B() {
        J9.g gVarK = C8.a.k(J9.h.f4469c, new Ab.f(new Ab.f(this, 28), 29));
        this.f35972G = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C4202C.class), new C3357e(gVarK, 5), new C4200A(this, gVarK), new z(gVarK));
        this.f35973I = 1;
        this.f35974J = true;
    }

    @Override // P3.d
    public final void l() {
        P3.d.s(this, null, 3);
        LinearLayout topBar = ((AbstractC0904i2) m()).f11321u;
        Intrinsics.checkNotNullExpressionValue(topBar, "topBar");
        fc.a.B(topBar);
        ImageView search = ((AbstractC0904i2) m()).f11320t;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        fc.a.A(search, new w(this, 2));
        FrameLayout giftBox = ((AbstractC0904i2) m()).f11318r;
        Intrinsics.checkNotNullExpressionValue(giftBox, "giftBox");
        fc.a.A(giftBox, new w(this, 3));
        Intrinsics.checkNotNullParameter(this, "fragment");
        C3353a c3353a = new C3353a(this);
        c3353a.f31413s = K9.w.f4882a;
        this.H = c3353a;
        ViewPager2 viewPager2 = ((AbstractC0904i2) m()).f11322v;
        viewPager2.setOrientation(1);
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(this.H);
        viewPager2.registerOnPageChangeCallback(new x());
    }

    @Override // P3.d
    public final void n() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0904i2) m()).f11319s;
        w block = new w(this, 4);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.d
    public final P3.e o() {
        return (C4202C) this.f35972G.getValue();
    }

    @Override // P3.d
    public final int p() {
        return R.layout.recommended_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new w(this, 0));
        Observable observable = LiveEventBus.get(new String[]{"today_sign"}[0], TodaySignNotifyData.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        T3.f fVar2 = new T3.f(1, new w(this, 1));
        Observable observable2 = LiveEventBus.get(new String[]{"recommend_next"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observe(getViewLifecycleOwner(), fVar2);
    }
}
