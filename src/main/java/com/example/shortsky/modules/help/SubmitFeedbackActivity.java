package com.example.shortsky.modules.help;

import D2.n;
import P3.c;
import R0.G;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelLazy;
import b4.X2;
import ba.z;
import com.bumptech.glide.e;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n6.C4034b;
import o4.C4116i;
import o4.C4117j;
import o4.C4118k;
import o4.C4119l;
import o4.C4120m;
import o4.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/help/SubmitFeedbackActivity;", "LP3/c;", "Lb4/X2;", "<init>", "()V", "n6/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubmitFeedbackActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubmitFeedbackActivity.kt\ncom/example/shortsky/modules/help/SubmitFeedbackActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,120:1\n75#2,13:121\n14#3,11:134\n256#4,2:145\n256#4,2:147\n243#5,6:149\n*S KotlinDebug\n*F\n+ 1 SubmitFeedbackActivity.kt\ncom/example/shortsky/modules/help/SubmitFeedbackActivity\n*L\n28#1:121,13\n30#1:134,11\n48#1:145,2\n88#1:147,2\n80#1:149,6\n*E\n"})
public final class SubmitFeedbackActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19333d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(q.class), new C4120m(this, 0), new C4119l(this), new C4120m(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19334e = e.x(new C4118k(0));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19332g = {com.mbridge.msdk.video.bt.component.e.d(SubmitFeedbackActivity.class, "parentId", "getParentId()I", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4034b f19331f = new C4034b();

    @Override // P3.c
    public final void i() {
        c.q(this, ((X2) j()).f11065w, 1);
        if (((Number) this.f19334e.b(this, f19332g[0])).intValue() != 0) {
            ((X2) j()).f11065w.setTitle(com.example.shortsky.common.language.e.a("reply"));
            TextView contentTitle = ((X2) j()).f11062t;
            Intrinsics.checkNotNullExpressionValue(contentTitle, "contentTitle");
            contentTitle.setVisibility(8);
            ((X2) j()).f11061s.setHint(com.example.shortsky.common.language.e.a("feedback_reply_content"));
        }
        ((X2) j()).f11065w.setOnTitleBarListener(new G(this, 28));
        ImageView add = ((X2) j()).f11060r;
        Intrinsics.checkNotNullExpressionValue(add, "add");
        a.A(add, new C4116i(this, 0));
        ShapeTextView submit = ((X2) j()).f11064v;
        Intrinsics.checkNotNullExpressionValue(submit, "submit");
        a.A(submit, new C4116i(this, 1));
        RecyclerView rv = ((X2) j()).f11063u;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 14);
        a.C(rv, new C4117j(this, 0)).q(l().f35473d);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final int m() {
        return R.layout.submit_feedback_activity;
    }

    @Override // P3.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final q l() {
        return (q) this.f19333d.getValue();
    }
}
