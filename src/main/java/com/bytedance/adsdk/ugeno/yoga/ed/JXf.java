package com.bytedance.adsdk.ugeno.yoga.ed;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.ZAy.CjQ;
import com.bytedance.adsdk.ugeno.ZAy.qQ;
import com.bytedance.adsdk.ugeno.pc;
import com.bytedance.adsdk.ugeno.yoga.HFI;
import com.bytedance.adsdk.ugeno.yoga.JEb;
import com.bytedance.adsdk.ugeno.yoga.TH;
import com.bytedance.adsdk.ugeno.yoga.bzE;
import com.bytedance.adsdk.ugeno.yoga.cMH;
import com.bytedance.adsdk.ugeno.yoga.par;
import com.bytedance.adsdk.ugeno.yoga.ys;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ViewGroup implements qQ, com.bytedance.adsdk.ugeno.ed.ed {
    private pc JXf;
    private final Map<View, cMH> ZAy;
    private final cMH ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private CjQ f17249pc;

    public JXf(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ed
    public void JXf(View view, int i7) {
        pc(view, i7);
    }

    public cMH ZAy(View view) {
        return this.ZAy.get(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        cMH cmhZAy;
        this.ed.ZAy((com.bytedance.adsdk.ugeno.yoga.qQ) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.ed.ed) {
            throw null;
        }
        super.addView(view, i7, layoutParams);
        if (this.ZAy.containsKey(view)) {
            return;
        }
        if (view instanceof JXf) {
            cmhZAy = ((JXf) view).getYogaNode();
        } else {
            cmhZAy = this.ZAy.containsKey(view) ? this.ZAy.get(view) : par.ZAy();
            cmhZAy.ZAy(view);
            cmhZAy.ZAy((com.bytedance.adsdk.ugeno.yoga.qQ) new ed());
        }
        ZAy((ZAy) view.getLayoutParams(), cmhZAy, view);
        this.ZAy.put(view, cmhZAy);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.ed.ZAy()));
        } else {
            cMH cmh = this.ed;
            cmh.ZAy(cmhZAy, cmh.ZAy());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ZAy;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.ed(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ed
    public void ed(int i7) {
        cMH cmh = this.ed;
        if (cmh != null) {
            ed(cmh, i7);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ZAy(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ZAy(layoutParams);
    }

    public float getBorderRadius() {
        return this.f17249pc.ZAy();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.f17249pc.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getRubIn() {
        return this.f17249pc.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getShine() {
        return this.f17249pc.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.qQ
    public float getStretch() {
        return this.f17249pc.getStretch();
    }

    public cMH getYogaNode() {
        return this.ed;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.ZAy(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.HFI();
        }
        if (!(getParent() instanceof JXf)) {
            ZAy(View.MeasureSpec.makeMeasureSpec(i10 - i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i11 - i9, 1073741824));
        }
        ZAy(this.ed, 0.0f, 0.0f);
        pc pcVar2 = this.JXf;
        if (pcVar2 != null) {
            pcVar2.ZAy(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        if (!(getParent() instanceof JXf)) {
            ZAy(i7, i9);
        }
        pc pcVar = this.JXf;
        if (pcVar != null) {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            setMeasuredDimension(iArrZAy[0], iArrZAy[1]);
        } else {
            setMeasuredDimension(Math.round(this.ed.CjQ()), Math.round(this.ed.JEb()));
        }
        pc pcVar2 = this.JXf;
        if (pcVar2 != null) {
            pcVar2.ys();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    public void pc(View view, int i7) {
        int iZAy;
        view.setVisibility(i7);
        try {
            cMH cmh = this.ZAy.get(view);
            Object tag = view.getTag(151060224);
            if (i7 != 0) {
                if (i7 != 8 || (iZAy = this.ed.ZAy(cmh)) == -1) {
                    return;
                }
                this.ed.ed(iZAy);
                view.setTag(151060224, Integer.valueOf(iZAy));
                ZAy(this.ed);
                return;
            }
            if (tag == null || this.ed.ZAy(cmh) != -1) {
                return;
            }
            int iIntValue = ((Integer) tag).intValue();
            if (iIntValue < this.ed.ZAy()) {
                this.ed.ZAy(this.ZAy.get(view), iIntValue);
            } else {
                this.ed.ZAy(this.ZAy.get(view), this.ed.ZAy());
            }
            ZAy(this.ed);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ZAy(getChildAt(i7), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ZAy(getChildAt(i7), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        ZAy(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i7) {
        ZAy(getChildAt(i7), false);
        super.removeViewAt(i7);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        ZAy(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i7, int i9) {
        for (int i10 = i7; i10 < i7 + i9; i10++) {
            ZAy(getChildAt(i10), false);
        }
        super.removeViews(i7, i9);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i7, int i9) {
        for (int i10 = i7; i10 < i7 + i9; i10++) {
            ZAy(getChildAt(i10), true);
        }
        super.removeViewsInLayout(i7, i9);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        this.f17249pc.ZAy(i7);
    }

    public void setBorderRadius(float f5) {
        this.f17249pc.ZAy(f5);
    }

    public void setRipple(float f5) {
        CjQ cjQ = this.f17249pc;
        if (cjQ != null) {
            cjQ.ed(f5);
        }
    }

    public void setRubIn(float f5) {
        CjQ cjQ = this.f17249pc;
        if (cjQ != null) {
            cjQ.ys(f5);
        }
    }

    public void setShine(float f5) {
        CjQ cjQ = this.f17249pc;
        if (cjQ != null) {
            cjQ.JXf(f5);
        }
    }

    public void setStretch(float f5) {
        CjQ cjQ = this.f17249pc;
        if (cjQ != null) {
            cjQ.pc(f5);
        }
    }

    public JXf(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f17249pc = new CjQ(this);
        cMH cmhZAy = par.ZAy();
        this.ed = cmhZAy;
        this.ZAy = new HashMap();
        cmhZAy.ZAy(this);
        cmhZAy.ZAy((com.bytedance.adsdk.ugeno.yoga.qQ) new ed());
        ZAy((ZAy) generateDefaultLayoutParams(), cmhZAy, this);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ed
    public void ZAy(int i7) {
        cMH cmh = this.ed;
        if (cmh != null) {
            ZAy(cmh, i7);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ed
    public void ed(View view, int i7) {
        cMH cmhZAy;
        if (view == null || (cmhZAy = ZAy(view)) == null) {
            return;
        }
        ed(cmhZAy, i7);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ed
    public void ZAy(View view, int i7) {
        cMH cmhZAy;
        if (view == null || (cmhZAy = ZAy(view)) == null) {
            return;
        }
        ZAy(cmhZAy, i7);
        view.requestLayout();
    }

    private void ed(cMH cmh, int i7) {
        if (i7 == -1) {
            cmh.qQ(100.0f);
        } else if (i7 == -2) {
            cmh.ys();
        } else {
            cmh.HFI(i7);
        }
    }

    private void ZAy(cMH cmh, int i7) {
        if (i7 == -1) {
            cmh.ys(100.0f);
        } else if (i7 == -2) {
            cmh.pc();
        } else {
            cmh.pc(i7);
        }
    }

    public static class ed implements com.bytedance.adsdk.ugeno.yoga.qQ {
        @Override // com.bytedance.adsdk.ugeno.yoga.qQ
        public long ZAy(cMH cmh, float f5, com.bytedance.adsdk.ugeno.yoga.CjQ cjQ, float f10, com.bytedance.adsdk.ugeno.yoga.CjQ cjQ2) {
            View view = (View) cmh.cMH();
            if (view == null || (view instanceof JXf)) {
                return JEb.ZAy(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f5, ZAy(cjQ)), View.MeasureSpec.makeMeasureSpec((int) f10, ZAy(cjQ2)));
            return JEb.ZAy(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int ZAy(com.bytedance.adsdk.ugeno.yoga.CjQ cjQ) {
            if (cjQ == com.bytedance.adsdk.ugeno.yoga.CjQ.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return cjQ == com.bytedance.adsdk.ugeno.yoga.CjQ.EXACTLY ? 1073741824 : 0;
        }
    }

    public static class ZAy extends ViewGroup.LayoutParams {
        private float CjQ;
        private float GEA;
        private float HFI;
        private float JEb;
        private float JXf;
        private float NJ;
        private float QgL;
        private float TH;
        private float YF;
        SparseArray<Float> ZAy;
        private float blP;
        private float bzE;
        private float cMH;
        SparseArray<String> ed;
        private float par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private float f17250pc;
        private float qQ;
        private float uLe;
        private float ys;

        public ZAy(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof ZAy) {
                ZAy zAy = (ZAy) layoutParams;
                this.ZAy = zAy.ZAy.clone();
                this.ed = zAy.ed.clone();
                return;
            }
            this.ZAy = new SparseArray<>();
            this.ed = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.ZAy.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.ZAy.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void CjQ(float f5) {
            this.bzE = f5;
            this.ZAy.put(11, Float.valueOf(f5));
        }

        public void GEA(float f5) {
            this.uLe = f5;
            this.ZAy.put(25, Float.valueOf(f5));
        }

        public void HFI(float f5) {
            this.QgL = f5;
            this.ZAy.put(14, Float.valueOf(f5));
        }

        public void JEb(float f5) {
            this.GEA = f5;
            this.ZAy.put(12, Float.valueOf(f5));
        }

        public void JXf(float f5) {
            this.JEb = f5;
            this.ZAy.put(7, Float.valueOf(f5));
        }

        public void NJ(float f5) {
            this.YF = f5;
            this.ZAy.put(27, Float.valueOf(f5));
        }

        public void QgL(float f5) {
            this.f17250pc = f5;
            this.ZAy.put(18, Float.valueOf(f5));
        }

        public void TH(float f5) {
            this.ys = f5;
            this.ZAy.put(19, Float.valueOf(f5));
        }

        public void ZAy(float f5) {
            this.qQ = f5;
            this.ZAy.put(5, Float.valueOf(f5));
        }

        public void bzE(float f5) {
            this.HFI = f5;
            this.ZAy.put(20, Float.valueOf(f5));
        }

        public void cMH(float f5) {
            this.NJ = f5;
            this.ZAy.put(13, Float.valueOf(f5));
        }

        public void ed(float f5) {
            this.CjQ = f5;
            this.ZAy.put(6, Float.valueOf(f5));
        }

        public void par(float f5) {
            this.JXf = f5;
            this.ZAy.put(17, Float.valueOf(f5));
        }

        public void pc(float f5) {
            this.cMH = f5;
            this.ZAy.put(8, Float.valueOf(f5));
        }

        public void qQ(float f5) {
            this.TH = f5;
            this.ZAy.put(10, Float.valueOf(f5));
        }

        public void uLe(float f5) {
            this.blP = f5;
            this.ZAy.put(28, Float.valueOf(f5));
        }

        public void ys(float f5) {
            this.par = f5;
            this.ZAy.put(9, Float.valueOf(f5));
        }

        public ZAy(int i7, int i9) {
            super(i7, i9);
            this.ZAy = new SparseArray<>();
            this.ed = new SparseArray<>();
            if (i7 == -2 || i7 == -1 || i7 >= 0) {
                this.ZAy.put(15, Float.valueOf(i7));
            }
            if (i9 == -2 || i9 == -1 || i9 >= 0) {
                this.ZAy.put(16, Float.valueOf(i9));
            }
        }
    }

    private void ZAy(cMH cmh) {
        if (cmh.ed() != null) {
            ZAy(cmh.ed());
        } else {
            cmh.ZAy(Float.NaN, Float.NaN);
        }
    }

    private void ZAy(View view, boolean z3) {
        cMH cmh = this.ZAy.get(view);
        if (cmh == null) {
            return;
        }
        cMH cmhEd = cmh.ed();
        int i7 = 0;
        while (true) {
            if (i7 >= cmhEd.ZAy()) {
                break;
            }
            if (cmhEd.ZAy(i7).equals(cmh)) {
                cmhEd.ed(i7);
                break;
            }
            i7++;
        }
        cmh.ZAy((Object) null);
        this.ZAy.remove(view);
        if (z3) {
            this.ed.ZAy(Float.NaN, Float.NaN);
        }
    }

    private void ZAy(cMH cmh, float f5, float f10) {
        View view = (View) cmh.cMH();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(cmh.HFI() + f5);
            int iRound2 = Math.round(cmh.qQ() + f10);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(cmh.CjQ()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(cmh.JEb()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iZAy = cmh.ZAy();
        for (int i7 = 0; i7 < iZAy; i7++) {
            if (equals(view)) {
                ZAy(cmh.ZAy(i7), f5, f10);
            } else if (!(view instanceof JXf)) {
                ZAy(cmh.ZAy(i7), cmh.HFI() + f5, cmh.qQ() + f10);
            }
        }
    }

    private void ZAy(int i7, int i9) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i9);
        if (mode2 == 1073741824) {
            this.ed.HFI(size2);
        }
        if (mode == 1073741824) {
            this.ed.pc(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.ed.par(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.ed.cMH(size);
        }
        this.ed.ZAy(Float.NaN, Float.NaN);
    }

    public static void ZAy(ZAy zAy, cMH cmh, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.JXf.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.LEFT, r0.left);
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.TOP, r0.top);
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.RIGHT, r0.right);
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.BOTTOM, r0.bottom);
            }
        }
        for (int i7 = 0; i7 < zAy.ZAy.size(); i7++) {
            int iKeyAt = zAy.ZAy.keyAt(i7);
            float fFloatValue = zAy.ZAy.valueAt(i7).floatValue();
            if (iKeyAt == 4) {
                cmh.JXf(com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                cmh.QgL(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    cmh.JXf();
                } else {
                    cmh.JXf(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                cmh.ZAy(ys.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                cmh.ZAy(fFloatValue);
            } else if (iKeyAt == 7) {
                cmh.ed(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    cmh.qQ(100.0f);
                } else if (fFloatValue == -2.0f) {
                    cmh.ys();
                } else {
                    cmh.HFI(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.pc.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                cmh.ZAy(HFI.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.pc.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.pc.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                cmh.ZAy(com.bytedance.adsdk.ugeno.yoga.pc.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                cmh.JEb(fFloatValue);
            } else if (iKeyAt == 27) {
                cmh.CjQ(fFloatValue);
            } else if (iKeyAt == 22) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                cmh.ed(com.bytedance.adsdk.ugeno.yoga.pc.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                cmh.JXf(com.bytedance.adsdk.ugeno.yoga.pc.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                cmh.JXf(com.bytedance.adsdk.ugeno.yoga.pc.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                cmh.JXf(com.bytedance.adsdk.ugeno.yoga.pc.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                cmh.JXf(com.bytedance.adsdk.ugeno.yoga.pc.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                cmh.ZAy(TH.ZAy(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    cmh.ys(100.0f);
                } else if (fFloatValue == -2.0f) {
                    cmh.pc();
                } else {
                    cmh.pc(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                cmh.ZAy(bzE.ZAy(Math.round(fFloatValue)));
            }
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.JXf = jXf;
    }
}
