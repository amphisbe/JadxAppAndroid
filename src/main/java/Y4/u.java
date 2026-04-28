package y4;

import E4.b0;
import T3.D;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0963x2;
import com.example.shortsky.model.TopTabModel;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.ss.texturerender.TextureRenderKeys;
import e4.C3353a;
import i4.C3677h;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import net.lucode.hackware.magicindicator.MagicIndicator;
import o4.C4118k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ly4/u;", "LP3/d;", "Lb4/x2;", "<init>", "()V", "n7/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardsInviteFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardsInviteFragment.kt\ncom/example/shortsky/modules/rewards/RewardsInviteFragment\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n54#2,12:128\n54#2,12:140\n256#3,2:152\n59#4,4:154\n63#4:159\n16#4:160\n64#4:161\n65#4:163\n71#4,4:164\n75#4:169\n16#4:170\n76#4:171\n77#4:173\n13402#5:158\n13403#5:162\n13402#5:168\n13403#5:172\n*S KotlinDebug\n*F\n+ 1 RewardsInviteFragment.kt\ncom/example/shortsky/modules/rewards/RewardsInviteFragment\n*L\n31#1:128,12\n32#1:140,12\n54#1:152,2\n98#1:154,4\n98#1:159\n98#1:160\n98#1:161\n98#1:163\n104#1:164,4\n104#1:169\n104#1:170\n104#1:171\n104#1:173\n98#1:158\n98#1:162\n104#1:168\n104#1:172\n*E\n"})
public final class u extends P3.d<AbstractC0963x2> {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public ArrayList f39390G = new ArrayList();
    public final D2.n H = com.bumptech.glide.e.x(new C4118k(14));

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final D2.n f39391I = com.bumptech.glide.e.x(new C4118k(15));

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f39389K = {com.mbridge.msdk.video.bt.component.e.d(u.class, TextureRenderKeys.KEY_IS_INDEX, "getIndex()I", 0), com.mbridge.msdk.video.bt.component.e.d(u.class, "showBack", "getShowBack()Z", 0)};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C4041c f39388J = new C4041c();

    @Override // P3.d
    public final void l() {
        LinearLayout rootLl = ((AbstractC0963x2) m()).f11679s;
        Intrinsics.checkNotNullExpressionValue(rootLl, "rootLl");
        fc.a.B(rootLl);
        ImageView back = ((AbstractC0963x2) m()).f11678r;
        Intrinsics.checkNotNullExpressionValue(back, "back");
        ba.z[] zVarArr = f39389K;
        back.setVisibility(((Boolean) this.f39391I.b(this, zVarArr[1])).booleanValue() ? 0 : 8);
        ImageView back2 = ((AbstractC0963x2) m()).f11678r;
        Intrinsics.checkNotNullExpressionValue(back2, "back");
        fc.a.A(back2, new t(this, 3));
        this.f39390G = K9.p.h0(new TopTabModel(com.example.shortsky.common.language.e.a("app_ui_invite"), new C3677h(22), null, 4, null), new TopTabModel(com.example.shortsky.common.language.e.a("reward"), new C3677h(23), ""));
        ViewPager2 viewPager2 = ((AbstractC0963x2) m()).f11681u;
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(new C3353a(this, 4));
        ViewPager2 vp2 = ((AbstractC0963x2) m()).f11681u;
        Intrinsics.checkNotNullExpressionValue(vp2, "vp2");
        D.a(vp2);
        MagicIndicator topIndicator = ((AbstractC0963x2) m()).f11680t;
        Intrinsics.checkNotNullExpressionValue(topIndicator, "topIndicator");
        ArrayList arrayList = this.f39390G;
        ViewPager2 vp22 = ((AbstractC0963x2) m()).f11681u;
        Intrinsics.checkNotNullExpressionValue(vp22, "vp2");
        T3.t.b(topIndicator, arrayList, vp22);
        ((AbstractC0963x2) m()).f11681u.setCurrentItem(((Number) this.H.b(this, zVarArr[0])).intValue(), false);
    }

    @Override // P3.d
    public final void n() {
    }

    @Override // P3.d
    public final P3.e o() {
        return null;
    }

    @Override // P3.d
    public final int p() {
        return R.layout.rewards_invite_fragment;
    }

    @Override // P3.d
    public final void q() {
        T3.f fVar = new T3.f(1, new t(this, 0));
        Observable observable = LiveEventBus.get(new String[]{"task_reward_tag"}[0], String.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(getViewLifecycleOwner(), fVar);
        T3.f fVar2 = new T3.f(3, new t(this, 1));
        Observable observable2 = LiveEventBus.get(new String[]{"jump_invite_page_index"}[0], Integer.class);
        Intrinsics.checkNotNullExpressionValue(observable2, "get(...)");
        observable2.observeSticky(getViewLifecycleOwner(), fVar2);
        b0.f2235d.observe(getViewLifecycleOwner(), new A4.d(new t(this, 2)));
    }
}
