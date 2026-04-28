package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeBaitClickView extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBridgeDyImageView f24721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MBridgeDyImageView f24722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f24723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animation f24729i;
    private Animation j;
    private Animation k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animation f24730l;

    public MBridgeBaitClickView(@NonNull Context context) {
        super(context);
        this.f24724d = "";
        this.f24725e = "";
        this.f24726f = "Click now for details";
        this.f24727g = 1;
        this.f24728h = 1342177280;
    }

    private void d() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.f24729i = scaleAnimation;
        scaleAnimation.setDuration(500L);
        this.f24729i.setRepeatCount(-1);
        this.f24729i.setRepeatMode(2);
        MBridgeDyImageView mBridgeDyImageView = this.f24721a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.f24729i);
        }
    }

    private void e() {
        MBridgeDyImageView mBridgeDyImageView = this.f24722b;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.setVisibility(4);
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.f24729i = scaleAnimation;
        scaleAnimation.setDuration(500L);
        this.f24729i.setRepeatCount(1);
        this.f24729i.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation2;
        scaleAnimation2.setDuration(1000L);
        this.j.setRepeatCount(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.k.setRepeatCount(0);
        final AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        this.j.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (MBridgeBaitClickView.this.f24722b != null) {
                    MBridgeBaitClickView.this.f24722b.setVisibility(4);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (MBridgeBaitClickView.this.f24722b != null) {
                    MBridgeBaitClickView.this.f24722b.setVisibility(0);
                }
            }
        });
        this.f24729i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MBridgeBaitClickView.this.f24721a != null) {
                            MBridgeBaitClickView.this.f24721a.startAnimation(MBridgeBaitClickView.this.f24729i);
                        }
                    }
                }, 1000L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MBridgeBaitClickView.this.f24722b != null) {
                            MBridgeBaitClickView.this.f24722b.startAnimation(animationSet);
                        }
                    }
                }, 550L);
            }
        });
        MBridgeDyImageView mBridgeDyImageView2 = this.f24721a;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(this.f24729i);
        }
    }

    private void getDefaultClickText() {
        try {
            this.f24726f = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh") ? "点击查看详情" : "Click now for details";
        } catch (Throwable th) {
            p0.b("MBridgeAnimationClickView", th.getMessage());
        }
    }

    public void init(int i7) {
        this.f24727g = i7;
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        Animation animation = this.f24729i;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.j;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.k;
        if (animation3 != null) {
            animation3.cancel();
        }
        Animation animation4 = this.f24730l;
        if (animation4 != null) {
            animation4.cancel();
        }
    }

    public void startAnimation() {
        int i7 = this.f24727g;
        if (i7 == 2) {
            this.f24722b.setVisibility(4);
            d();
            return;
        }
        if (i7 == 3) {
            e();
            return;
        }
        if (i7 == 4) {
            this.f24722b.setVisibility(4);
            a();
        } else if (i7 != 5) {
            b();
        } else {
            c();
        }
    }

    private void a() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.f24729i = scaleAnimation;
        scaleAnimation.setDuration(200L);
        this.f24729i.setRepeatCount(1);
        this.f24729i.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeBaitClickView.this.postDelayed(new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MBridgeBaitClickView.this.f24721a != null) {
                            MBridgeBaitClickView.this.f24721a.startAnimation(MBridgeBaitClickView.this.f24729i);
                        }
                    }
                }, 1000L);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        MBridgeDyImageView mBridgeDyImageView = this.f24721a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.f24729i);
        }
    }

    private void b() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.f24729i = scaleAnimation;
        scaleAnimation.setDuration(200L);
        this.f24729i.setRepeatCount(-1);
        this.f24729i.setRepeatMode(2);
        MBridgeDyImageView mBridgeDyImageView = this.f24721a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.f24729i);
        }
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation2;
        scaleAnimation2.setDuration(400L);
        this.j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.3f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(400L);
        this.k.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        MBridgeDyImageView mBridgeDyImageView2 = this.f24722b;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(animationSet);
        }
    }

    private void c() {
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.f24730l = rotateAnimation;
        rotateAnimation.setDuration(300L);
        this.f24730l.setRepeatMode(2);
        this.f24730l.setRepeatCount(-1);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.j = scaleAnimation;
        scaleAnimation.setDuration(600L);
        this.j.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.k = alphaAnimation;
        alphaAnimation.setDuration(600L);
        this.k.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.j);
        animationSet.addAnimation(this.k);
        MBridgeDyImageView mBridgeDyImageView = this.f24721a;
        if (mBridgeDyImageView != null) {
            mBridgeDyImageView.startAnimation(this.f24730l);
        }
        MBridgeDyImageView mBridgeDyImageView2 = this.f24722b;
        if (mBridgeDyImageView2 != null) {
            mBridgeDyImageView2.startAnimation(animationSet);
        }
    }

    public void init(int i7, int i9) {
        this.f24728h = i7;
        this.f24727g = i9;
        init();
    }

    public void init(int i7, int i9, String str, String str2, String str3) {
        this.f24728h = i7;
        this.f24727g = i9;
        this.f24724d = str;
        this.f24725e = str2;
        this.f24726f = str3;
        init();
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24724d = "";
        this.f24725e = "";
        this.f24726f = "Click now for details";
        this.f24727g = 1;
        this.f24728h = 1342177280;
    }

    public void init() {
        try {
            setBackgroundColor(this.f24728h);
            getDefaultClickText();
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            int iA = u0.a(getContext(), 55.0f);
            int iA2 = u0.a(getContext(), 33.0f);
            this.f24722b = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA, iA);
            layoutParams.setMargins(iA2, iA2, 0, 0);
            this.f24722b.setLayoutParams(layoutParams);
            final int iA3 = h0.a(getContext(), "mbridge_icon_click_circle", "drawable");
            if (TextUtils.isEmpty(this.f24725e)) {
                this.f24722b.setImageResource(iA3);
            } else {
                b.a(c.m().d()).a(this.f24724d, new com.mbridge.msdk.foundation.same.image.c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.1
                    @Override // com.mbridge.msdk.foundation.same.image.c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f24722b.setImageResource(iA3);
                    }

                    @Override // com.mbridge.msdk.foundation.same.image.c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f24722b.setImageBitmap(bitmap);
                    }
                });
            }
            int iA4 = u0.a(getContext(), 108.0f);
            int iA5 = u0.a(getContext(), 35.0f);
            int iA6 = u0.a(getContext(), 43.0f);
            this.f24721a = new MBridgeDyImageView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA4, iA4);
            layoutParams2.setMargins(iA5, iA6, 0, 0);
            this.f24721a.setLayoutParams(layoutParams2);
            final int iA7 = h0.a(getContext(), "mbridge_icon_click_hand", "drawable");
            if (TextUtils.isEmpty(this.f24724d)) {
                this.f24721a.setImageResource(iA7);
            } else {
                b.a(c.m().d()).a(this.f24724d, new com.mbridge.msdk.foundation.same.image.c() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView.2
                    @Override // com.mbridge.msdk.foundation.same.image.c
                    public void onFailedLoad(String str, String str2) {
                        MBridgeBaitClickView.this.f24721a.setImageResource(iA7);
                    }

                    @Override // com.mbridge.msdk.foundation.same.image.c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        MBridgeBaitClickView.this.f24721a.setImageBitmap(bitmap);
                    }
                });
            }
            relativeLayout.addView(this.f24722b);
            relativeLayout.addView(this.f24721a);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            linearLayout.setLayoutParams(layoutParams3);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(relativeLayout);
            this.f24723c = new TextView(getContext());
            this.f24723c.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.f24723c.setText(this.f24726f);
            this.f24723c.setTextColor(-1);
            this.f24723c.setGravity(14);
            linearLayout.addView(this.f24723c);
            addView(linearLayout);
        } catch (Throwable th) {
            p0.b("MBridgeAnimationClickView", th.getMessage());
        }
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24724d = "";
        this.f24725e = "";
        this.f24726f = "Click now for details";
        this.f24727g = 1;
        this.f24728h = 1342177280;
    }

    public MBridgeBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f24724d = "";
        this.f24725e = "";
        this.f24726f = "Click now for details";
        this.f24727g = 1;
        this.f24728h = 1342177280;
    }
}
