package com.lxj.xpopup.widget;

import M.AbstractC0561e0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import g0.AbstractC3497d;
import g0.C3498e;
import java.util.WeakHashMap;
import u8.EnumC4506a;

/* JADX INFO: loaded from: classes3.dex */
public class PositionPopupContainer extends FrameLayout {
    private static final String TAG = "PositionPopupContainer";
    boolean canIntercept;
    AbstractC3497d cb;
    public View child;
    private C3498e dragHelper;
    public EnumC4506a dragOrientation;
    public float dragRatio;
    public boolean enableDrag;
    private OnPositionDragListener positionDragListener;
    int touchSlop;
    private float touchX;
    private float touchY;

    public interface OnPositionDragListener {
        void onDismiss();
    }

    public PositionPopupContainer(@NonNull Context context) {
        this(context, null);
    }

    private void init() {
        this.dragHelper = new C3498e(getContext(), this, this.cb);
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.dragHelper.f(false)) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x000c, B:15:0x001b, B:19:0x0043, B:20:0x0052, B:21:0x0058), top: B:28:0x000c }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getPointerCount()
            r1 = 1
            if (r0 > r1) goto L69
            boolean r0 = r9.enableDrag
            if (r0 != 0) goto Lc
            goto L69
        Lc:
            int r0 = r10.getAction()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L58
            if (r0 == r1) goto L52
            r2 = 2
            if (r0 == r2) goto L1b
            r1 = 3
            if (r0 == r1) goto L52
            goto L64
        L1b:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            float r2 = r9.touchX     // Catch: java.lang.Exception -> L64
            float r0 = r0 - r2
            float r2 = r10.getY()     // Catch: java.lang.Exception -> L64
            float r3 = r9.touchY     // Catch: java.lang.Exception -> L64
            float r2 = r2 - r3
            double r3 = (double) r0     // Catch: java.lang.Exception -> L64
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)     // Catch: java.lang.Exception -> L64
            double r7 = (double) r2     // Catch: java.lang.Exception -> L64
            double r5 = java.lang.Math.pow(r7, r5)     // Catch: java.lang.Exception -> L64
            double r3 = r3 + r5
            double r2 = java.lang.Math.sqrt(r3)     // Catch: java.lang.Exception -> L64
            int r0 = r9.touchSlop     // Catch: java.lang.Exception -> L64
            double r4 = (double) r0     // Catch: java.lang.Exception -> L64
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L42
            goto L43
        L42:
            r1 = 0
        L43:
            r9.canIntercept = r1     // Catch: java.lang.Exception -> L64
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L52:
            r0 = 0
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
            goto L64
        L58:
            float r0 = r10.getX()     // Catch: java.lang.Exception -> L64
            r9.touchX = r0     // Catch: java.lang.Exception -> L64
            float r0 = r10.getY()     // Catch: java.lang.Exception -> L64
            r9.touchY = r0     // Catch: java.lang.Exception -> L64
        L64:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        L69:
            boolean r10 = super.dispatchTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.widget.PositionPopupContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.enableDrag) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.dragHelper.p(motionEvent);
        return this.dragHelper.p(motionEvent) || this.canIntercept;
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        this.child = getChildAt(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1 || !this.enableDrag) {
            return false;
        }
        try {
            this.dragHelper.j(motionEvent);
        } catch (Exception unused) {
        }
        return true;
    }

    public void setOnPositionDragChangeListener(OnPositionDragListener onPositionDragListener) {
        this.positionDragListener = onPositionDragListener;
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PositionPopupContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.dragRatio = 0.2f;
        this.enableDrag = false;
        this.dragOrientation = EnumC4506a.f37853a;
        this.canIntercept = false;
        this.cb = new AbstractC3497d() { // from class: com.lxj.xpopup.widget.PositionPopupContainer.1
            @Override // g0.AbstractC3497d
            public int clampViewPositionHorizontal(@NonNull View view, int i9, int i10) {
                EnumC4506a enumC4506a = PositionPopupContainer.this.dragOrientation;
                if (enumC4506a == EnumC4506a.f37855c) {
                    if (i10 < 0) {
                        return i9;
                    }
                    return 0;
                }
                if (enumC4506a != EnumC4506a.f37856d || i10 <= 0) {
                    return 0;
                }
                return i9;
            }

            @Override // g0.AbstractC3497d
            public int clampViewPositionVertical(@NonNull View view, int i9, int i10) {
                EnumC4506a enumC4506a = PositionPopupContainer.this.dragOrientation;
                if (enumC4506a == EnumC4506a.f37853a) {
                    if (i10 < 0) {
                        return i9;
                    }
                    return 0;
                }
                if (enumC4506a != EnumC4506a.f37854b || i10 <= 0) {
                    return 0;
                }
                return i9;
            }

            @Override // g0.AbstractC3497d
            public int getViewHorizontalDragRange(@NonNull View view) {
                EnumC4506a enumC4506a = PositionPopupContainer.this.dragOrientation;
                return (enumC4506a == EnumC4506a.f37855c || enumC4506a == EnumC4506a.f37856d) ? 1 : 0;
            }

            @Override // g0.AbstractC3497d
            public int getViewVerticalDragRange(@NonNull View view) {
                EnumC4506a enumC4506a = PositionPopupContainer.this.dragOrientation;
                return (enumC4506a == EnumC4506a.f37853a || enumC4506a == EnumC4506a.f37854b) ? 1 : 0;
            }

            @Override // g0.AbstractC3497d
            public void onViewPositionChanged(@NonNull View view, int i9, int i10, int i11, int i12) {
            }

            @Override // g0.AbstractC3497d
            public void onViewReleased(@NonNull View view, float f5, float f10) {
                float measuredWidth = view.getMeasuredWidth() * PositionPopupContainer.this.dragRatio;
                float measuredHeight = view.getMeasuredHeight();
                PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
                float f11 = measuredHeight * positionPopupContainer.dragRatio;
                if ((positionPopupContainer.dragOrientation == EnumC4506a.f37855c && view.getLeft() < (-measuredWidth)) || ((PositionPopupContainer.this.dragOrientation == EnumC4506a.f37856d && view.getRight() > view.getMeasuredWidth() + measuredWidth) || ((PositionPopupContainer.this.dragOrientation == EnumC4506a.f37853a && view.getTop() < (-f11)) || (PositionPopupContainer.this.dragOrientation == EnumC4506a.f37854b && view.getBottom() > view.getMeasuredHeight() + f11)))) {
                    PositionPopupContainer.this.positionDragListener.onDismiss();
                    return;
                }
                PositionPopupContainer.this.dragHelper.q(view, 0, 0);
                PositionPopupContainer positionPopupContainer2 = PositionPopupContainer.this;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                positionPopupContainer2.postInvalidateOnAnimation();
            }

            @Override // g0.AbstractC3497d
            public boolean tryCaptureView(@NonNull View view, int i9) {
                PositionPopupContainer positionPopupContainer = PositionPopupContainer.this;
                return view == positionPopupContainer.child && positionPopupContainer.enableDrag;
            }
        };
        init();
    }
}
