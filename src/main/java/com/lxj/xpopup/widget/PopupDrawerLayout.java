package com.lxj.xpopup.widget;

import M.AbstractC0561e0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import g0.AbstractC3497d;
import g0.C3498e;
import java.util.WeakHashMap;
import u8.EnumC4507b;
import u8.c;
import w8.a;

/* JADX INFO: loaded from: classes3.dex */
public class PopupDrawerLayout extends FrameLayout {
    AbstractC3497d callback;
    boolean canChildScrollLeft;
    float downX;
    float downY;
    C3498e dragHelper;
    public boolean enableDrag;
    float fraction;
    boolean hasLayout;
    public boolean isDismissOnTouchOutside;
    boolean isIntercept;
    boolean isToLeft;
    private OnCloseListener listener;
    View mChild;
    View placeHolder;
    public c position;
    EnumC4507b status;
    float ty;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f24180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f24181y;

    public interface OnCloseListener {
        void onClose();

        void onDrag(int i7, float f5, boolean z3);

        void onOpen();
    }

    public PopupDrawerLayout(Context context) {
        this(context, null);
    }

    private boolean canScroll(ViewGroup viewGroup, float f5, float f10, int i7) {
        for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
            View childAt = viewGroup.getChildAt(i9);
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            int i10 = iArr[0];
            if (a.g(f5, f10, new Rect(i10, iArr[1], childAt.getWidth() + i10, childAt.getHeight() + iArr[1]))) {
                if (childAt instanceof ViewGroup) {
                    if (childAt instanceof ViewPager) {
                        ViewPager viewPager = (ViewPager) childAt;
                        if (i7 != 0) {
                            return viewPager.canScrollHorizontally(i7);
                        }
                        if (!viewPager.canScrollHorizontally(-1)) {
                            viewPager.canScrollHorizontally(1);
                        }
                        return viewPager.canScrollHorizontally(-1) || viewPager.canScrollHorizontally(1);
                    }
                    if (childAt instanceof HorizontalScrollView) {
                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) childAt;
                        return i7 == 0 ? horizontalScrollView.canScrollHorizontally(-1) || horizontalScrollView.canScrollHorizontally(1) : horizontalScrollView.canScrollHorizontally(i7);
                    }
                    if (!(childAt instanceof ViewPager2)) {
                        return canScroll((ViewGroup) childAt, f5, f10, i7);
                    }
                    RecyclerView recyclerView = (RecyclerView) ((ViewPager2) childAt).getChildAt(0);
                    return recyclerView.canScrollHorizontally(-1) || recyclerView.canScrollHorizontally(1);
                }
                if ((childAt instanceof AbsSeekBar) && childAt.isEnabled()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fixLeft(int i7) {
        c cVar = this.position;
        if (cVar == c.f37863a) {
            if (i7 < (-this.mChild.getMeasuredWidth())) {
                i7 = -this.mChild.getMeasuredWidth();
            }
            if (i7 > 0) {
                return 0;
            }
            return i7;
        }
        if (cVar != c.f37864b) {
            return i7;
        }
        if (i7 < getMeasuredWidth() - this.mChild.getMeasuredWidth()) {
            i7 = getMeasuredWidth() - this.mChild.getMeasuredWidth();
        }
        return i7 > getMeasuredWidth() ? getMeasuredWidth() : i7;
    }

    public void close() {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.3
            @Override // java.lang.Runnable
            public void run() {
                C3498e c3498e = PopupDrawerLayout.this.dragHelper;
                c3498e.a();
                if (c3498e.f32009a == 2) {
                    OverScroller overScroller = c3498e.f32022p;
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    overScroller.abortAnimation();
                    int currX2 = overScroller.getCurrX();
                    int currY2 = overScroller.getCurrY();
                    c3498e.f32023q.onViewPositionChanged(c3498e.f32024r, currX2, currY2, currX2 - currX, currY2 - currY);
                }
                c3498e.n(0);
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                C3498e c3498e2 = popupDrawerLayout.dragHelper;
                View view = popupDrawerLayout.mChild;
                c3498e2.q(view, popupDrawerLayout.position == c.f37863a ? -view.getMeasuredWidth() : popupDrawerLayout.getMeasuredWidth(), 0);
                PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                popupDrawerLayout2.postInvalidateOnAnimation();
            }
        });
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.dragHelper.f(true)) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ty = getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.placeHolder = getChildAt(0);
        this.mChild = getChildAt(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.enableDrag
            if (r0 != 0) goto L9
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L9:
            g0.e r0 = r5.dragHelper
            r1 = 1
            boolean r0 = r0.f(r1)
            if (r0 != 0) goto La3
            u8.b r0 = r5.status
            u8.b r2 = u8.EnumC4507b.f37859b
            if (r0 != r2) goto L1a
            goto La3
        L1a:
            float r0 = r6.getX()
            float r2 = r5.f24180x
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = 0
            if (r0 >= 0) goto L27
            r0 = r1
            goto L28
        L27:
            r0 = r2
        L28:
            r5.isToLeft = r0
            float r0 = r6.getX()
            r5.f24180x = r0
            float r0 = r6.getY()
            r5.f24181y = r0
            int r0 = r6.getAction()
            if (r0 == 0) goto L62
            if (r0 == r1) goto L5c
            r3 = 2
            if (r0 == r3) goto L45
            r2 = 3
            if (r0 == r2) goto L5c
            goto L6e
        L45:
            float r0 = r5.f24180x
            float r3 = r5.downX
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            float r3 = r5.f24181y
            float r4 = r5.downY
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L6e
            return r2
        L5c:
            r0 = 0
            r5.f24180x = r0
            r5.f24181y = r0
            goto L6e
        L62:
            float r0 = r6.getX()
            r5.downX = r0
            float r0 = r6.getY()
            r5.downY = r0
        L6e:
            float r0 = r6.getX()
            float r2 = r6.getY()
            boolean r0 = r5.canScroll(r5, r0, r2, r1)
            r5.canChildScrollLeft = r0
            g0.e r0 = r5.dragHelper
            boolean r0 = r0.p(r6)
            r5.isIntercept = r0
            boolean r1 = r5.isToLeft
            if (r1 == 0) goto L8d
            boolean r1 = r5.canChildScrollLeft
            if (r1 != 0) goto L8d
            return r0
        L8d:
            float r0 = r6.getX()
            float r1 = r6.getY()
            boolean r0 = r5.canScroll(r5, r0, r1)
            if (r0 != 0) goto L9e
            boolean r6 = r5.isIntercept
            return r6
        L9e:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PopupDrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        this.placeHolder.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (this.hasLayout) {
            View view = this.mChild;
            view.layout(view.getLeft(), this.mChild.getTop(), this.mChild.getRight(), this.mChild.getMeasuredHeight());
            return;
        }
        if (this.position == c.f37863a) {
            View view2 = this.mChild;
            view2.layout(-view2.getMeasuredWidth(), 0, 0, getMeasuredHeight());
        } else {
            this.mChild.layout(getMeasuredWidth(), 0, this.mChild.getMeasuredWidth() + getMeasuredWidth(), getMeasuredHeight());
        }
        this.hasLayout = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.enableDrag) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.dragHelper.f(true)) {
            return true;
        }
        this.dragHelper.j(motionEvent);
        return true;
    }

    public void open() {
        post(new Runnable() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                C3498e c3498e = popupDrawerLayout.dragHelper;
                View view = popupDrawerLayout.mChild;
                c3498e.q(view, popupDrawerLayout.position == c.f37863a ? 0 : view.getLeft() - PopupDrawerLayout.this.mChild.getMeasuredWidth(), 0);
                PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                popupDrawerLayout2.postInvalidateOnAnimation();
            }
        });
    }

    public void setDrawerPosition(c cVar) {
        this.position = cVar;
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.listener = onCloseListener;
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopupDrawerLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.status = null;
        this.position = c.f37863a;
        this.fraction = 0.0f;
        this.enableDrag = true;
        this.hasLayout = false;
        this.isIntercept = false;
        AbstractC3497d abstractC3497d = new AbstractC3497d() { // from class: com.lxj.xpopup.widget.PopupDrawerLayout.1
            private void calcFraction(int i9, int i10) {
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                c cVar = popupDrawerLayout.position;
                c cVar2 = c.f37863a;
                EnumC4507b enumC4507b = EnumC4507b.f37859b;
                if (cVar == cVar2) {
                    popupDrawerLayout.fraction = ((popupDrawerLayout.mChild.getMeasuredWidth() + i9) * 1.0f) / PopupDrawerLayout.this.mChild.getMeasuredWidth();
                    if (i9 == (-PopupDrawerLayout.this.mChild.getMeasuredWidth()) && PopupDrawerLayout.this.listener != null) {
                        PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                        if (popupDrawerLayout2.status != enumC4507b) {
                            popupDrawerLayout2.status = enumC4507b;
                            popupDrawerLayout2.listener.onClose();
                        }
                    }
                } else if (cVar == c.f37864b) {
                    popupDrawerLayout.fraction = ((popupDrawerLayout.getMeasuredWidth() - i9) * 1.0f) / PopupDrawerLayout.this.mChild.getMeasuredWidth();
                    if (i9 == PopupDrawerLayout.this.getMeasuredWidth() && PopupDrawerLayout.this.listener != null) {
                        PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                        if (popupDrawerLayout3.status != enumC4507b) {
                            popupDrawerLayout3.status = enumC4507b;
                            popupDrawerLayout3.listener.onClose();
                        }
                    }
                }
                if (PopupDrawerLayout.this.listener != null) {
                    PopupDrawerLayout.this.listener.onDrag(i9, PopupDrawerLayout.this.fraction, i10 < 0);
                    PopupDrawerLayout popupDrawerLayout4 = PopupDrawerLayout.this;
                    if (popupDrawerLayout4.fraction == 1.0f) {
                        EnumC4507b enumC4507b2 = popupDrawerLayout4.status;
                        EnumC4507b enumC4507b3 = EnumC4507b.f37858a;
                        if (enumC4507b2 != enumC4507b3) {
                            popupDrawerLayout4.status = enumC4507b3;
                            popupDrawerLayout4.listener.onOpen();
                        }
                    }
                }
            }

            @Override // g0.AbstractC3497d
            public int clampViewPositionHorizontal(@NonNull View view, int i9, int i10) {
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                return view == popupDrawerLayout.placeHolder ? i9 : popupDrawerLayout.fixLeft(i9);
            }

            @Override // g0.AbstractC3497d
            public int getViewHorizontalDragRange(@NonNull View view) {
                return 1;
            }

            @Override // g0.AbstractC3497d
            public void onViewPositionChanged(@NonNull View view, int i9, int i10, int i11, int i12) {
                View view2 = PopupDrawerLayout.this.placeHolder;
                if (view != view2) {
                    calcFraction(i9, i11);
                    return;
                }
                view2.layout(0, 0, view2.getMeasuredWidth(), PopupDrawerLayout.this.placeHolder.getMeasuredHeight());
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                int iFixLeft = popupDrawerLayout.fixLeft(popupDrawerLayout.mChild.getLeft() + i11);
                View view3 = PopupDrawerLayout.this.mChild;
                view3.layout(iFixLeft, view3.getTop(), PopupDrawerLayout.this.mChild.getMeasuredWidth() + iFixLeft, PopupDrawerLayout.this.mChild.getBottom());
                calcFraction(iFixLeft, i11);
            }

            @Override // g0.AbstractC3497d
            public void onViewReleased(@NonNull View view, float f5, float f10) {
                int measuredWidth;
                int measuredWidth2;
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                if (view == popupDrawerLayout.placeHolder && f5 == 0.0f) {
                    if (popupDrawerLayout.isDismissOnTouchOutside) {
                        popupDrawerLayout.close();
                        return;
                    }
                    return;
                }
                View view2 = popupDrawerLayout.mChild;
                if (view == view2 && popupDrawerLayout.isToLeft && !popupDrawerLayout.canChildScrollLeft && f5 < -500.0f) {
                    popupDrawerLayout.close();
                    return;
                }
                if (popupDrawerLayout.position == c.f37863a) {
                    if (f5 < -1000.0f) {
                        measuredWidth2 = view2.getMeasuredWidth();
                    } else {
                        if (PopupDrawerLayout.this.mChild.getLeft() < (-view2.getMeasuredWidth()) / 2) {
                            measuredWidth2 = PopupDrawerLayout.this.mChild.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                    }
                    measuredWidth = -measuredWidth2;
                } else if (f5 > 1000.0f) {
                    measuredWidth = popupDrawerLayout.getMeasuredWidth();
                } else {
                    measuredWidth = view.getLeft() < popupDrawerLayout.getMeasuredWidth() - (PopupDrawerLayout.this.mChild.getMeasuredWidth() / 2) ? PopupDrawerLayout.this.getMeasuredWidth() - PopupDrawerLayout.this.mChild.getMeasuredWidth() : PopupDrawerLayout.this.getMeasuredWidth();
                }
                PopupDrawerLayout popupDrawerLayout2 = PopupDrawerLayout.this;
                popupDrawerLayout2.dragHelper.q(popupDrawerLayout2.mChild, measuredWidth, view.getTop());
                PopupDrawerLayout popupDrawerLayout3 = PopupDrawerLayout.this;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                popupDrawerLayout3.postInvalidateOnAnimation();
            }

            @Override // g0.AbstractC3497d
            public boolean tryCaptureView(@NonNull View view, int i9) {
                PopupDrawerLayout popupDrawerLayout = PopupDrawerLayout.this;
                return (!popupDrawerLayout.enableDrag || popupDrawerLayout.dragHelper.f(true) || PopupDrawerLayout.this.status == EnumC4507b.f37859b) ? false : true;
            }
        };
        this.callback = abstractC3497d;
        this.isDismissOnTouchOutside = true;
        this.dragHelper = new C3498e(getContext(), this, abstractC3497d);
    }

    private boolean canScroll(ViewGroup viewGroup, float f5, float f10) {
        return canScroll(viewGroup, f5, f10, 0);
    }
}
