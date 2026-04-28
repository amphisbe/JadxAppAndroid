package com.example.shortsky.modules.withdraw;

import A4.d;
import B4.e;
import D4.g;
import D4.h;
import D4.i;
import D4.l;
import E4.b0;
import P3.c;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.z3;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import fc.a;
import k4.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/withdraw/WithdrawActivity;", "LP3/c;", "Lb4/z3;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWithdrawActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithdrawActivity.kt\ncom/example/shortsky/modules/withdraw/WithdrawActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,220:1\n75#2,13:221\n75#2,13:234\n13#3,6:247\n230#4,2:253\n1863#4,2:261\n243#5,6:255\n243#5,6:263\n*S KotlinDebug\n*F\n+ 1 WithdrawActivity.kt\ncom/example/shortsky/modules/withdraw/WithdrawActivity\n*L\n40#1:221,13\n42#1:234,13\n74#1:247,6\n92#1:253,2\n105#1:261,2\n80#1:255,6\n102#1:263,6\n*E\n"})
public final class WithdrawActivity extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f19380f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19381d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(l.class), new h(this, 0), new g(this), new h(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewModelLazy f19382e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(w.class), new h(this, 2), new i(this), new h(this, 3));

    @Override // P3.c
    public final void i() {
        c.q(this, ((z3) j()).f11738v, 1);
        ((z3) j()).f11738v.setOnTitleBarListener(new A4.i(this, 5));
        ImageView record = ((z3) j()).f11734r;
        Intrinsics.checkNotNullExpressionValue(record, "record");
        a.A(record, new D4.c(this, 2));
        TextView withdrawBtn = ((z3) j()).f11740x;
        Intrinsics.checkNotNullExpressionValue(withdrawBtn, "withdrawBtn");
        a.A(withdrawBtn, new D4.c(this, 3));
        ((z3) j()).f11739w.setOnClickListener(new e(this, 1));
        RecyclerView rv = ((z3) j()).f11735s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.s(rv, 2, 6);
        a.m(rv, new A4.e(6));
        a.C(rv, new D4.a(this, 1));
        RecyclerView rvType = ((z3) j()).f11736t;
        Intrinsics.checkNotNullExpressionValue(rvType, "rvType");
        a.v(rvType, 11);
        a.C(rvType, new D4.a(this, 2));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((z3) j()).f11737u;
        D4.a block = new D4.a(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final int m() {
        return R.layout.withdraw_activity;
    }

    @Override // P3.c
    public final void n() {
        b0.f2235d.observe(this, new d(new D4.c(this, 1)));
    }

    @Override // P3.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final l l() {
        return (l) this.f19381d.getValue();
    }
}
