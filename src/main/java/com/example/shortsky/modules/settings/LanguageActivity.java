package com.example.shortsky.modules.settings;

import A4.e;
import A4.f;
import A4.i;
import P3.c;
import b4.AbstractC0946t1;
import com.example.shortsky.Config;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/settings/LanguageActivity;", "LP3/c;", "Lb4/t1;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageActivity.kt\ncom/example/shortsky/modules/settings/LanguageActivity\n+ 2 DimensionsKtx.kt\ncom/example/shortsky/common/ktx/DimensionsKtxKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,66:1\n31#2,6:67\n13#2,6:73\n470#3:79\n243#4,6:80\n*S KotlinDebug\n*F\n+ 1 LanguageActivity.kt\ncom/example/shortsky/modules/settings/LanguageActivity\n*L\n35#1:67,6\n36#1:73,6\n37#1:79\n42#1:80,6\n*E\n"})
public final class LanguageActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19374d = 0;

    @Override // P3.c
    public final void i() {
        c.q(this, ((AbstractC0946t1) j()).f11569s, 1);
        ((AbstractC0946t1) j()).f11569s.setOnTitleBarListener(new i(this, 0));
        ShapeRecyclerView rvList = ((AbstractC0946t1) j()).f11568r;
        Intrinsics.checkNotNullExpressionValue(rvList, "rvList");
        a.v(rvList, 15);
        a.m(rvList, new e(0));
        a.C(rvList, new f(this, 0)).q(Config.INSTANCE.getLanguageList());
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.language_activity;
    }
}
