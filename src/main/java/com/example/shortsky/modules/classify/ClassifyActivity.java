package com.example.shortsky.modules.classify;

import A4.f;
import B4.d;
import K9.p;
import K9.t;
import K9.w;
import P3.c;
import P3.e;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0851C;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.model.ClassifyTabModel;
import com.formal.shortsky.R;
import d4.C3303a;
import fc.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/classify/ClassifyActivity;", "LP3/c;", "Lb4/C;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClassifyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassifyActivity.kt\ncom/example/shortsky/modules/classify/ClassifyActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,249:1\n1557#2:250\n1628#2,3:251\n1557#2:254\n1628#2,3:255\n1557#2:258\n1628#2,3:259\n774#2:280\n865#2,2:281\n1557#2:283\n1628#2,3:284\n1557#2:287\n1628#2,3:288\n1872#2,3:291\n1863#2,2:294\n13#3,6:262\n243#4,6:268\n243#4,6:274\n*S KotlinDebug\n*F\n+ 1 ClassifyActivity.kt\ncom/example/shortsky/modules/classify/ClassifyActivity\n*L\n202#1:250\n202#1:251,3\n206#1:254\n206#1:255,3\n209#1:258\n209#1:259,3\n219#1:280\n219#1:281,2\n221#1:283\n221#1:284,3\n225#1:287\n225#1:288,3\n227#1:291,3\n234#1:294,2\n74#1:262,6\n81#1:268,6\n116#1:274,6\n*E\n"})
public final class ClassifyActivity extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f19256f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f19257d = p.f0(new ClassifyTabModel(-2, "新剧", false, false, false, 28, null), new ClassifyTabModel(-1, "热门", false, false, false, 28, null), new ClassifyTabModel(1, "男频", false, false, false, 28, null), new ClassifyTabModel(2, "女频", false, false, false, 28, null), new ClassifyTabModel(3, "都市", false, false, false, 28, null), new ClassifyTabModel(4, "悬疑", false, false, false, 28, null), new ClassifyTabModel(5, "现言", false, false, false, 28, null), new ClassifyTabModel(6, "古言", false, false, false, 28, null), new ClassifyTabModel(7, "军事", false, false, false, 28, null), new ClassifyTabModel(8, "玄幻", false, false, false, 28, null), new ClassifyTabModel(9, "热血", false, false, false, 28, null), new ClassifyTabModel(10, "历史", false, false, false, 28, null), new ClassifyTabModel(11, "喜剧", false, false, false, 28, null), new ClassifyTabModel(12, "动作", false, false, false, 28, null), new ClassifyTabModel(13, "二次元", false, false, false, 28, null), new ClassifyTabModel(14, "其他", false, false, false, 28, null));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f19258e = w.f4882a;

    @Override // P3.c
    public final void i() {
        p(((AbstractC0851C) j()).f10614u, false);
        ((AbstractC0851C) j()).f10614u.setOnTitleBarListener(new C3303a(this, 0));
        RecyclerView tabRv = ((AbstractC0851C) j()).f10613t;
        Intrinsics.checkNotNullExpressionValue(tabRv, "tabRv");
        a.s(tabRv, 4, 14);
        a.m(tabRv, new W3.a(17));
        a.C(tabRv, new f(this, 5)).q(t.R0(t.Z0(this.f19257d, 7), new ClassifyTabModel(0L, "更多", false, true, false, 20, null)));
        RecyclerView tabRv2 = ((AbstractC0851C) j()).f10613t;
        Intrinsics.checkNotNullExpressionValue(tabRv2, "tabRv");
        a.n(tabRv2).p(0, true);
        RecyclerView rv = ((AbstractC0851C) j()).f10612s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.C(rv, new d(10));
    }

    @Override // P3.c
    public final void k() {
        PageRefreshLayout pageRefreshLayout = ((AbstractC0851C) j()).f10611r;
        A4.a block = new A4.a(this, 7);
        pageRefreshLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        pageRefreshLayout.f19157Z0 = block;
        PageRefreshLayout.L(pageRefreshLayout, null, 3);
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.classify_activity;
    }
}
