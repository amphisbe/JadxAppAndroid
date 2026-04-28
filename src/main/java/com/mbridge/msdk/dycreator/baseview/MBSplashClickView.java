package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashClickView extends MBRelativeLayout {
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f24645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f24648i;
    private final String j;
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f24649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f24650m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f24651n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f24652o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f24653p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f24654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f24655r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24656s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f24657t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f24658u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f24659v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Paint f24660w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Paint f24661x;

    public MBSplashClickView(Context context) {
        super(context);
        this.f24645f = "浏览第三方应用";
        this.f24646g = "View";
        this.f24647h = "打开第三方应用";
        this.f24648i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
        this.f24649l = "mbridge_splash_btn_arrow_right";
        this.f24650m = "mbridge_splash_btn_circle";
        this.f24651n = "mbridge_splash_btn_finger";
        this.f24652o = "mbridge_splash_btn_go";
        this.f24653p = "mbridge_splash_btn_light";
        this.f24654q = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f24659v = new RectF();
        this.f24660w = new Paint();
        this.f24661x = new Paint();
        a();
    }

    private void c() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        final ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(400L);
        scaleAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBSplashClickView.this.f24658u.setVisibility(4);
                MBSplashClickView.this.f24658u.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MBSplashClickView.this.f24658u.startAnimation(scaleAnimation2);
                    }
                }, 1600L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MBSplashClickView.this.f24658u.setVisibility(0);
            }
        });
        this.f24658u.setVisibility(4);
        this.f24657t.startAnimation(scaleAnimation);
        this.f24658u.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.2
            @Override // java.lang.Runnable
            public void run() {
                MBSplashClickView.this.f24658u.startAnimation(scaleAnimation2);
            }
        }, 800L);
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        this.f24657t.startAnimation(scaleAnimation);
    }

    private void e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(final Animation animation) {
                MBSplashClickView.this.f24657t.setVisibility(4);
                MBSplashClickView.this.f24657t.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MBSplashClickView.this.f24657t.startAnimation(animation);
                    }
                }, 2000L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MBSplashClickView.this.f24657t.setVisibility(0);
            }
        });
        this.f24657t.startAnimation(translateAnimation);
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
        canvas.saveLayer(this.f24659v, this.f24661x, 31);
        canvas.drawRoundRect(this.f24659v, 200.0f, 200.0f, this.f24661x);
        canvas.saveLayer(this.f24659v, this.f24660w, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void initView(String str) {
        this.f24655r = str;
        b();
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i7 = this.f24656s;
        if (i7 == 2) {
            d();
        } else if (i7 == 1) {
            e();
        } else if (i7 == 3) {
            c();
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        this.f24659v.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    private void a() {
        this.f24660w.setAntiAlias(true);
        this.f24660w.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f24661x.setAntiAlias(true);
        this.f24661x.setColor(-1);
    }

    private void b() {
        RelativeLayout.LayoutParams layoutParams;
        int identifier;
        View viewA;
        if (!a(this.f24655r)) {
            boolean zContains = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
            if (TextUtils.isEmpty(this.f24655r)) {
                this.f24655r = zContains ? "浏览第三方应用" : "View";
            }
            this.f24656s = 2;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        String string = (viewGroup == null || (viewA = a(viewGroup, "mbridge_expand_data")) == null || !(viewA instanceof TextView)) ? "" : ((TextView) viewA).getText().toString();
        setBgDrawable(this.f24656s);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.f24655r);
        this.f24657t = new ImageView(getContext());
        int i7 = this.f24656s;
        if (i7 == 2) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_go", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 35.0f), u0.a(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = u0.a(getContext(), 10.0f);
        } else if (i7 == 1) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_light", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = u0.a(getContext(), 50.0f);
            imageView.setImageResource(getResources().getIdentifier("mbridge_splash_btn_arrow_right", "drawable", c.m().h()));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i7 == 3) {
            identifier = getResources().getIdentifier("mbridge_splash_btn_finger", "drawable", c.m().h());
            layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 25.0f), u0.a(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = u0.a(getContext(), 50.0f);
            layoutParams.topMargin = u0.a(getContext(), 18.0f);
            this.f24658u = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(u0.a(getContext(), 30.0f), u0.a(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = u0.a(getContext(), 50.0f);
            layoutParams4.topMargin = u0.a(getContext(), 5.0f);
            this.f24658u.setLayoutParams(layoutParams4);
            this.f24658u.setImageResource(getResources().getIdentifier("mbridge_splash_btn_circle", "drawable", c.m().h()));
            addView(this.f24658u);
        } else {
            layoutParams = null;
            identifier = 0;
        }
        this.f24657t.setLayoutParams(layoutParams);
        if (TextUtils.isEmpty(string)) {
            this.f24657t.setImageResource(identifier);
        } else {
            a(this.f24657t, string, identifier);
        }
        addView(textView);
        addView(this.f24657t);
        invalidate();
    }

    private boolean a(String str) {
        str.getClass();
        switch (str) {
            case "Install":
            case "下载第三方应用":
                this.f24656s = 3;
                break;
            case "Open":
            case "打开第三方应用":
                this.f24656s = 1;
                break;
            case "View":
            case "浏览第三方应用":
                this.f24656s = 2;
                break;
            default:
                return false;
        }
        return true;
    }

    private void a(final ImageView imageView, String str, final int i7) {
        if (imageView == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                imageView.setBackgroundResource(i7);
            }
            b.a(c.m().d()).a(str, new com.mbridge.msdk.foundation.same.image.c() { // from class: com.mbridge.msdk.dycreator.baseview.MBSplashClickView.4
                @Override // com.mbridge.msdk.foundation.same.image.c
                public void onFailedLoad(String str2, String str3) {
                    ImageView imageView2 = imageView;
                    if (imageView2 != null) {
                        imageView2.setBackgroundResource(i7);
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.image.c
                public void onSuccessLoad(Bitmap bitmap, String str2) {
                    if (imageView != null) {
                        if (bitmap == null || bitmap.isRecycled()) {
                            imageView.setBackgroundResource(i7);
                            return;
                        }
                        if (MBSplashClickView.this.f24658u != null) {
                            MBSplashClickView mBSplashClickView = MBSplashClickView.this;
                            mBSplashClickView.removeView(mBSplashClickView.f24658u);
                        }
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        } catch (Exception e2) {
            p0.a("MBSplashClickView", e2.getMessage());
            imageView.setBackgroundResource(i7);
        }
    }

    private View a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (viewGroup.getId() == str.hashCode()) {
                        return viewGroup;
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        View childAt = viewGroup.getChildAt(i7);
                        if (childAt.getId() == str.hashCode()) {
                            return childAt;
                        }
                        if (childAt instanceof ViewGroup) {
                            a((ViewGroup) childAt, str);
                        }
                    }
                    return null;
                }
            } catch (Exception e2) {
                p0.b("MBSplashClickView", e2.getMessage());
            }
        }
        return null;
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24645f = "浏览第三方应用";
        this.f24646g = "View";
        this.f24647h = "打开第三方应用";
        this.f24648i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
        this.f24649l = "mbridge_splash_btn_arrow_right";
        this.f24650m = "mbridge_splash_btn_circle";
        this.f24651n = "mbridge_splash_btn_finger";
        this.f24652o = "mbridge_splash_btn_go";
        this.f24653p = "mbridge_splash_btn_light";
        this.f24654q = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f24659v = new RectF();
        this.f24660w = new Paint();
        this.f24661x = new Paint();
        a();
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24645f = "浏览第三方应用";
        this.f24646g = "View";
        this.f24647h = "打开第三方应用";
        this.f24648i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
        this.f24649l = "mbridge_splash_btn_arrow_right";
        this.f24650m = "mbridge_splash_btn_circle";
        this.f24651n = "mbridge_splash_btn_finger";
        this.f24652o = "mbridge_splash_btn_go";
        this.f24653p = "mbridge_splash_btn_light";
        this.f24654q = "mbridge_expand_data";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.f24659v = new RectF();
        this.f24660w = new Paint();
        this.f24661x = new Paint();
        a();
    }
}
