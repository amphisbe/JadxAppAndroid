package com.applovin.impl.adview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.e;

/* JADX INFO: loaded from: classes.dex */
public class g extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f13641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13642b;

    public g(e.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        e eVarA = e.a(aVar, activity);
        this.f13641a = eVarA;
        addView(eVarA);
    }

    public void a(e.a aVar) {
        if (aVar == null || aVar == this.f13641a.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f13641a.getLayoutParams();
        removeView(this.f13641a);
        e eVarA = e.a(aVar, getContext());
        this.f13641a = eVarA;
        addView(eVarA);
        this.f13641a.setLayoutParams(layoutParams);
        this.f13641a.a(this.f13642b);
    }

    public void a(int i7, int i9, int i10, int i11) {
        this.f13642b = i7;
        int i12 = i9 + i7 + i10;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i12;
            layoutParams.width = i12;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i12, i12));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i7, i7, i11);
        layoutParams2.setMargins(i10, i10, i10, 0);
        this.f13641a.setLayoutParams(layoutParams2);
        this.f13641a.a(i7);
    }
}
