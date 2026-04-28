package com.applovin.impl;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1083a extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProgressBar f13496a;

    public C1083a(Context context, int i7, int i9) {
        RelativeLayout.LayoutParams layoutParams;
        super(context);
        setClickable(false);
        ProgressBar progressBar = new ProgressBar(context, null, i9);
        this.f13496a = progressBar;
        progressBar.setIndeterminate(true);
        progressBar.setClickable(false);
        if (i7 == -2 || i7 == -1) {
            layoutParams = new RelativeLayout.LayoutParams(i7, i7);
        } else {
            int iDpToPx = AppLovinSdkUtils.dpToPx(context, i7);
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        }
        layoutParams.addRule(13);
        progressBar.setLayoutParams(layoutParams);
        addView(progressBar);
    }

    public void a() {
        setVisibility(0);
    }

    public void b() {
        setVisibility(8);
    }

    public void setColor(int i7) {
        this.f13496a.getIndeterminateDrawable().setColorFilter(i7, PorterDuff.Mode.SRC_IN);
    }
}
