package com.example.shortsky.modules.settings;

import A4.d;
import E4.b0;
import P3.c;
import P3.e;
import b4.AbstractC0877d;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/settings/AccountManageActivity;", "LP3/c;", "Lb4/d;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccountManageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManageActivity.kt\ncom/example/shortsky/modules/settings/AccountManageActivity\n+ 2 IntentKtx.kt\ncom/example/shortsky/common/ktx/IntentKtxKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,60:1\n24#2:61\n137#2,3:62\n25#2,3:65\n470#3:68\n470#3:69\n*S KotlinDebug\n*F\n+ 1 AccountManageActivity.kt\ncom/example/shortsky/modules/settings/AccountManageActivity\n*L\n32#1:61\n32#1:62,3\n32#1:65,3\n42#1:68\n49#1:69\n*E\n"})
public final class AccountManageActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19373d = 0;

    @Override // P3.c
    public final void i() {
        AbstractC0877d abstractC0877d = (AbstractC0877d) j();
        c.q(this, abstractC0877d.f11172u, 1);
        abstractC0877d.f11172u.setOnTitleBarListener(new V6.c(this, 1));
        ShapeLinearLayout accountCancel = abstractC0877d.f11169r;
        Intrinsics.checkNotNullExpressionValue(accountCancel, "accountCancel");
        a.A(accountCancel, new A4.c(this, 0));
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.account_manage_activity;
    }

    @Override // P3.c
    public final void n() {
        b0.f2235d.observe(this, new d(new A4.c(this, 1)));
    }
}
