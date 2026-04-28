package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.sdk.ad.b;

/* JADX INFO: loaded from: classes.dex */
abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.applovin.impl.sdk.k f15277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Activity f15278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.applovin.impl.sdk.ad.b f15279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ViewGroup f15280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final FrameLayout.LayoutParams f15281e;

    public q1(com.applovin.impl.sdk.ad.b bVar, Activity activity, com.applovin.impl.sdk.k kVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.f15281e = layoutParams;
        this.f15279c = bVar;
        this.f15277a = kVar;
        this.f15278b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f15280d = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams(layoutParams);
    }

    public void a(View view) {
        this.f15280d.removeView(view);
    }

    public void a(com.applovin.impl.adview.g gVar) {
        if (gVar == null || gVar.getParent() != null) {
            return;
        }
        a(this.f15279c.o(), (this.f15279c.G0() ? 3 : 5) | 48, gVar);
    }

    public void a(b.d dVar, int i7, com.applovin.impl.adview.g gVar) {
        gVar.a(dVar.f15585a, dVar.f15589e, dVar.f15588d, i7);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(gVar.getLayoutParams());
        int i9 = dVar.f15587c;
        layoutParams.setMargins(i9, dVar.f15586b, i9, 0);
        layoutParams.gravity = i7;
        this.f15280d.addView(gVar, layoutParams);
    }
}
