package com.example.shortsky.common.view.slider;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.litao.slider.NiftySlider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/example/shortsky/common/view/slider/SliderTouchAreaView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SliderTouchAreaView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public NiftySlider f19217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f19219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MotionEvent f19222g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderTouchAreaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19216a = View.generateViewId();
        this.f19220e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getAction()
            r1 = 0
            if (r0 == 0) goto L6b
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L55
            r4 = 2
            if (r0 == r4) goto L17
            r4 = 3
            if (r0 == r4) goto L55
            goto L7f
        L17:
            float r0 = r6.getX()
            float r1 = r5.f19218c
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r1 = r6.getY()
            float r4 = r5.f19219d
            float r1 = r1 - r4
            java.lang.Math.abs(r1)
            int r1 = r5.f19220e
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L37
            boolean r0 = r5.f19221f
            if (r0 == 0) goto L7f
        L37:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            r5.f19221f = r3
            android.view.MotionEvent r0 = r5.f19222g
            if (r0 == 0) goto L4b
            com.litao.slider.NiftySlider r1 = r5.f19217b
            if (r1 == 0) goto L4b
            r1.onTouchEvent(r0)
        L4b:
            r5.f19222g = r2
            com.litao.slider.NiftySlider r0 = r5.f19217b
            if (r0 == 0) goto L7f
            r0.onTouchEvent(r6)
            goto L7f
        L55:
            r5.f19222g = r2
            boolean r0 = r5.f19221f
            if (r0 == 0) goto L63
            com.litao.slider.NiftySlider r0 = r5.f19217b
            if (r0 == 0) goto L62
            r0.onTouchEvent(r6)
        L62:
            return r3
        L63:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L7f
        L6b:
            r5.f19221f = r1
            float r0 = r6.getX()
            r5.f19218c = r0
            float r0 = r6.getY()
            r5.f19219d = r0
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r6)
            r5.f19222g = r0
        L7f:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.common.view.slider.SliderTouchAreaView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i7 = this.f19216a;
        if (findViewById(i7) == null) {
            View textView = new TextView(getContext());
            textView.setId(i7);
            textView.setClickable(true);
            d dVar = new d(0, 0);
            dVar.f9479e = 0;
            dVar.f9487i = 0;
            dVar.f9485h = 0;
            dVar.f9491l = 0;
            addViewInLayout(textView, 0, dVar);
        }
    }
}
