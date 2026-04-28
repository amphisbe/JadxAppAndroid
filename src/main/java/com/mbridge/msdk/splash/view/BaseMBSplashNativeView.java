package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.splash.view.nativeview.MBNoRecycledCrashImageView;
import com.mbridge.msdk.splash.view.nativeview.MBSplashClickView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class BaseMBSplashNativeView extends RelativeLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f27895A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f27896B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f27897C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f27898D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f27899E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f27900F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f27901G;
    protected boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected boolean f27902I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected boolean f27903J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected String f27904K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f27905L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    protected MBSplashView f27906M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected CampaignEx f27907N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    protected MBShakeView f27908O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f27909P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private String f27910Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private String f27911R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected com.mbridge.msdk.shake.b f27912S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBNoRecycledCrashImageView f27913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MBNoRecycledCrashImageView f27914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f27915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f27916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FeedBackButton f27917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TextView f27918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RelativeLayout f27919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MBNoRecycledCrashImageView f27920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f27921i;
    private MBNoRecycledCrashImageView j;
    private TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f27922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected RelativeLayout f27923m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected TextView f27924n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected TextView f27925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected TextView f27926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected TextView f27927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected MBSplashClickView f27928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f27929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f27933w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f27934x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected int f27935y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f27936z;

    public class a implements com.mbridge.msdk.foundation.same.image.c {
        public a() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                } catch (Throwable th) {
                    p0.b("MBSplashNativeView", th.getMessage());
                }
                if (bitmap.isRecycled()) {
                    return;
                }
                if (bitmap.getWidth() < bitmap.getHeight()) {
                    BaseMBSplashNativeView.this.f27901G = true;
                    BaseMBSplashNativeView.this.f27919g.setVisibility(4);
                    BaseMBSplashNativeView.this.f27914b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    BaseMBSplashNativeView.this.f27914b.setImageBitmap(bitmap);
                } else if (BaseMBSplashNativeView.this.f27895A == 1) {
                    BaseMBSplashNativeView.this.f27919g.setVisibility(0);
                    try {
                        Bitmap bitmapA = o0.a(bitmap, 1, u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 10.0f));
                        if (bitmapA != null && !bitmapA.isRecycled()) {
                            BaseMBSplashNativeView.this.j.setScaleType(ImageView.ScaleType.FIT_XY);
                            BaseMBSplashNativeView.this.j.setImageBitmap(bitmapA);
                        }
                    } catch (Throwable th2) {
                        try {
                            p0.b("MBSplashNativeView", th2.getMessage());
                            BaseMBSplashNativeView.this.j.setImageBitmap(bitmap);
                        } catch (Throwable th3) {
                            p0.b("MBSplashNativeView", th3.getMessage());
                        }
                    }
                    BaseMBSplashNativeView.this.f27921i.setText(BaseMBSplashNativeView.this.f27907N.getAppName());
                    BaseMBSplashNativeView.this.f();
                    try {
                        try {
                            Bitmap bitmapA2 = o0.a(bitmap);
                            if (bitmapA2 != null && !bitmapA2.isRecycled()) {
                                BaseMBSplashNativeView.this.f27914b.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                BaseMBSplashNativeView.this.f27914b.setImageBitmap(bitmapA2);
                            }
                        } catch (Throwable unused) {
                            BaseMBSplashNativeView.this.f27914b.setImageBitmap(bitmap);
                        }
                    } catch (Throwable th4) {
                        p0.b("MBSplashNativeView", th4.getMessage());
                    }
                } else {
                    BaseMBSplashNativeView.this.f27919g.setVisibility(4);
                    BaseMBSplashNativeView.this.f27914b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    BaseMBSplashNativeView.this.f27914b.setImageBitmap(bitmap);
                }
                try {
                    Bitmap bitmapA3 = o0.a(bitmap);
                    if (bitmapA3 == null || bitmapA3.isRecycled()) {
                        return;
                    }
                    BaseMBSplashNativeView.this.f27913a.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    BaseMBSplashNativeView.this.f27913a.setImageBitmap(bitmapA3);
                    return;
                } catch (Throwable unused2) {
                    BaseMBSplashNativeView.this.f27914b.setImageBitmap(bitmap);
                    return;
                }
                p0.b("MBSplashNativeView", th.getMessage());
            }
        }
    }

    public class b implements com.mbridge.msdk.foundation.same.image.c {
        public b() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            BaseMBSplashNativeView.this.f27920h.setVisibility(4);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            Bitmap bitmapA;
            if (bitmap != null) {
                try {
                } catch (Throwable th) {
                    p0.b("MBSplashNativeView", th.getMessage());
                }
                if (bitmap.isRecycled()) {
                    return;
                }
                try {
                    if (BaseMBSplashNativeView.this.f27920h == null || (bitmapA = o0.a(bitmap, 1, u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 40.0f))) == null || bitmapA.isRecycled()) {
                        return;
                    }
                    BaseMBSplashNativeView.this.f27920h.setImageBitmap(bitmapA);
                    return;
                } catch (Throwable th2) {
                    p0.b("MBSplashNativeView", th2.getMessage());
                    BaseMBSplashNativeView.this.f27920h.setImageBitmap(bitmap);
                    return;
                }
                p0.b("MBSplashNativeView", th.getMessage());
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBSplashNativeView.this.a(1);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBSplashNativeView.this.a(0);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            if (baseMBSplashNativeView.H) {
                if (baseMBSplashNativeView.f27906M.getSplashSignalCommunicationImpl() != null && BaseMBSplashNativeView.this.f27906M.getSplashSignalCommunicationImpl().a() != null) {
                    BaseMBSplashNativeView.this.f27906M.getSplashSignalCommunicationImpl().a().close();
                }
                BaseMBSplashNativeView.this.f27918f.setVisibility(4);
                BaseMBSplashNativeView.this.f27918f.setEnabled(false);
            }
        }
    }

    public BaseMBSplashNativeView(Context context) {
        super(context);
        this.f27902I = false;
        this.f27903J = false;
    }

    private void i() {
        if (this.f27932v == 1) {
            this.f27928r.setVisibility(8);
        } else if (this.f27934x == 1) {
            this.f27928r.setVisibility(8);
        } else {
            this.f27928r.initView(this.f27907N.getAdCall());
        }
    }

    private void j() {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT));
        if (TextUtils.isEmpty(this.f27907N.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f27907N.getBidToken(), eVar, this.f27907N, this.f27904K);
        if (this.f27931u == 1) {
            a1.a(this, cVarA.o(), this.f27907N.getLocalAllowTrackClick());
            setOnClickListener(new d());
        } else {
            a1.a(this.f27928r, cVarA.o(), this.f27907N.getLocalAllowTrackClick());
            this.f27928r.setOnClickListener(new e());
        }
        this.f27918f.setOnClickListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownStatus(boolean z3) {
        if (this.f27906M.getSplashSignalCommunicationImpl() == null || this.f27906M.getSplashSignalCommunicationImpl().a() == null) {
            return;
        }
        this.f27906M.getSplashSignalCommunicationImpl().a().a(z3 ? 2 : 1, this.f27930t);
    }

    public void b() {
    }

    public void e() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f27934x != 1 || this.f27908O == null || this.f27912S == null) {
                return;
            }
            com.mbridge.msdk.shake.a.a().a(this.f27912S);
        } catch (Throwable th) {
            p0.b("MBSplashNativeView", th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f27898D = motionEvent.getRawX();
        this.f27899E = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void release() {
        try {
            if (this.f27912S != null) {
                com.mbridge.msdk.shake.a.a().b(this.f27912S);
                this.f27912S = null;
            }
            com.mbridge.msdk.foundation.feedback.b.b().d(this.f27904K);
            detachAllViewsFromParent();
        } catch (Exception e2) {
            p0.b("MBSplashNativeView", e2.getMessage());
        }
    }

    public void setIsPause(boolean z3) {
        this.f27902I = z3;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        try {
            RelativeLayout relativeLayout = this.f27915c;
            if (relativeLayout == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            int i12 = this.f27897C;
            layoutParams.leftMargin = i7 + i12;
            layoutParams.rightMargin = i9 + i12;
            layoutParams.topMargin = i10 + i12;
            layoutParams.bottomMargin = i12 + i11;
        } catch (Throwable th) {
            p0.b("MBSplashNativeView", th.getMessage());
        }
    }

    public void updateCountDown(int i7) {
        String str;
        if (this.f27918f != null) {
            this.f27930t = i7;
            if (this.H) {
                str = this.f27910Q + " " + i7 + this.f27909P;
            } else {
                str = i7 + this.f27909P + " " + this.f27911R;
            }
            this.f27918f.setText(str);
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = true;
            baseMBSplashNativeView.setCountDownStatus(false);
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = false;
            baseMBSplashNativeView.setCountDownStatus(true);
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = false;
            baseMBSplashNativeView.setCountDownStatus(true);
        }
    }

    public class g implements com.mbridge.msdk.foundation.feedback.a {
        public g() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = true;
            baseMBSplashNativeView.setCountDownStatus(false);
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = false;
            baseMBSplashNativeView.setCountDownStatus(true);
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            BaseMBSplashNativeView baseMBSplashNativeView = BaseMBSplashNativeView.this;
            baseMBSplashNativeView.f27903J = false;
            baseMBSplashNativeView.setCountDownStatus(true);
        }
    }

    private void c() {
        try {
            this.f27900F = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            p0.b("MBSplashNativeView", th.getMessage());
        }
        a();
        g();
        h();
        e();
        i();
        j();
        b();
        updateCountDown(this.f27929s);
    }

    private void d() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f27895A == 1 ? h0.a(getContext().getApplicationContext(), "mbridge_splash_portrait", TtmlNode.TAG_LAYOUT) : h0.a(getContext().getApplicationContext(), "mbridge_splash_landscape", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            addView(viewInflate);
            this.f27913a = (MBNoRecycledCrashImageView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_iv_image_bg", "id"));
            this.f27914b = (MBNoRecycledCrashImageView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_iv_image", "id"));
            this.f27915c = (RelativeLayout) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_topcontroller", "id"));
            this.f27916d = (ImageView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_iv_link", "id"));
            this.f27917e = (FeedBackButton) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_feedback", "id"));
            this.f27918f = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_skip", "id"));
            this.f27919g = (RelativeLayout) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_landscape_foreground", "id"));
            this.f27920h = (MBNoRecycledCrashImageView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_iv_icon", "id"));
            this.f27921i = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_title", "id"));
            this.j = (MBNoRecycledCrashImageView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_iv_foregroundimage", "id"));
            this.k = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_adrect", "id"));
            this.f27923m = (RelativeLayout) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_layout_appinfo", "id"));
            this.f27924n = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_appinfo", "id"));
            this.f27925o = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_privacy", "id"));
            this.f27926p = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_permission", "id"));
            this.f27927q = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_app_desc", "id"));
            this.f27928r = (MBSplashClickView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_click", "id"));
            this.f27922l = (TextView) viewInflate.findViewById(h0.a(getContext().getApplicationContext(), "mbridge_splash_tv_adcircle", "id"));
            int iA = h0.a(getContext().getApplicationContext(), "mbridge_splash_count_time_can_skip", "string");
            int iA2 = h0.a(getContext().getApplicationContext(), "mbridge_splash_count_time_can_skip_not", "string");
            int iA3 = h0.a(getContext().getApplicationContext(), "mbridge_splash_count_time_can_skip_s", "string");
            this.f27910Q = getContext().getResources().getString(iA);
            this.f27911R = getContext().getResources().getString(iA2);
            this.f27909P = getContext().getResources().getString(iA3);
            this.f27897C = u0.a(getContext(), 9.0f);
        } catch (Throwable th) {
            p0.b("MBSplashNativeView", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (TextUtils.isEmpty(this.f27907N.getIconUrl())) {
            this.f27920h.setVisibility(4);
        } else {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f27907N.getIconUrl(), new b());
        }
    }

    private void g() {
        if (TextUtils.isEmpty(this.f27907N.getImageUrl())) {
            this.f27914b.setVisibility(4);
        } else {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f27907N.getImageUrl(), new a());
        }
    }

    private void h() {
        Drawable drawable;
        u0.a(3, this.f27916d, this.f27907N, getContext(), true, new c());
        try {
            drawable = getResources().getDrawable(h0.a(getContext().getApplicationContext(), "mbridge_splash_m_circle", "drawable"));
        } catch (Throwable th) {
            th = th;
            drawable = null;
        }
        try {
            drawable.setBounds(0, 0, u0.a(getContext(), 10.0f), u0.a(getContext(), 10.0f));
        } catch (Throwable th2) {
            th = th2;
            p0.b("MBSplashNativeView", th.getMessage());
        }
        if (this.f27895A == 1 && this.f27901G) {
            if (this.f27896B != 0 && drawable != null) {
                this.f27922l.setCompoundDrawables(drawable, null, null, null);
            }
            this.f27922l.setText(this.f27900F ? "广告" : "AD");
            this.k.setVisibility(4);
            return;
        }
        if (this.f27896B != 0 && drawable != null) {
            this.k.setCompoundDrawables(drawable, null, null, null);
        }
        this.k.setText(this.f27900F ? "广告" : "AD");
        this.f27922l.setVisibility(4);
    }

    public void a(int i7) {
        if (this.f27906M.getSplashSignalCommunicationImpl() == null || this.f27906M.getSplashSignalCommunicationImpl().a() == null) {
            return;
        }
        try {
            this.f27906M.getSplashSignalCommunicationImpl().a().a(com.mbridge.msdk.splash.common.util.a.a(com.mbridge.msdk.splash.common.util.a.a(i7, this.f27898D, this.f27899E), this.f27907N));
        } catch (Throwable th) {
            p0.b("MBSplashNativeView", th.getMessage());
            this.f27906M.getSplashSignalCommunicationImpl().a().a(this.f27907N);
        }
    }

    public BaseMBSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseMBSplashNativeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f27902I = false;
        this.f27903J = false;
    }

    public BaseMBSplashNativeView(Context context, MBSplashView mBSplashView, com.mbridge.msdk.splash.common.c cVar) {
        super(context);
        this.f27902I = false;
        this.f27903J = false;
        if (cVar != null) {
            this.f27904K = cVar.l();
            this.f27905L = cVar.h();
            this.f27907N = cVar.b();
            this.f27906M = mBSplashView;
            this.f27929s = cVar.d();
            this.f27932v = cVar.c();
            this.f27931u = cVar.f();
            this.f27933w = cVar.a();
            this.f27934x = cVar.i();
            this.f27935y = cVar.j();
            this.f27936z = cVar.k();
            this.f27895A = cVar.g();
            this.H = cVar.m();
            this.f27896B = cVar.e();
            d();
            c();
            return;
        }
        throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
    }

    private void a() {
        CampaignEx campaignEx = this.f27907N;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f27904K);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, 3);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, this.f27907N);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, new g());
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, this.f27917e);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, 3);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27904K, this.f27907N);
            return;
        }
        FeedBackButton feedBackButton = this.f27917e;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }
}
