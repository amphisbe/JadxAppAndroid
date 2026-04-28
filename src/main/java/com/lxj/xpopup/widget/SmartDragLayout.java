package com.lxj.xpopup.widget;

import M.AbstractC0561e0;
import M.InterfaceC0590x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import java.util.WeakHashMap;
import u8.EnumC4507b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDragLayout extends LinearLayout implements InterfaceC0590x {
    private View child;
    boolean dismissOnTouchOutside;
    int duration;
    boolean enableDrag;
    boolean isScrollUp;
    boolean isThreeDrag;
    boolean isUserClose;
    int lastHeight;
    private OnCloseListener listener;
    int maxY;
    int minY;
    OverScroller scroller;
    EnumC4507b status;
    float touchX;
    float touchY;
    VelocityTracker tracker;

    public interface OnCloseListener {
        void onClose();

        void onDrag(int i7, float f5, boolean z3);

        void onOpen();
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    private void finishScroll() {
        int scrollY;
        if (this.enableDrag) {
            int scrollY2 = (getScrollY() > (this.isScrollUp ? this.maxY - this.minY : (this.maxY - this.minY) * 2) / 3 ? this.maxY : this.minY) - getScrollY();
            if (this.isThreeDrag) {
                int i7 = this.maxY / 3;
                float f5 = i7;
                float f10 = 2.5f * f5;
                if (getScrollY() > f10) {
                    i7 = this.maxY;
                    scrollY = getScrollY();
                } else if (getScrollY() <= f10 && getScrollY() > f5 * 1.5f) {
                    i7 *= 2;
                    scrollY = getScrollY();
                } else if (getScrollY() > i7) {
                    scrollY = getScrollY();
                } else {
                    i7 = this.minY;
                    scrollY = getScrollY();
                }
                scrollY2 = i7 - scrollY;
            }
            this.scroller.startScroll(getScrollX(), getScrollY(), 0, scrollY2, this.duration);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothScroll(int i7, boolean z3) {
        this.scroller.startScroll(getScrollX(), getScrollY(), 0, i7, (int) (z3 ? this.duration : this.duration * 0.8f));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        postInvalidateOnAnimation();
    }

    public void close() {
        this.isUserClose = true;
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.2
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout.this.scroller.abortAnimation();
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                smartDragLayout.smoothScroll(smartDragLayout.minY - smartDragLayout.getScrollY(), false);
                SmartDragLayout.this.status = EnumC4507b.f37861d;
            }
        });
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.scroller.computeScrollOffset()) {
            scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    public void dismissOnTouchOutside(boolean z3) {
        this.dismissOnTouchOutside = z3;
    }

    public void enableDrag(boolean z3) {
        this.enableDrag = z3;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return 2;
    }

    public void isThreeDrag(boolean z3) {
        this.isThreeDrag = z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isScrollUp = false;
        this.isUserClose = false;
        setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.isUserClose = true;
        EnumC4507b enumC4507b = this.status;
        if (enumC4507b == EnumC4507b.f37861d || enumC4507b == EnumC4507b.f37860c) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        if (!this.enableDrag) {
            int measuredWidth = (getMeasuredWidth() / 2) - (this.child.getMeasuredWidth() / 2);
            this.child.layout(measuredWidth, getMeasuredHeight() - this.child.getMeasuredHeight(), this.child.getMeasuredWidth() + measuredWidth, getMeasuredHeight());
            return;
        }
        View view = this.child;
        if (view == null) {
            return;
        }
        this.maxY = view.getMeasuredHeight();
        this.minY = 0;
        int measuredWidth2 = (getMeasuredWidth() / 2) - (this.child.getMeasuredWidth() / 2);
        this.child.layout(measuredWidth2, getMeasuredHeight(), this.child.getMeasuredWidth() + measuredWidth2, getMeasuredHeight() + this.maxY);
        if (this.status == EnumC4507b.f37858a) {
            if (this.isThreeDrag) {
                scrollTo(getScrollX(), getScrollY() - (this.lastHeight - this.maxY));
            } else {
                scrollTo(getScrollX(), getScrollY() - (this.lastHeight - this.maxY));
            }
        }
        this.lastHeight = this.maxY;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f10, boolean z3) {
        if (getScrollY() <= this.minY || getScrollY() >= this.maxY || f10 >= -1500.0f || this.isThreeDrag) {
            return false;
        }
        close();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i7, int i9, int[] iArr) {
        if (i9 > 0) {
            int scrollY = getScrollY() + i9;
            if (scrollY < this.maxY) {
                iArr[1] = i9;
            }
            scrollTo(getScrollX(), scrollY);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i7, int i9, int i10, int i11) {
        scrollTo(getScrollX(), getScrollY() + i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i7) {
        this.scroller.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i7) {
        return i7 == 2 && this.enableDrag;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        finishScroll();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.child = view;
    }

    public void open() {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.SmartDragLayout.1
            @Override // java.lang.Runnable
            public void run() {
                SmartDragLayout smartDragLayout = SmartDragLayout.this;
                int scrollY = smartDragLayout.maxY - smartDragLayout.getScrollY();
                SmartDragLayout smartDragLayout2 = SmartDragLayout.this;
                if (smartDragLayout2.enableDrag && smartDragLayout2.isThreeDrag) {
                    scrollY /= 3;
                }
                smartDragLayout2.smoothScroll(scrollY, true);
                SmartDragLayout.this.status = EnumC4507b.f37860c;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void scrollTo(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.maxY
            if (r7 <= r0) goto L5
            r7 = r0
        L5:
            int r1 = r5.minY
            if (r7 >= r1) goto La
            r7 = r1
        La:
            int r2 = r7 - r1
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            int r0 = r0 - r1
            float r0 = (float) r0
            float r2 = r2 / r0
            int r0 = r5.getScrollY()
            if (r7 <= r0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r5.isScrollUp = r0
            com.lxj.xpopup.widget.SmartDragLayout$OnCloseListener r0 = r5.listener
            if (r0 == 0) goto L4d
            boolean r1 = r5.isUserClose
            if (r1 == 0) goto L37
            r1 = 0
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L37
            u8.b r1 = r5.status
            u8.b r4 = u8.EnumC4507b.f37859b
            if (r1 == r4) goto L37
            r5.status = r4
            r0.onClose()
            goto L46
        L37:
            int r1 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r1 != 0) goto L46
            u8.b r1 = r5.status
            u8.b r3 = u8.EnumC4507b.f37858a
            if (r1 == r3) goto L46
            r5.status = r3
            r0.onOpen()
        L46:
            com.lxj.xpopup.widget.SmartDragLayout$OnCloseListener r0 = r5.listener
            boolean r1 = r5.isScrollUp
            r0.onDrag(r7, r2, r1)
        L4d:
            super.scrollTo(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.SmartDragLayout.scrollTo(int, int):void");
    }

    public void setDuration(int i7) {
        this.duration = i7;
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.listener = onCloseListener;
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.enableDrag = true;
        this.dismissOnTouchOutside = true;
        this.isUserClose = false;
        this.isThreeDrag = false;
        this.status = EnumC4507b.f37859b;
        this.duration = 400;
        this.scroller = new OverScroller(context);
    }
}
