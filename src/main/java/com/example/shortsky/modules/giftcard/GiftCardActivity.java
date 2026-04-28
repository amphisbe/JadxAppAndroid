package com.example.shortsky.modules.giftcard;

import B4.d;
import P3.c;
import P3.e;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.AbstractC0934q0;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import d4.C3303a;
import fc.a;
import i4.C3670a;
import k4.C3760a;
import k4.C3761b;
import k4.C3763d;
import k4.C3764e;
import k4.C3765f;
import k4.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/giftcard/GiftCardActivity;", "LP3/c;", "Lb4/q0;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGiftCardActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCardActivity.kt\ncom/example/shortsky/modules/giftcard/GiftCardActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 4 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,119:1\n75#2,13:120\n24#3:133\n137#3,3:134\n25#3,3:137\n13#4,6:140\n243#5,6:146\n*S KotlinDebug\n*F\n+ 1 GiftCardActivity.kt\ncom/example/shortsky/modules/giftcard/GiftCardActivity\n*L\n32#1:120,13\n45#1:133\n45#1:134,3\n45#1:137,3\n49#1:140,6\n53#1:146,6\n*E\n"})
public final class GiftCardActivity extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19290e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19291d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(y.class), new C3765f(this, 0), new C3764e(this), new C3765f(this, 1));

    @Override // P3.c
    public final void i() {
        p(((AbstractC0934q0) j()).f11485v, false);
        ((AbstractC0934q0) j()).f11485v.setOnTitleBarListener(new C3303a(this, 11));
        LinearLayout llCoin = ((AbstractC0934q0) j()).f11482s;
        Intrinsics.checkNotNullExpressionValue(llCoin, "llCoin");
        a.A(llCoin, new C3761b(this, 1));
        RecyclerView rv = ((AbstractC0934q0) j()).f11483t;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.s(rv, 2, 14);
        a.m(rv, new C3670a(6));
        a.C(rv, new C3760a(this, 1));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((AbstractC0934q0) j()).f11484u;
        C3760a block = new C3760a(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
        StateLayout stateLayout2 = ((AbstractC0934q0) j()).f11481r;
        d block2 = new d(18);
        stateLayout2.getClass();
        Intrinsics.checkNotNullParameter(block2, "block");
        stateLayout2.onEmpty = block2;
    }

    @Override // P3.c
    public final e l() {
        return (y) this.f19291d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.gift_card_activity;
    }

    @Override // P3.c
    public final void n() {
        ((y) this.f19291d.getValue()).f33872c.observe(this, new A4.d(new C3761b(this, 0)));
    }

    @Override // P3.c
    public final void o(boolean z3) {
        if (z3) {
            return;
        }
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C3763d(this, null), 3);
    }
}
