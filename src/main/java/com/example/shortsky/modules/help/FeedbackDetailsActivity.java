package com.example.shortsky.modules.help;

import B4.d;
import D2.n;
import P3.c;
import Z6.a;
import android.widget.LinearLayout;
import android.widget.TextView;
import b4.AbstractC0898h0;
import ba.z;
import com.bumptech.glide.e;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import e4.C3355c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import o4.C4108a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/help/FeedbackDetailsActivity;", "LP3/c;", "Lb4/h0;", "<init>", "()V", "n7/c", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackDetailsActivity.kt\ncom/example/shortsky/modules/help/FeedbackDetailsActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 6 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n*L\n1#1,131:1\n14#2,11:132\n298#3,2:143\n13#4,6:145\n243#5,6:151\n243#5,6:175\n1161#6,11:157\n1147#6,7:168\n*S KotlinDebug\n*F\n+ 1 FeedbackDetailsActivity.kt\ncom/example/shortsky/modules/help/FeedbackDetailsActivity\n*L\n35#1:132,11\n97#1:143,2\n75#1:145,6\n78#1:151,6\n69#1:175,6\n72#1:157,11\n85#1:168,7\n*E\n"})
public final class FeedbackDetailsActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19324d = e.x(new C3355c(26));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z[] f19323f = {com.mbridge.msdk.video.bt.component.e.d(FeedbackDetailsActivity.class, "detailId", "getDetailId()I", 0)};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4041c f19322e = new C4041c();

    public static final void s(FeedbackDetailsActivity feedbackDetailsActivity, int i7) {
        String strA;
        ShapeTextView shapeTextView = ((AbstractC0898h0) feedbackDetailsActivity.j()).f11272w;
        if (i7 == 1) {
            strA = com.example.shortsky.common.language.e.a("feedback_reply_tip1");
        } else if (i7 != 3) {
            strA = com.example.shortsky.common.language.e.a("feedback_reply_tip2");
        } else {
            LinearLayout bottomLl = ((AbstractC0898h0) feedbackDetailsActivity.j()).f11267r;
            Intrinsics.checkNotNullExpressionValue(bottomLl, "bottomLl");
            bottomLl.setVisibility(8);
            strA = com.example.shortsky.common.language.e.a("feedback_reply_tip3");
        }
        shapeTextView.setText(strA);
    }

    @Override // P3.c
    public final void i() {
        c.q(this, ((AbstractC0898h0) j()).f11273x, 1);
        ((AbstractC0898h0) j()).f11273x.setOnTitleBarListener(new a(this, 28));
        ShapeTextView reply = ((AbstractC0898h0) j()).f11270u;
        Intrinsics.checkNotNullExpressionValue(reply, "reply");
        fc.a.A(reply, new C4108a(this, 0));
        TextView close = ((AbstractC0898h0) j()).f11268s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new C4108a(this, 1));
        ShapeRecyclerView rv = ((AbstractC0898h0) j()).f11271v;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        fc.a.C(rv, new d(21));
    }

    @Override // P3.c
    public final void k() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0898h0) j()).f11269t;
        C4108a block = new C4108a(this, 2);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.feedback_details_activity;
    }

    public final int t() {
        return ((Number) this.f19324d.b(this, f19323f[0])).intValue();
    }
}
