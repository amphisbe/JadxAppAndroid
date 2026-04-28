package com.example.shortsky.modules.vip;

import A4.f;
import B4.d;
import E4.b0;
import J9.A;
import P3.c;
import P3.e;
import R1.q;
import W9.l;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0956w;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.Config;
import com.example.shortsky.modules.h5.H5Activity;
import com.example.shortsky.modules.vip.BuyVipActivity;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import fc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/vip/BuyVipActivity;", "LP3/c;", "Lb4/w;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuyVipActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuyVipActivity.kt\ncom/example/shortsky/modules/vip/BuyVipActivity\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,120:1\n243#2,6:121\n*S KotlinDebug\n*F\n+ 1 BuyVipActivity.kt\ncom/example/shortsky/modules/vip/BuyVipActivity\n*L\n58#1:121,6\n*E\n"})
public final class BuyVipActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19378d = 0;

    @Override // P3.c
    public final void i() {
        c.q(this, ((AbstractC0956w) j()).f11635w, 1);
        ((AbstractC0956w) j()).f11635w.setOnTitleBarListener(new q(this, 4));
        TextView privacy = ((AbstractC0956w) j()).f11631s;
        Intrinsics.checkNotNullExpressionValue(privacy, "privacy");
        final int i7 = 0;
        a.A(privacy, new l(this) { // from class: C4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BuyVipActivity f867b;

            {
                this.f867b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                int i9 = 2;
                N9.d dVar = null;
                A a3 = A.f4453a;
                BuyVipActivity this$0 = this.f867b;
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        int i10 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        String strA = com.example.shortsky.common.language.e.a("set_privacy");
                        c4350b.getClass();
                        C4350b.w(this$0, Config.POLICY_URL, strA);
                        break;
                    case 1:
                        int i11 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(this$0, Config.SERVICE_URL, strA2);
                        break;
                    case 2:
                        int i12 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i9));
                        break;
                    case 3:
                        int i13 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i9));
                        break;
                    default:
                        int i14 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        b0.p(new b(this$0, 0));
                        break;
                }
                return a3;
            }
        });
        TextView service = ((AbstractC0956w) j()).f11633u;
        Intrinsics.checkNotNullExpressionValue(service, "service");
        final int i9 = 1;
        a.A(service, new l(this) { // from class: C4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BuyVipActivity f867b;

            {
                this.f867b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                int i92 = 2;
                N9.d dVar = null;
                A a3 = A.f4453a;
                BuyVipActivity this$0 = this.f867b;
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        int i10 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        String strA = com.example.shortsky.common.language.e.a("set_privacy");
                        c4350b.getClass();
                        C4350b.w(this$0, Config.POLICY_URL, strA);
                        break;
                    case 1:
                        int i11 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(this$0, Config.SERVICE_URL, strA2);
                        break;
                    case 2:
                        int i12 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    case 3:
                        int i13 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    default:
                        int i14 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        b0.p(new b(this$0, 0));
                        break;
                }
                return a3;
            }
        });
        TextView vipRestore = ((AbstractC0956w) j()).f11636x;
        Intrinsics.checkNotNullExpressionValue(vipRestore, "vipRestore");
        final int i10 = 2;
        a.A(vipRestore, new l(this) { // from class: C4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BuyVipActivity f867b;

            {
                this.f867b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                int i92 = 2;
                N9.d dVar = null;
                A a3 = A.f4453a;
                BuyVipActivity this$0 = this.f867b;
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        int i102 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        String strA = com.example.shortsky.common.language.e.a("set_privacy");
                        c4350b.getClass();
                        C4350b.w(this$0, Config.POLICY_URL, strA);
                        break;
                    case 1:
                        int i11 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(this$0, Config.SERVICE_URL, strA2);
                        break;
                    case 2:
                        int i12 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    case 3:
                        int i13 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    default:
                        int i14 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        b0.p(new b(this$0, 0));
                        break;
                }
                return a3;
            }
        });
        TextView vipRestore2 = ((AbstractC0956w) j()).f11637y;
        Intrinsics.checkNotNullExpressionValue(vipRestore2, "vipRestore2");
        final int i11 = 3;
        a.A(vipRestore2, new l(this) { // from class: C4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BuyVipActivity f867b;

            {
                this.f867b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                int i92 = 2;
                N9.d dVar = null;
                A a3 = A.f4453a;
                BuyVipActivity this$0 = this.f867b;
                View it = (View) obj;
                switch (i11) {
                    case 0:
                        int i102 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        String strA = com.example.shortsky.common.language.e.a("set_privacy");
                        c4350b.getClass();
                        C4350b.w(this$0, Config.POLICY_URL, strA);
                        break;
                    case 1:
                        int i112 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(this$0, Config.SERVICE_URL, strA2);
                        break;
                    case 2:
                        int i12 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    case 3:
                        int i13 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    default:
                        int i14 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        b0.p(new b(this$0, 0));
                        break;
                }
                return a3;
            }
        });
        RecyclerView rv = ((AbstractC0956w) j()).f11632t;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        a.v(rv, 15);
        a.C(rv, new d(1));
        ShapeTextView openVipBtn = ((AbstractC0956w) j()).f11630r;
        Intrinsics.checkNotNullExpressionValue(openVipBtn, "openVipBtn");
        final int i12 = 4;
        a.A(openVipBtn, new l(this) { // from class: C4.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BuyVipActivity f867b;

            {
                this.f867b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                int i92 = 2;
                N9.d dVar = null;
                A a3 = A.f4453a;
                BuyVipActivity this$0 = this.f867b;
                View it = (View) obj;
                switch (i12) {
                    case 0:
                        int i102 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        String strA = com.example.shortsky.common.language.e.a("set_privacy");
                        c4350b.getClass();
                        C4350b.w(this$0, Config.POLICY_URL, strA);
                        break;
                    case 1:
                        int i112 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(this$0, Config.SERVICE_URL, strA2);
                        break;
                    case 2:
                        int i122 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    case 3:
                        int i13 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.getClass();
                        com.facebook.appevents.g.w(this$0, new A4.b(this$0, dVar, i92));
                        break;
                    default:
                        int i14 = BuyVipActivity.f19378d;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        b0.p(new b(this$0, 0));
                        break;
                }
                return a3;
            }
        });
    }

    @Override // P3.c
    public final void k() {
        StateLayout stateLayout = ((AbstractC0956w) j()).f11634v;
        f block = new f(this, 1);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // P3.c
    public final e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.buy_vip_activity;
    }
}
