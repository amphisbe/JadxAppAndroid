package com.example.shortsky.modules.help;

import B4.d;
import M8.b;
import P3.c;
import P3.e;
import R0.G;
import b4.AbstractC0914l0;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import fc.a;
import i4.C3670a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o4.C4110c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/help/FeedbackHistoryActivity;", "LP3/c;", "Lb4/l0;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackHistoryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackHistoryActivity.kt\ncom/example/shortsky/modules/help/FeedbackHistoryActivity\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,97:1\n31#2,6:98\n13#2,6:104\n470#3:110\n243#4,6:111\n*S KotlinDebug\n*F\n+ 1 FeedbackHistoryActivity.kt\ncom/example/shortsky/modules/help/FeedbackHistoryActivity\n*L\n42#1:98,6\n43#1:104,6\n44#1:110\n46#1:111,6\n*E\n"})
public final class FeedbackHistoryActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19325d = 0;

    @Override // P3.c
    public final void i() {
        c.q(this, ((AbstractC0914l0) j()).f11395t, 1);
        ((AbstractC0914l0) j()).f11395t.setOnTitleBarListener(new G(this, 27));
        ShapeRecyclerView rv = ((AbstractC0914l0) j()).f11394s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.m(rv, new C3670a(23));
        a.C(rv, new C4110c(this, 0));
    }

    @Override // P3.c
    public final void k() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0914l0) j()).f11393r;
        A4.a block = new A4.a(this, 22);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        d block2 = new d(24);
        Intrinsics.checkNotNullParameter(block2, "block");
        StateLayout stateLayout = pageRefreshLayout.stateLayout;
        if (stateLayout != null) {
            Intrinsics.checkNotNullParameter(block2, "block");
            stateLayout.onLoading = block2;
        }
        pageRefreshLayout.D(new d(25));
        d block3 = new d(26);
        Intrinsics.checkNotNullParameter(block3, "block");
        StateLayout stateLayout2 = pageRefreshLayout.stateLayout;
        if (stateLayout2 != null) {
            Intrinsics.checkNotNullParameter(block3, "block");
            stateLayout2.onError = block3;
        }
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.feedback_history_activity;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // P3.c
    public final void o(boolean z3) {
        if (z3) {
            return;
        }
        PageRefreshLayout pageRefreshLayout = ((AbstractC0914l0) j()).f11393r;
        if (pageRefreshLayout.getState() == b.None) {
            pageRefreshLayout.v(b.Refreshing);
            pageRefreshLayout.E(pageRefreshLayout);
        }
    }
}
