package com.lxj.xpopup.widget;

import M.AbstractC0561e0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import g0.AbstractC3497d;
import g0.C3498e;
import java.util.WeakHashMap;
import v8.InterfaceC4532b;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoViewContainer extends FrameLayout {
    private static final String TAG = "PhotoViewContainer";
    private int HideTopThreshold;
    AbstractC3497d cb;
    private InterfaceC4532b dragChangeListener;
    private C3498e dragHelper;
    public boolean isReleasing;
    boolean isVertical;
    private int maxOffset;
    private float touchX;
    private float touchY;
    public ViewPager viewPager;

    public PhotoViewContainer(@NonNull Context context) {
        this(context, null);
    }

    public static /* synthetic */ InterfaceC4532b access$100(PhotoViewContainer photoViewContainer) {
        photoViewContainer.getClass();
        return null;
    }

    private View getCurrentImageView() {
        ViewPager viewPager = this.viewPager;
        FrameLayout frameLayout = (FrameLayout) viewPager.getChildAt(viewPager.getCurrentItem());
        if (frameLayout == null) {
            return null;
        }
        return frameLayout.getChildAt(0);
    }

    private void init() {
        this.HideTopThreshold = dip2px(this.HideTopThreshold);
        this.dragHelper = new C3498e(getContext(), this, this.cb);
        setBackgroundColor(0);
    }

    private boolean isTopOrBottomEnd() {
        getCurrentImageView();
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.dragHelper.f(false)) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    public int dip2px(float f5) {
        return (int) ((f5 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:6:0x000c, B:15:0x001c, B:19:0x003d, B:20:0x004c, B:21:0x0054), top: B:26:0x000c }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getPointerCount()
            r1 = 1
            if (r0 <= r1) goto Lc
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        Lc:
            int r0 = r6.getAction()     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L54
            r2 = 0
            if (r0 == r1) goto L4c
            r3 = 2
            if (r0 == r3) goto L1c
            r1 = 3
            if (r0 == r1) goto L4c
            goto L60
        L1c:
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            float r3 = r5.touchX     // Catch: java.lang.Exception -> L60
            float r0 = r0 - r3
            float r3 = r6.getY()     // Catch: java.lang.Exception -> L60
            float r4 = r5.touchY     // Catch: java.lang.Exception -> L60
            float r3 = r3 - r4
            androidx.viewpager.widget.ViewPager r4 = r5.viewPager     // Catch: java.lang.Exception -> L60
            r4.dispatchTouchEvent(r6)     // Catch: java.lang.Exception -> L60
            float r3 = java.lang.Math.abs(r3)     // Catch: java.lang.Exception -> L60
            float r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L60
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3c
            goto L3d
        L3c:
            r1 = r2
        L3d:
            r5.isVertical = r1     // Catch: java.lang.Exception -> L60
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            r5.touchX = r0     // Catch: java.lang.Exception -> L60
            float r0 = r6.getY()     // Catch: java.lang.Exception -> L60
            r5.touchY = r0     // Catch: java.lang.Exception -> L60
            goto L60
        L4c:
            r0 = 0
            r5.touchX = r0     // Catch: java.lang.Exception -> L60
            r5.touchY = r0     // Catch: java.lang.Exception -> L60
            r5.isVertical = r2     // Catch: java.lang.Exception -> L60
            goto L60
        L54:
            float r0 = r6.getX()     // Catch: java.lang.Exception -> L60
            r5.touchX = r0     // Catch: java.lang.Exception -> L60
            float r0 = r6.getY()     // Catch: java.lang.Exception -> L60
            r5.touchY = r0     // Catch: java.lang.Exception -> L60
        L60:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PhotoViewContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isReleasing = false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.viewPager = (ViewPager) getChildAt(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zP = this.dragHelper.p(motionEvent);
        if (motionEvent.getPointerCount() > 1 && motionEvent.getAction() == 2) {
            return false;
        }
        if (isTopOrBottomEnd() && this.isVertical) {
            return true;
        }
        return zP && this.isVertical;
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.maxOffset = getHeight() / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        try {
            this.dragHelper.j(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnDragChangeListener(InterfaceC4532b interfaceC4532b) {
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.HideTopThreshold = 80;
        this.isReleasing = false;
        this.isVertical = false;
        this.cb = new AbstractC3497d() { // from class: com.lxj.xpopup.widget.PhotoViewContainer.1
            @Override // g0.AbstractC3497d
            public int clampViewPositionVertical(@NonNull View view, int i9, int i10) {
                int top = (i10 / 2) + PhotoViewContainer.this.viewPager.getTop();
                return top >= 0 ? Math.min(top, PhotoViewContainer.this.maxOffset) : -Math.min(-top, PhotoViewContainer.this.maxOffset);
            }

            @Override // g0.AbstractC3497d
            public int getViewVerticalDragRange(@NonNull View view) {
                return 1;
            }

            @Override // g0.AbstractC3497d
            public void onViewPositionChanged(@NonNull View view, int i9, int i10, int i11, int i12) {
                ViewPager viewPager = PhotoViewContainer.this.viewPager;
                if (view != viewPager) {
                    viewPager.offsetTopAndBottom(i12);
                }
                float fAbs = 1.0f - (((Math.abs(i10) * 1.0f) / PhotoViewContainer.this.maxOffset) * 0.2f);
                PhotoViewContainer.this.viewPager.setScaleX(fAbs);
                PhotoViewContainer.this.viewPager.setScaleY(fAbs);
                view.setScaleX(fAbs);
                view.setScaleY(fAbs);
                PhotoViewContainer.access$100(PhotoViewContainer.this);
            }

            @Override // g0.AbstractC3497d
            public void onViewReleased(@NonNull View view, float f5, float f10) {
                if (Math.abs(view.getTop()) > PhotoViewContainer.this.HideTopThreshold) {
                    PhotoViewContainer.access$100(PhotoViewContainer.this);
                    return;
                }
                PhotoViewContainer.this.dragHelper.q(PhotoViewContainer.this.viewPager, 0, 0);
                PhotoViewContainer.this.dragHelper.q(view, 0, 0);
                PhotoViewContainer photoViewContainer = PhotoViewContainer.this;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                photoViewContainer.postInvalidateOnAnimation();
            }

            @Override // g0.AbstractC3497d
            public boolean tryCaptureView(@NonNull View view, int i9) {
                return !PhotoViewContainer.this.isReleasing;
            }
        };
        init();
    }
}
