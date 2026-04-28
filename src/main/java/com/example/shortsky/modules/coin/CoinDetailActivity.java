package com.example.shortsky.modules.coin;

import D2.n;
import E4.C0405c;
import E4.b0;
import K9.p;
import Lb.b;
import P3.c;
import T3.D;
import T3.q;
import T3.t;
import Z6.a;
import android.graphics.Color;
import android.widget.TextView;
import androidx.view.LifecycleOwnerKt;
import androidx.viewpager2.widget.ViewPager2;
import b4.AbstractC0856H;
import ba.z;
import com.bumptech.glide.e;
import com.example.shortsky.model.TopTabModel;
import com.facebook.appevents.i;
import com.formal.shortsky.R;
import e4.C3353a;
import e4.C3354b;
import e4.C3355c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.MagicIndicator;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/coin/CoinDetailActivity;", "LP3/c;", "Lb4/H;", "<init>", "()V", "N6/e", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoinDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoinDetailActivity.kt\ncom/example/shortsky/modules/coin/CoinDetailActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,118:1\n14#2,11:119\n256#3,2:130\n*S KotlinDebug\n*F\n+ 1 CoinDetailActivity.kt\ncom/example/shortsky/modules/coin/CoinDetailActivity\n*L\n34#1:119,11\n114#1:130,2\n*E\n"})
public final class CoinDetailActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19261d = e.x(new C3355c(0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f19262e = p.h0(new TopTabModel(com.example.shortsky.common.language.e.a("coin_record"), new C0405c(22), null, 4, null));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19260g = {com.mbridge.msdk.video.bt.component.e.d(CoinDetailActivity.class, "openExchangeItem", "getOpenExchangeItem()Ljava/lang/Boolean;", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N6.e f19259f = new N6.e(24);

    @Override // P3.c
    public final void i() {
        p(((AbstractC0856H) j()).f10761t, false);
        b0 b0Var = b0.f2232a;
        boolean z3 = b0.f2233b.getShowTx() == 1;
        ArrayList titles = this.f19262e;
        if (z3 && !b0.k()) {
            titles.add(new TopTabModel(com.example.shortsky.common.language.e.a("record_withdraw"), new C0405c(23), null, 4, null));
        }
        ((AbstractC0856H) j()).f10761t.setOnTitleBarListener(new a(this, 10));
        ((AbstractC0856H) j()).f10761t.setTitle(com.example.shortsky.common.language.e.a("coin_details"));
        ViewPager2 viewPager2 = ((AbstractC0856H) j()).f10764w;
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(new C3353a(this, 0));
        ViewPager2 vp2 = ((AbstractC0856H) j()).f10764w;
        Intrinsics.checkNotNullExpressionValue(vp2, "vp2");
        D.a(vp2);
        MagicIndicator indicator = ((AbstractC0856H) j()).f10759r;
        Intrinsics.checkNotNullExpressionValue(indicator, "indicator");
        ViewPager2 vp = ((AbstractC0856H) j()).f10764w;
        Intrinsics.checkNotNullExpressionValue(vp, "vp2");
        int color = Color.parseColor("#B7B7B7");
        int color2 = Color.parseColor("#FFFFFF");
        Intrinsics.checkNotNullParameter(indicator, "<this>");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(vp, "vp");
        b bVar = new b(indicator.getContext());
        bVar.setAdapter(new q(titles, 18, 16, color, color2, vp));
        indicator.setNavigator(bVar);
        t.a(indicator, vp);
        if (!Intrinsics.areEqual((Boolean) this.f19261d.b(this, f19260g[0]), Boolean.TRUE) || titles.size() <= 1) {
            return;
        }
        ((AbstractC0856H) j()).f10764w.setCurrentItem(1);
    }

    @Override // P3.c
    public final void k() {
        s();
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C3354b(this, null), 3);
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.coin_detail_activity;
    }

    public final void s() {
        TextView textView = ((AbstractC0856H) j()).f10762u;
        b0 b0Var = b0.f2232a;
        textView.setText(b0.g().getJinbi());
        ((AbstractC0856H) j()).f10763v.setText("≈" + b0.g().getExchangeMoneyFmt());
        TextView tvCoinStr = ((AbstractC0856H) j()).f10763v;
        Intrinsics.checkNotNullExpressionValue(tvCoinStr, "tvCoinStr");
        tvCoinStr.setVisibility((!(b0.f2233b.getShowTx() == 1) || i.D(b0.g().getJinbi()) <= 0) ? 8 : 0);
    }
}
