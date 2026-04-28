package com.example.shortsky.modules.vip;

import A4.d;
import A4.e;
import E4.b0;
import P3.c;
import android.widget.LinearLayout;
import b4.v3;
import com.formal.shortsky.R;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/vip/VipStateActivity;", "LP3/c;", "Lb4/v3;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVipStateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipStateActivity.kt\ncom/example/shortsky/modules/vip/VipStateActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,55:1\n256#2,2:56\n256#2,2:58\n*S KotlinDebug\n*F\n+ 1 VipStateActivity.kt\ncom/example/shortsky/modules/vip/VipStateActivity\n*L\n41#1:56,2\n42#1:58,2\n*E\n"})
public final class VipStateActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19379d = 0;

    @Override // P3.c
    public final void i() {
        c.q(this, ((v3) j()).f11627t, 1);
        ((v3) j()).f11627t.setOnTitleBarListener(new V6.c(this, 3));
        LinearLayout vipDescription = ((v3) j()).f11628u;
        Intrinsics.checkNotNullExpressionValue(vipDescription, "vipDescription");
        a.A(vipDescription, new e(5));
        LinearLayout renewType = ((v3) j()).f11625r;
        Intrinsics.checkNotNullExpressionValue(renewType, "renewType");
        b0 b0Var = b0.f2232a;
        renewType.setVisibility(b0.m() ? 0 : 8);
        LinearLayout vipDescription2 = ((v3) j()).f11628u;
        Intrinsics.checkNotNullExpressionValue(vipDescription2, "vipDescription");
        vipDescription2.setVisibility(b0.m() ? 0 : 8);
    }

    @Override // P3.c
    public final void k() {
        b0.f2235d.observe(this, new d(new A4.a(this, 1)));
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.vip_state_activity;
    }
}
