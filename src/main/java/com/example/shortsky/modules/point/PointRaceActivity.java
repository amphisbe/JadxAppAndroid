package com.example.shortsky.modules.point;

import A4.d;
import P3.c;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import b4.U1;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import o4.C4113f;
import ob.AbstractC4133C;
import v4.C4524d;
import w4.C4559b;
import w4.C4560c;
import w4.f;
import w4.g;
import w4.h;
import w4.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/point/PointRaceActivity;", "LP3/c;", "Lb4/U1;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointRaceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointRaceActivity.kt\ncom/example/shortsky/modules/point/PointRaceActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 5 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 6 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,161:1\n75#2,13:162\n24#3:175\n137#3,3:176\n25#3,3:179\n243#4,6:182\n243#4,6:201\n31#5,6:188\n13#5,6:194\n470#6:200\n*S KotlinDebug\n*F\n+ 1 PointRaceActivity.kt\ncom/example/shortsky/modules/point/PointRaceActivity\n*L\n35#1:162,13\n107#1:175\n107#1:176,3\n107#1:179,3\n84#1:182,6\n131#1:201,6\n127#1:188,6\n128#1:194,6\n129#1:200\n*E\n"})
public final class PointRaceActivity extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19356e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19357d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(l.class), new h(this, 0), new g(this), new h(this, 1));

    @Override // P3.c
    public final void i() {
        c.q(this, ((U1) j()).f11002z, 1);
        ((U1) j()).f11002z.setOnTitleBarListener(new o7.h(this, 10));
        TextView rule = ((U1) j()).f10998v;
        Intrinsics.checkNotNullExpressionValue(rule, "rule");
        a.A(rule, new C4560c(this, 1));
        ImageView pointsGetRule = ((U1) j()).f10995s;
        Intrinsics.checkNotNullExpressionValue(pointsGetRule, "pointsGetRule");
        a.A(pointsGetRule, new C4560c(this, 2));
        LinearLayout rewardsRecord = ((U1) j()).f10997u;
        Intrinsics.checkNotNullExpressionValue(rewardsRecord, "rewardsRecord");
        a.A(rewardsRecord, new C4560c(this, 3));
        LinearLayout myPoints = ((U1) j()).f10994r;
        Intrinsics.checkNotNullExpressionValue(myPoints, "myPoints");
        a.A(myPoints, new C4560c(this, 4));
        RecyclerView taskRv = ((U1) j()).f11001y;
        Intrinsics.checkNotNullExpressionValue(taskRv, "taskRv");
        a.v(taskRv, 11);
        a.C(taskRv, new C4559b(this, 1));
        RecyclerView rv = ((U1) j()).f10999w;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 11);
        a.m(rv, new C4524d(7));
        a.C(rv, new C4113f(22));
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((U1) j()).f11000x;
        C4559b block = new C4559b(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final int m() {
        return R.layout.point_race_activity;
    }

    @Override // P3.c
    public final void n() {
        l().f38516r.observe(this, new d(new C4560c(this, 0)));
    }

    @Override // P3.c
    public final void o(boolean z3) {
        if (z3) {
            return;
        }
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new f(this, null), 3);
    }

    @Override // P3.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final l l() {
        return (l) this.f19357d.getValue();
    }
}
