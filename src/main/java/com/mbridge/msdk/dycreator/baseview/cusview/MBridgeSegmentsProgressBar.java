package com.mbridge.msdk.dycreator.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeSegmentsProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<ProgressBar> f24767i;
    private TextView j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24768l;

    public MBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f24759a = "MBridgeSegmentsProgressBar";
        this.f24761c = 1;
        this.f24762d = 20;
        this.f24763e = 10;
        this.f24764f = 1;
        this.f24765g = -1711276033;
        this.f24766h = -1;
        this.f24767i = new ArrayList();
        this.f24768l = false;
    }

    private void a() {
        Drawable drawable;
        try {
            this.f24768l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            p0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        try {
            if (this.f24761c == 1) {
                setOrientation(1);
                if (TextUtils.isEmpty(this.k)) {
                    this.k = this.f24768l ? "正在播放第%s个，共%s个视频" : "The %s is playing, %s videos.";
                }
            }
            if (this.f24761c == 2) {
                setOrientation(0);
                if (TextUtils.isEmpty(this.k)) {
                    this.k = this.f24768l ? "广告 %s/%s" : "ADS %s/%s";
                }
            }
            this.f24767i.clear();
            removeAllViews();
            setBackground(getBackgroundDrawable());
            TextView textView = new TextView(getContext());
            this.j = textView;
            textView.setTextColor(-1);
            this.j.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.j.setLayoutParams(layoutParams);
            if (this.f24761c == 1) {
                layoutParams.gravity = 5;
                TextView textView2 = this.j;
                int i7 = this.f24762d;
                textView2.setPadding(i7 / 2, 15, i7 / 2, 5);
            }
            if (this.f24761c == 2) {
                this.j.setGravity(16);
                TextView textView3 = this.j;
                int i9 = this.f24762d;
                textView3.setPadding(i9 / 2, 0, i9 / 2, 0);
            }
            try {
                int iA = h0.a(getContext(), "mbridge_reward_video_icon", "drawable");
                if (h0.a(iA) && (drawable = getContext().getResources().getDrawable(iA)) != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.j.setCompoundDrawables(drawable, null, null, null);
                    this.j.setCompoundDrawablePadding(5);
                }
            } catch (Throwable th2) {
                p0.b("MBridgeSegmentsProgressBar", th2.getMessage());
            }
            this.j.setText(a(this.f24764f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
            linearLayout.setLayoutParams(layoutParams2);
            for (int i10 = 0; i10 < this.f24760b; i10++) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                progressBar.setProgressDrawable(getSegmentLayerDrawable());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                int i11 = this.f24762d;
                layoutParams3.leftMargin = i11 / 2;
                layoutParams3.rightMargin = i11 / 2;
                progressBar.setLayoutParams(layoutParams3);
                linearLayout.addView(progressBar);
                this.f24767i.add(progressBar);
            }
            int i12 = this.f24761c;
            if (i12 == 1) {
                setPadding(15, 10, 15, 25);
                addView(this.j);
                addView(linearLayout);
            } else {
                if (i12 != 2) {
                    addView(linearLayout);
                    return;
                }
                setPadding(15, 0, 15, 25);
                layoutParams2.gravity = 16;
                layoutParams2.weight = 1.0f;
                addView(linearLayout);
                addView(this.j);
            }
        } catch (Throwable th3) {
            p0.b("MBridgeSegmentsProgressBar", th3.getMessage());
        }
    }

    private GradientDrawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }

    private LayerDrawable getSegmentLayerDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.f24763e);
        gradientDrawable.setColor(this.f24765g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.f24763e);
        gradientDrawable2.setColor(this.f24766h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeSegmentsProgressBar.this.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        startAnimation(alphaAnimation);
    }

    public void init(int i7, int i9) {
        this.f24760b = i7;
        this.f24761c = i9;
        a();
    }

    public void setIndicatorText(String str) {
        this.k = str;
    }

    public void setProgress(int i7, int i9) {
        try {
            if (this.f24767i.size() == 0) {
                return;
            }
            if (i9 < this.f24767i.size()) {
                this.f24767i.get(i9).setProgress(i7);
            }
            int i10 = i9 + 1;
            if (i10 > this.f24764f) {
                this.f24764f = i10;
                TextView textView = this.j;
                if (textView != null) {
                    textView.setText(a(i10));
                }
            }
        } catch (Throwable th) {
            p0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
    }

    public void init(int i7, int i9, int i10, int i11) {
        this.f24760b = i7;
        this.f24761c = i9;
        this.f24766h = i10;
        this.f24765g = i11;
        a();
    }

    public void init(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.f24760b = i7;
        this.f24761c = i9;
        this.f24766h = i10;
        this.f24765g = i11;
        this.f24762d = i12;
        this.f24763e = i13;
        a();
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24759a = "MBridgeSegmentsProgressBar";
        this.f24761c = 1;
        this.f24762d = 20;
        this.f24763e = 10;
        this.f24764f = 1;
        this.f24765g = -1711276033;
        this.f24766h = -1;
        this.f24767i = new ArrayList();
        this.f24768l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24759a = "MBridgeSegmentsProgressBar";
        this.f24761c = 1;
        this.f24762d = 20;
        this.f24763e = 10;
        this.f24764f = 1;
        this.f24765g = -1711276033;
        this.f24766h = -1;
        this.f24767i = new ArrayList();
        this.f24768l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f24759a = "MBridgeSegmentsProgressBar";
        this.f24761c = 1;
        this.f24762d = 20;
        this.f24763e = 10;
        this.f24764f = 1;
        this.f24765g = -1711276033;
        this.f24766h = -1;
        this.f24767i = new ArrayList();
        this.f24768l = false;
    }

    private StringBuilder a(int i7) {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append(String.format(this.k, Integer.valueOf(i7), Integer.valueOf(this.f24760b)));
        } catch (Throwable th) {
            e.v(sb2, this.f24760b, "videos, the", i7, " is playing.");
            p0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        return sb2;
    }
}
