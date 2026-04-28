package com.example.shortsky.modules.login;

import E4.C0415m;
import E4.b0;
import P3.c;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b4.AbstractC0954v1;
import c4.C1040E;
import com.bumptech.glide.e;
import com.example.shortsky.Config;
import com.example.shortsky.b;
import com.example.shortsky.data.LoginGuestData;
import com.facebook.InterfaceC3015l;
import com.facebook.appevents.i;
import com.facebook.internal.C3002i;
import com.facebook.internal.InterfaceC3000g;
import com.formal.shortsky.R;
import com.gyf.immersionbar.OSUtils;
import com.gyf.immersionbar.h;
import com.gyf.immersionbar.m;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.toast.Toaster;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4040b;
import o4.C4118k;
import s4.C4410a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/login/LoginActivity;", "LP3/c;", "Lb4/v1;", "<init>", "()V", "n7/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginActivity.kt\ncom/example/shortsky/modules/login/LoginActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 3 ImmersionBar.kt\ncom/gyf/immersionbar/ktx/ImmersionBarKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,156:1\n14#2,11:157\n18#3,2:168\n1#4:170\n256#5,2:171\n256#5,2:173\n256#5,2:175\n256#5,2:177\n256#5,2:179\n*S KotlinDebug\n*F\n+ 1 LoginActivity.kt\ncom/example/shortsky/modules/login/LoginActivity\n*L\n43#1:157,11\n60#1:168,2\n60#1:170\n86#1:171,2\n89#1:173,2\n120#1:175,2\n123#1:177,2\n130#1:179,2\n*E\n"})
public final class LoginActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4040b f19343d;

    static {
        Reflection.property1(new PropertyReference1Impl(LoginActivity.class, "checkNewcomerReward", "getCheckNewcomerReward()Z", 0));
        f19343d = new C4040b();
    }

    public LoginActivity() {
        e.x(new C4118k(6));
    }

    public static final void s(LoginActivity loginActivity, LoginGuestData loginGuestData) {
        loginActivity.getClass();
        if (loginGuestData != null) {
            if (loginGuestData.getJinbiXinxi() != null) {
                b0 b0Var = b0.f2232a;
                if (!b0.k()) {
                    View view = ((AbstractC0954v1) loginActivity.j()).f32523d;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    view.setVisibility(8);
                    int i7 = C1040E.f12023J;
                    Z5.e.C(loginActivity, com.example.shortsky.common.language.e.a("login_reward"), loginGuestData.getJinbiXinxi().getJinbi(), loginGuestData.getJinbiXinxi().getJinbiYue(), new C4410a(loginActivity, 9), 72);
                    return;
                }
            }
            Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("login_successful"));
            loginActivity.finish();
        }
    }

    @Override // P3.c
    public final void i() {
        getWindow().setLayout(-1, -1);
        h hVarA = m.f20737a.a(this);
        Intrinsics.checkNotNullExpressionValue(hVarA, "this");
        hVarA.f20730h.f20702b = true;
        if (!OSUtils.isMIUI6Later()) {
            OSUtils.isFlymeOS4Later();
        }
        hVarA.f20730h.getClass();
        hVarA.f20730h.getClass();
        hVarA.d();
        Intrinsics.checkNotNullParameter(this, "$this$showStatusBar");
        getWindow().clearFlags(1024);
        ImageView close = ((AbstractC0954v1) j()).f11604s;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        a.A(close, new C4410a(this, 0));
        ShapeLinearLayout googleBtn = ((AbstractC0954v1) j()).f11606u;
        Intrinsics.checkNotNullExpressionValue(googleBtn, "googleBtn");
        a.A(googleBtn, new C4410a(this, 1));
        ShapeLinearLayout facebookBtn = ((AbstractC0954v1) j()).f11605t;
        Intrinsics.checkNotNullExpressionValue(facebookBtn, "facebookBtn");
        a.A(facebookBtn, new C4410a(this, 2));
        if (Intrinsics.areEqual("com.example.dramasdk", b.a().getPackageName())) {
            ShapeLinearLayout accountLogin = ((AbstractC0954v1) j()).f11603r;
            Intrinsics.checkNotNullExpressionValue(accountLogin, "accountLogin");
            accountLogin.setVisibility(0);
        } else {
            ShapeLinearLayout accountLogin2 = ((AbstractC0954v1) j()).f11603r;
            Intrinsics.checkNotNullExpressionValue(accountLogin2, "accountLogin");
            accountLogin2.setVisibility(Config.INSTANCE.getAudit() ? 0 : 8);
        }
        ShapeLinearLayout accountLogin3 = ((AbstractC0954v1) j()).f11603r;
        Intrinsics.checkNotNullExpressionValue(accountLogin3, "accountLogin");
        a.A(accountLogin3, new C4410a(this, 3));
        TextView textView = ((AbstractC0954v1) j()).f11609x;
        if (B3.a.f481a == null) {
            B3.a.f481a = new B3.a();
        }
        textView.setMovementMethod(B3.a.f481a);
        ((AbstractC0954v1) j()).f11609x.setText(C8.a.t(C8.a.t(com.example.shortsky.common.language.e.a("login_tips1"), com.example.shortsky.common.language.e.a("login_tips2"), false, new C4410a(this, 4), 6), com.example.shortsky.common.language.e.a("login_tips3"), false, new C4410a(this, 5), 6));
        Config config = Config.INSTANCE;
        if (i.D(config.getLoginRewardCoin()) > 0) {
            b0 b0Var = b0.f2232a;
            if (!b0.k()) {
                LinearLayout loginReward = ((AbstractC0954v1) j()).f11607v;
                Intrinsics.checkNotNullExpressionValue(loginReward, "loginReward");
                loginReward.setVisibility(0);
                ((AbstractC0954v1) j()).f11608w.setText(com.example.shortsky.common.language.e.b("login_tab", config.getLoginRewardCoin()));
                return;
            }
        }
        LinearLayout loginReward2 = ((AbstractC0954v1) j()).f11607v;
        Intrinsics.checkNotNullExpressionValue(loginReward2, "loginReward");
        loginReward2.setVisibility(8);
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
        return R.layout.login_activity;
    }

    @Override // P3.c, androidx.fragment.app.N, d.AbstractActivityC3295p, android.app.Activity
    public final void onActivityResult(int i7, int i9, Intent intent) {
        InterfaceC3000g interfaceC3000g;
        C0415m c0415m = C0415m.f2297a;
        InterfaceC3000g interfaceC3000g2 = (InterfaceC3000g) ((C3002i) ((InterfaceC3015l) C0415m.f2298b.getValue())).f19690a.get(Integer.valueOf(i7));
        if (interfaceC3000g2 == null) {
            synchronized (C3002i.f19688b) {
                interfaceC3000g = (InterfaceC3000g) C3002i.f19689c.get(Integer.valueOf(i7));
            }
            if (interfaceC3000g != null) {
                interfaceC3000g.a(i9, intent);
            }
        } else {
            interfaceC3000g2.a(i9, intent);
        }
        super.onActivityResult(i7, i9, intent);
    }
}
