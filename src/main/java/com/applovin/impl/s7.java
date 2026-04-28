package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class s7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f15474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f15475c;

    public s7(View view, com.applovin.impl.sdk.k kVar) {
        this.f15473a = kVar;
        this.f15474b = kVar.O();
        this.f15475c = view;
    }

    public long a(y2 y2Var) {
        long j;
        if (com.applovin.impl.sdk.o.a()) {
            this.f15474b.a("ViewabilityTracker", "Checking visibility...");
        }
        Point pointB = AbstractC1104k0.b(this.f15475c.getContext());
        if (this.f15475c.isShown()) {
            j = 0;
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View is hidden");
            }
            j = 2;
        }
        if (this.f15475c.getAlpha() < y2Var.c0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View is transparent");
            }
            j |= 4;
        }
        Animation animation = this.f15475c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View is animating");
            }
            j |= 8;
        }
        if (this.f15475c.getParent() == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "No parent view found");
            }
            j |= 16;
        }
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f15475c.getContext(), this.f15475c.getWidth());
        if (iPxToDp < Math.min(y2Var.i0(), pointB.x)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View has width (" + iPxToDp + ") below threshold");
            }
            j |= 32;
        }
        int iPxToDp2 = AppLovinSdkUtils.pxToDp(this.f15475c.getContext(), this.f15475c.getHeight());
        if (iPxToDp2 < y2Var.e0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View has height (" + iPxToDp2 + ") below threshold");
            }
            j |= 64;
        }
        Rect rect = new Rect(0, 0, pointB.x, pointB.y);
        int[] iArr = {-1, -1};
        this.f15475c.getLocationOnScreen(iArr);
        int i7 = iArr[0];
        Rect rect2 = new Rect(i7, iArr[1], this.f15475c.getWidth() + i7, this.f15475c.getHeight() + iArr[1]);
        if (!Rect.intersects(rect, rect2)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j |= 128;
        }
        Activity activityB = this.f15473a.e().b();
        if (activityB != null && !r7.a(this.f15475c, activityB)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15474b.b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j |= 256;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f15474b.a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j));
        }
        return j;
    }
}
