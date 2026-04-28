package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.adview.e;
import com.applovin.impl.i1;
import com.applovin.impl.l4;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
class f extends Dialog implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f13633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f13636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.a f13637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RelativeLayout f13638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f13639g;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            f.this.f13639g.setClickable(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public f(com.applovin.impl.sdk.ad.a aVar, b bVar, Activity activity, com.applovin.impl.sdk.k kVar) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        if (aVar == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (bVar == null) {
            throw new IllegalArgumentException("No main view specified");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f13634b = kVar;
        this.f13635c = kVar.O();
        this.f13633a = activity;
        this.f13636d = bVar;
        this.f13637e = aVar;
        requestWindowFeature(1);
        setCancelable(false);
    }

    private void g() {
        this.f13633a.runOnUiThread(new t(this, 1));
    }

    @Override // com.applovin.impl.i1
    public void dismiss(String str) {
        this.f13633a.runOnUiThread(new t(this, 0));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f13636d.a("javascript:al_onBackPressed();");
        dismiss("expanded_ad_dialog_back_button");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.f13633a.getWindow().getAttributes().flags, this.f13633a.getWindow().getAttributes().flags);
                window.addFlags(16777216);
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f13635c.b("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13635c.a("ExpandedAdDialog", "Setting window flags failed.", th);
            }
        }
    }

    private void a() {
        this.f13636d.a("javascript:al_onCloseTapped();");
        dismiss("expanded_ad_dialog_close_button");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (this.f13639g.isClickable()) {
            this.f13639g.performClick();
        }
    }

    private void d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f13636d.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this.f13633a);
        this.f13638f = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f13638f.setBackgroundColor(-1157627904);
        this.f13638f.addView(this.f13636d);
        if (!this.f13637e.t1()) {
            a(this.f13637e.n1());
            g();
        }
        setContentView(this.f13638f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f13638f.removeView(this.f13636d);
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        try {
            if (this.f13639g == null) {
                a();
            }
            this.f13639g.setVisibility(0);
            this.f13639g.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new a());
            this.f13639g.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13635c.a("ExpandedAdDialog", "Unable to fade in close button", th);
            }
            a();
        }
    }

    public b c() {
        return this.f13636d;
    }

    private void a(e.a aVar) {
        if (this.f13639g != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13635c.k("ExpandedAdDialog", "Attempting to create duplicate close button");
                return;
            }
            return;
        }
        e eVarA = e.a(aVar, this.f13633a);
        this.f13639g = eVarA;
        eVarA.setVisibility(8);
        final int i7 = 0;
        this.f13639g.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.adview.s

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f13662b;

            {
                this.f13662b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.f13662b.a(view);
                        break;
                    default:
                        this.f13662b.b(view);
                        break;
                }
            }
        });
        this.f13639g.setClickable(false);
        int iA = a(((Integer) this.f13634b.a(l4.f14614x1)).intValue());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA, iA);
        layoutParams.addRule(10);
        com.applovin.impl.sdk.k kVar = this.f13634b;
        l4 l4Var = l4.f14263A1;
        layoutParams.addRule(((Boolean) kVar.a(l4Var)).booleanValue() ? 9 : 11);
        this.f13639g.a(iA);
        int iA2 = a(((Integer) this.f13634b.a(l4.f14629z1)).intValue());
        int iA3 = a(((Integer) this.f13634b.a(l4.f14621y1)).intValue());
        layoutParams.setMargins(iA3, iA2, iA3, 0);
        this.f13638f.addView(this.f13639g, layoutParams);
        this.f13639g.bringToFront();
        int iA4 = a(((Integer) this.f13634b.a(l4.f14270B1)).intValue());
        View view = new View(this.f13633a);
        view.setBackgroundColor(0);
        int i9 = iA + iA4;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i9, i9);
        layoutParams2.addRule(10);
        layoutParams2.addRule(((Boolean) this.f13634b.a(l4Var)).booleanValue() ? 9 : 11);
        layoutParams2.setMargins(iA3 - a(5), iA2 - a(5), iA3 - a(5), 0);
        final int i10 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.adview.s

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f13662b;

            {
                this.f13662b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        this.f13662b.a(view2);
                        break;
                    default:
                        this.f13662b.b(view2);
                        break;
                }
            }
        });
        this.f13638f.addView(view, layoutParams2);
        view.bringToFront();
    }

    public com.applovin.impl.sdk.ad.a b() {
        return this.f13637e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a();
    }

    private int a(int i7) {
        return AppLovinSdkUtils.dpToPx(this.f13633a, i7);
    }
}
