package com.just.agentweb;

import M.C0587u;
import M.InterfaceC0586t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
public class NestedScrollAgentWebView extends AgentWebView implements InterfaceC0586t {
    private C0587u mChildHelper;
    private int mLastMotionY;
    private int mNestedYOffset;
    private final int[] mScrollConsumed;
    private final int[] mScrollOffset;

    public NestedScrollAgentWebView(Context context) {
        super(context);
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        init();
    }

    private void init() {
        this.mChildHelper = new C0587u(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f10, boolean z3) {
        return this.mChildHelper.a(f5, f10, z3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f10) {
        return this.mChildHelper.b(f5, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i7, int i9, int[] iArr, int[] iArr2) {
        return this.mChildHelper.c(i7, i9, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i7, int i9, int i10, int i11, int[] iArr) {
        return this.mChildHelper.d(i7, i9, i10, i11, iArr, 0, null);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.mChildHelper.f(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.f5565d;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
        }
        int y10 = (int) motionEvent.getY();
        motionEvent.offsetLocation(0.0f, this.mNestedYOffset);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i7 = this.mLastMotionY - y10;
                    if (dispatchNestedPreScroll(0, i7, this.mScrollConsumed, this.mScrollOffset)) {
                        i7 -= this.mScrollConsumed[1];
                        motionEventObtain.offsetLocation(0.0f, this.mScrollOffset[1]);
                        this.mNestedYOffset += this.mScrollOffset[1];
                    }
                    this.mLastMotionY = y10 - this.mScrollOffset[1];
                    int scrollY = getScrollY();
                    int iMax = Math.max(0, scrollY + i7) - scrollY;
                    if (dispatchNestedScroll(0, iMax, 0, i7 - iMax, this.mScrollOffset)) {
                        int i9 = this.mLastMotionY;
                        int i10 = this.mScrollOffset[1];
                        this.mLastMotionY = i9 - i10;
                        motionEventObtain.offsetLocation(0.0f, i10);
                        this.mNestedYOffset += this.mScrollOffset[1];
                    }
                    boolean zOnTouchEvent = super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    return zOnTouchEvent;
                }
                if (actionMasked != 3 && actionMasked != 5) {
                    return false;
                }
            }
            stopNestedScroll();
        } else {
            this.mLastMotionY = y10;
            startNestedScroll(2);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        this.mChildHelper.g(z3);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i7) {
        return this.mChildHelper.h(i7, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.mChildHelper.i(0);
    }

    public NestedScrollAgentWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        init();
    }
}
