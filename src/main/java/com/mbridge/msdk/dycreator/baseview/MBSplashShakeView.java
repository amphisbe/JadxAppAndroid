package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: classes3.dex */
public class MBSplashShakeView extends MBLinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f24673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f24676i;
    private final String j;
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView f24677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Animation f24678m;

    public MBSplashShakeView(Context context) {
        super(context);
        this.f24673f = "浏览第三方应用";
        this.f24674g = "View";
        this.f24675h = "打开第三方应用";
        this.f24676i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
    }

    private String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "Install":
                case "Open":
                case "View":
                case "下载第三方应用":
                case "打开第三方应用":
                case "浏览第三方应用":
                    return str;
            }
        }
        return getContext().getResources().getConfiguration().locale.getLanguage().contains("zh") ? "浏览第三方应用" : "View";
    }

    private void setBgDrawable(View view) {
        int color = Color.parseColor("#60000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(200);
        view.setBackground(gradientDrawable);
    }

    public void initView(String str) {
        setOrientation(1);
        setGravity(1);
        View imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(u0.a(getContext(), 80.0f), u0.a(getContext(), 80.0f)));
        setBgDrawable(imageView);
        this.f24677l = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(u0.a(getContext(), 40.0f), u0.a(getContext(), 40.0f));
        layoutParams.gravity = 17;
        this.f24677l.setLayoutParams(layoutParams);
        this.f24677l.setImageResource(getResources().getIdentifier("mbridge_cm_btn_shake", "drawable", c.m().h()));
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        frameLayout.addView(imageView);
        frameLayout.addView(this.f24677l);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = u0.a(getContext(), 10.0f);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setText("Shake your phone");
        textView.setTextSize(16.0f);
        textView.setTextColor(-1);
        String strA = a(str);
        TextView textView2 = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = u0.a(getContext(), 5.0f);
        textView2.setLayoutParams(layoutParams3);
        textView2.setGravity(17);
        textView2.setText(strA);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        addView(frameLayout);
        addView(textView);
        addView(textView2);
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBLinearLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f24677l != null) {
            a();
        }
    }

    private void a() {
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 10.0f, 1, 0.5f, 1, 0.5f);
        this.f24678m = rotateAnimation;
        rotateAnimation.setDuration(100L);
        this.f24678m.setRepeatMode(2);
        this.f24678m.setRepeatCount(-1);
        this.f24677l.startAnimation(this.f24678m);
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24673f = "浏览第三方应用";
        this.f24674g = "View";
        this.f24675h = "打开第三方应用";
        this.f24676i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24673f = "浏览第三方应用";
        this.f24674g = "View";
        this.f24675h = "打开第三方应用";
        this.f24676i = "Open";
        this.j = "下载第三方应用";
        this.k = "Install";
    }
}
