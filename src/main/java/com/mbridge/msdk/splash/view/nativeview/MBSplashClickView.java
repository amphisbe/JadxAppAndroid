package com.mbridge.msdk.splash.view.nativeview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashClickView extends RelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f28012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f28013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f28014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f28015i;
    private final String j;
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f28016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f28017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f28018n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f28019o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f28020p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f28021q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Paint f28022r;

    public class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f28023a;

        /* JADX INFO: renamed from: com.mbridge.msdk.splash.view.nativeview.MBSplashClickView$a$a, reason: collision with other inner class name */
        public class RunnableC0276a implements Runnable {
            public RunnableC0276a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MBSplashClickView.this.f28019o.startAnimation(a.this.f28023a);
            }
        }

        public a(ScaleAnimation scaleAnimation) {
            this.f28023a = scaleAnimation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MBSplashClickView.this.f28019o.setVisibility(4);
            MBSplashClickView.this.f28019o.postDelayed(new RunnableC0276a(), 700L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            MBSplashClickView.this.f28019o.setVisibility(0);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScaleAnimation f28026a;

        public b(ScaleAnimation scaleAnimation) {
            this.f28026a = scaleAnimation;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBSplashClickView.this.f28019o.startAnimation(this.f28026a);
        }
    }

    public class c implements Animation.AnimationListener {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Animation f28029a;

            public a(Animation animation) {
                this.f28029a = animation;
            }

            @Override // java.lang.Runnable
            public void run() {
                MBSplashClickView.this.f28018n.startAnimation(this.f28029a);
            }
        }

        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MBSplashClickView.this.f28018n.setVisibility(4);
            MBSplashClickView.this.f28018n.postDelayed(new a(animation), 2000L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            MBSplashClickView.this.f28018n.setVisibility(0);
        }
    }

    public MBSplashClickView(Context context) {
        super(context);
        this.f28007a = "浏览第三方应用";
        this.f28008b = "View";
        this.f28009c = "打开第三方应用";
        this.f28010d = "Open";
        this.f28011e = "下载第三方应用";
        this.f28012f = "Install";
        this.f28013g = "mbridge_splash_btn_arrow_right";
        this.f28014h = "mbridge_splash_btn_circle";
        this.f28015i = "mbridge_splash_btn_finger";
        this.j = "mbridge_splash_btn_go";
        this.k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f28020p = new RectF();
        this.f28021q = new Paint();
        this.f28022r = new Paint();
        a();
    }

    private void c() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(400L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(200L);
        scaleAnimation2.setAnimationListener(new a(scaleAnimation2));
        this.f28019o.setVisibility(4);
        this.f28018n.startAnimation(scaleAnimation);
        this.f28019o.postDelayed(new b(scaleAnimation2), 500L);
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        this.f28018n.startAnimation(scaleAnimation);
    }

    private void e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setAnimationListener(new c());
        this.f28018n.startAnimation(translateAnimation);
    }

    private void setBgDrawable(int i7) {
        int color = Color.parseColor("#666666");
        int color2 = Color.parseColor("#8FC31F");
        int color3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i7 == 2) {
            gradientDrawable.setColor(color2);
        } else {
            gradientDrawable.setColor(color3);
            gradientDrawable.setStroke(2, color);
        }
        gradientDrawable.setCornerRadius(200);
        setBackground(gradientDrawable);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f28020p, this.f28022r, 31);
        canvas.drawRoundRect(this.f28020p, 200.0f, 200.0f, this.f28022r);
        canvas.saveLayer(this.f28020p, this.f28021q, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void initView(String str) {
        this.f28016l = str;
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i7 = this.f28017m;
        if (i7 == 2) {
            d();
        } else if (i7 == 1) {
            e();
        } else if (i7 == 3) {
            c();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        this.f28020p.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    private void a() {
        this.f28021q.setAntiAlias(true);
        this.f28021q.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f28022r.setAntiAlias(true);
        this.f28022r.setColor(-1);
    }

    private void b() {
        RelativeLayout.LayoutParams layoutParams;
        int identifier;
        if (!a(this.f28016l)) {
            boolean zContains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.f28016l)) {
                this.f28016l = zContains ? "浏览第三方应用" : "View";
            }
            this.f28017m = 2;
        }
        setBgDrawable(this.f28017m);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.f28016l);
        this.f28018n = new ImageView(getContext());
        int i7 = this.f28017m;
        if (i7 == 2) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 35.0f), u0.a(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = u0.a(getContext(), 10.0f);
        } else if (i7 == 1) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = u0.a(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i7 == 3) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", com.mbridge.msdk.foundation.controller.c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 25.0f), u0.a(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = u0.a(getContext(), 50.0f);
            layoutParams.topMargin = u0.a(getContext(), 18.0f);
            this.f28019o = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(u0.a(getContext(), 30.0f), u0.a(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = u0.a(getContext(), 50.0f);
            layoutParams4.topMargin = u0.a(getContext(), 5.0f);
            this.f28019o.setLayoutParams(layoutParams4);
            this.f28019o.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            addView(this.f28019o);
        } else {
            layoutParams = null;
            identifier = 0;
        }
        this.f28018n.setLayoutParams(layoutParams);
        this.f28018n.setImageResource(identifier);
        addView(textView);
        addView(this.f28018n);
        invalidate();
    }

    private boolean a(String str) {
        str.getClass();
        switch (str) {
            case "Install":
            case "下载第三方应用":
                this.f28017m = 3;
                break;
            case "Open":
            case "打开第三方应用":
                this.f28017m = 1;
                break;
            case "View":
            case "浏览第三方应用":
                this.f28017m = 2;
                break;
            default:
                return false;
        }
        return true;
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28007a = "浏览第三方应用";
        this.f28008b = "View";
        this.f28009c = "打开第三方应用";
        this.f28010d = "Open";
        this.f28011e = "下载第三方应用";
        this.f28012f = "Install";
        this.f28013g = "mbridge_splash_btn_arrow_right";
        this.f28014h = "mbridge_splash_btn_circle";
        this.f28015i = "mbridge_splash_btn_finger";
        this.j = "mbridge_splash_btn_go";
        this.k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f28020p = new RectF();
        this.f28021q = new Paint();
        this.f28022r = new Paint();
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f28007a = "浏览第三方应用";
        this.f28008b = "View";
        this.f28009c = "打开第三方应用";
        this.f28010d = "Open";
        this.f28011e = "下载第三方应用";
        this.f28012f = "Install";
        this.f28013g = "mbridge_splash_btn_arrow_right";
        this.f28014h = "mbridge_splash_btn_circle";
        this.f28015i = "mbridge_splash_btn_finger";
        this.j = "mbridge_splash_btn_go";
        this.k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f28020p = new RectF();
        this.f28021q = new Paint();
        this.f28022r = new Paint();
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f28007a = "浏览第三方应用";
        this.f28008b = "View";
        this.f28009c = "打开第三方应用";
        this.f28010d = "Open";
        this.f28011e = "下载第三方应用";
        this.f28012f = "Install";
        this.f28013g = "mbridge_splash_btn_arrow_right";
        this.f28014h = "mbridge_splash_btn_circle";
        this.f28015i = "mbridge_splash_btn_finger";
        this.j = "mbridge_splash_btn_go";
        this.k = "mbridge_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f28020p = new RectF();
        this.f28021q = new Paint();
        this.f28022r = new Paint();
    }
}
