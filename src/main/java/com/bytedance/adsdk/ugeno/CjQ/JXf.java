package com.bytedance.adsdk.ugeno.CjQ;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ViewGroup {
    private boolean Al;
    private int Bc;
    private final ed CjQ;
    private VelocityTracker DZJ;
    private boolean Dh;
    private float Dvk;
    private HFI GEA;
    private final Rect JEb;
    com.bytedance.adsdk.ugeno.CjQ.ed JXf;

    /* JADX INFO: renamed from: Ka, reason: collision with root package name */
    private int f17200Ka;
    private int NJ;
    private int NK;
    private float OB;
    private ClassLoader QgL;
    private int RMZ;
    private EdgeEffect RW;
    private final Runnable Re;
    private float SEt;
    private Scroller TH;
    private float VN;
    private boolean Vgq;
    private int XC;
    private int YF;
    private int ZAy;
    private pc Zei;
    private boolean Ztl;
    private boolean Zv;
    private int bE;
    private pc bkN;
    private int blP;
    private boolean bzE;
    private int cMH;
    private List<Object> gon;
    private int gp;
    private int hjQ;
    private int iXK;
    private boolean lU;
    private int lw;
    private int ms;
    private ys mtK;
    private ArrayList<View> nEt;
    private float nZD;
    private int pOH;
    private Parcelable par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    int f17201pc;
    private final ArrayList<ed> qQ;
    private List<pc> qld;
    private int th;
    private float uBq;
    private int uH;
    private Drawable uLe;
    private boolean uk;
    private EdgeEffect yZ;
    private boolean ycf;
    private int zEM;
    private boolean zJF;
    static final int[] ed = {R.attr.layout_gravity};
    private static final Comparator<ed> ys = new Comparator<ed>() { // from class: com.bytedance.adsdk.ugeno.CjQ.JXf.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int compare(ed edVar, ed edVar2) {
            return edVar.ed - edVar2.ed;
        }
    };
    private static final Interpolator HFI = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.CjQ.JXf.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f10 = f5 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    };
    private static final CjQ cA = new CjQ();

    public static class CjQ implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0053JXf c0053JXf = (C0053JXf) view.getLayoutParams();
            C0053JXf c0053JXf2 = (C0053JXf) view2.getLayoutParams();
            boolean z3 = c0053JXf.ZAy;
            return z3 != c0053JXf2.ZAy ? z3 ? 1 : -1 : c0053JXf.ys - c0053JXf2.ys;
        }
    }

    public class HFI extends DataSetObserver {
        public HFI() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            JXf.this.ed();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            JXf.this.ed();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ZAy {
    }

    public static class ed {
        boolean JXf;
        Object ZAy;
        int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        float f17203pc;
        float ys;
    }

    public interface pc {
        void QgL(int i7);

        void ZAy(int i7, float f5, int i9);

        void par(int i7);
    }

    public static class qQ extends com.bytedance.adsdk.ugeno.CjQ.ZAy {
        public static final Parcelable.Creator<qQ> CREATOR = new Parcelable.ClassLoaderCreator<qQ>() { // from class: com.bytedance.adsdk.ugeno.CjQ.JXf.qQ.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public qQ createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new qQ(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public qQ createFromParcel(Parcel parcel) {
                return new qQ(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public qQ[] newArray(int i7) {
                return new qQ[i7];
            }
        };
        Parcelable JXf;
        int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        ClassLoader f17204pc;

        public qQ(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return AbstractC3879d.p(sb2, this.ed, "}");
        }

        @Override // com.bytedance.adsdk.ugeno.CjQ.ZAy, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.ed);
            parcel.writeParcelable(this.JXf, i7);
        }

        public qQ(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.ed = parcel.readInt();
            this.JXf = parcel.readParcelable(classLoader);
            this.f17204pc = classLoader;
        }
    }

    public interface ys {
        void ZAy(View view, float f5);
    }

    public JXf(Context context) {
        super(context);
        this.qQ = new ArrayList<>();
        this.CjQ = new ed();
        this.JEb = new Rect();
        this.cMH = -1;
        this.par = null;
        this.QgL = null;
        this.VN = -3.4028235E38f;
        this.nZD = Float.MAX_VALUE;
        this.uH = 1;
        this.pOH = -1;
        this.uk = true;
        this.Dh = false;
        this.Re = new Runnable() { // from class: com.bytedance.adsdk.ugeno.CjQ.JXf.3
            @Override // java.lang.Runnable
            public void run() {
                JXf.this.setScrollState(0);
                JXf.this.JXf();
            }
        };
        this.th = 0;
        ZAy();
    }

    private boolean CjQ() {
        this.pOH = -1;
        cMH();
        this.yZ.onRelease();
        this.RW.onRelease();
        return this.yZ.isFinished() || this.RW.isFinished();
    }

    private void HFI() {
        int i7 = 0;
        while (i7 < getChildCount()) {
            if (!((C0053JXf) getChildAt(i7).getLayoutParams()).ZAy) {
                removeViewAt(i7);
                i7--;
            }
            i7++;
        }
    }

    private ed JEb() {
        int i7;
        int clientWidth = getClientWidth();
        float f5 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f10 = clientWidth > 0 ? this.NJ / clientWidth : 0.0f;
        int i9 = 0;
        boolean z3 = true;
        ed edVar = null;
        int i10 = -1;
        float f11 = 0.0f;
        while (i9 < this.qQ.size()) {
            ed edVar2 = this.qQ.get(i9);
            if (!z3 && edVar2.ed != (i7 = i10 + 1)) {
                edVar2 = this.CjQ;
                edVar2.ys = f5 + f11 + f10;
                edVar2.ed = i7;
                edVar2.f17203pc = this.JXf.ZAy(i7);
                i9--;
            }
            ed edVar3 = edVar2;
            f5 = edVar3.ys;
            float f12 = edVar3.f17203pc + f5 + f10;
            if (!z3 && scrollX < f5) {
                return edVar;
            }
            if (scrollX < f12 || i9 == this.qQ.size() - 1) {
                return edVar3;
            }
            int i11 = edVar3.ed;
            float f13 = edVar3.f17203pc;
            i9++;
            z3 = false;
            i10 = i11;
            f11 = f13;
            edVar = edVar3;
        }
        return edVar;
    }

    private void cMH() {
        this.Ztl = false;
        this.lU = false;
        VelocityTracker velocityTracker = this.DZJ;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.DZJ = null;
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private boolean pc(int i7) {
        if (this.qQ.size() == 0) {
            if (this.uk) {
                return false;
            }
            this.Al = false;
            ZAy(0, 0.0f, 0);
            if (this.Al) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ed edVarJEb = JEb();
        int clientWidth = getClientWidth();
        int i9 = this.NJ;
        int i10 = clientWidth + i9;
        float f5 = clientWidth;
        int i11 = edVarJEb.ed;
        float f10 = ((i7 / f5) - edVarJEb.ys) / (edVarJEb.f17203pc + (i9 / f5));
        this.Al = false;
        ZAy(i11, f10, (int) (i10 * f10));
        if (this.Al) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void qQ() {
        if (this.f17200Ka != 0) {
            ArrayList<View> arrayList = this.nEt;
            if (arrayList == null) {
                this.nEt = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                this.nEt.add(getChildAt(i7));
            }
            Collections.sort(this.nEt, cA);
        }
    }

    private void setScrollingCacheEnabled(boolean z3) {
        if (this.zJF != z3) {
            this.zJF = z3;
        }
    }

    private void ys(int i7) {
        pc pcVar = this.bkN;
        if (pcVar != null) {
            pcVar.par(i7);
        }
        List<pc> list = this.qld;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                pc pcVar2 = this.qld.get(i9);
                if (pcVar2 != null) {
                    pcVar2.par(i7);
                }
            }
        }
        pc pcVar3 = this.Zei;
        if (pcVar3 != null) {
            pcVar3.par(i7);
        }
    }

    public void JXf() {
        ZAy(this.f17201pc);
    }

    public void ZAy() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.TH = new Scroller(context, HFI);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.ms = viewConfiguration.getScaledPagingTouchSlop();
        this.NK = (int) (400.0f * f5);
        this.bE = viewConfiguration.getScaledMaximumFlingVelocity();
        this.yZ = new EdgeEffect(context);
        this.RW = new EdgeEffect(context);
        this.Bc = (int) (25.0f * f5);
        this.XC = (int) (2.0f * f5);
        this.RMZ = (int) (f5 * 16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i7, int i9) {
        ed edVarZAy;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt.getVisibility() == 0 && (edVarZAy = ZAy(childAt)) != null && edVarZAy.ed == this.f17201pc) {
                    childAt.addFocusables(arrayList, i7, i9);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i9 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ed edVarZAy;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (edVarZAy = ZAy(childAt)) != null && edVarZAy.ed == this.f17201pc) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0053JXf c0053JXf = (C0053JXf) layoutParams;
        boolean zJXf = c0053JXf.ZAy | JXf(view);
        c0053JXf.ZAy = zJXf;
        if (!this.ycf) {
            super.addView(view, i7, layoutParams);
        } else {
            if (zJXf) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c0053JXf.f17202pc = true;
            addViewInLayout(view, i7, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i7) {
        if (this.JXf == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i7 < 0 ? scrollX > ((int) (((float) clientWidth) * this.VN)) : i7 > 0 && scrollX < ((int) (((float) clientWidth) * this.nZD));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0053JXf) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.bzE = true;
        if (this.TH.isFinished() || !this.TH.computeScrollOffset()) {
            ZAy(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.TH.getCurrX();
        int currY = this.TH.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pc(currX)) {
                this.TH.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || ZAy(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ed edVarZAy;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (edVarZAy = ZAy(childAt)) != null && edVarZAy.ed == this.f17201pc && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.CjQ.ed edVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (edVar = this.JXf) != null && edVar.ZAy() > 1)) {
            if (!this.yZ.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.VN * width);
                this.yZ.setSize(height, width);
                zDraw = this.yZ.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.RW.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.nZD + 1.0f)) * width2);
                this.RW.setSize(height2, width2);
                zDraw |= this.RW.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.yZ.finish();
            this.RW.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.uLe;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void ed(pc pcVar) {
        List<pc> list = this.qld;
        if (list != null) {
            list.remove(pcVar);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0053JXf();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.CjQ.ed getAdapter() {
        return this.JXf;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i7, int i9) {
        if (this.f17200Ka == 2) {
            i9 = (i7 - 1) - i9;
        }
        return ((C0053JXf) this.nEt.get(i9).getLayoutParams()).HFI;
    }

    public int getCurrentItem() {
        return this.f17201pc;
    }

    public int getOffscreenPageLimit() {
        return this.uH;
    }

    public int getPageMargin() {
        return this.NJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.uk = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.Re);
        Scroller scroller = this.TH;
        if (scroller != null && !scroller.isFinished()) {
            this.TH.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i7;
        float f5;
        float f10;
        super.onDraw(canvas);
        if (this.NJ <= 0 || this.uLe == null || this.qQ.size() <= 0 || this.JXf == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f11 = this.NJ / width;
        int i9 = 0;
        ed edVar = this.qQ.get(0);
        float f12 = edVar.ys;
        int size = this.qQ.size();
        int i10 = edVar.ed;
        int i11 = this.qQ.get(size - 1).ed;
        while (i10 < i11) {
            while (true) {
                i7 = edVar.ed;
                if (i10 <= i7 || i9 >= size) {
                    break;
                }
                i9++;
                edVar = this.qQ.get(i9);
            }
            if (i10 == i7) {
                float f13 = edVar.ys;
                float f14 = edVar.f17203pc;
                f5 = (f13 + f14) * width;
                f12 = f13 + f14 + f11;
            } else {
                float fZAy = this.JXf.ZAy(i10);
                f5 = (f12 + fZAy) * width;
                f12 = fZAy + f11 + f12;
            }
            if (this.NJ + f5 > scrollX) {
                f10 = f11;
                this.uLe.setBounds(Math.round(f5), this.YF, Math.round(this.NJ + f5), this.blP);
                this.uLe.draw(canvas);
            } else {
                f10 = f11;
            }
            if (f5 > scrollX + r2) {
                return;
            }
            i10++;
            f11 = f10;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            CjQ();
            return false;
        }
        if (action != 0) {
            if (this.Ztl) {
                return true;
            }
            if (this.lU) {
                return false;
            }
        }
        if (action == 0) {
            float x3 = motionEvent.getX();
            this.Dvk = x3;
            this.uBq = x3;
            float y10 = motionEvent.getY();
            this.OB = y10;
            this.SEt = y10;
            this.pOH = motionEvent.getPointerId(0);
            this.lU = false;
            this.bzE = true;
            this.TH.computeScrollOffset();
            if (this.th != 2 || Math.abs(this.TH.getFinalX() - this.TH.getCurrX()) <= this.XC) {
                ZAy(false);
                this.Ztl = false;
            } else {
                this.TH.abortAnimation();
                this.Vgq = false;
                JXf();
                this.Ztl = true;
                JXf(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i7 = this.pOH;
            if (i7 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i7)) != -1) {
                float x7 = motionEvent.getX(iFindPointerIndex);
                float f5 = x7 - this.uBq;
                float fAbs = Math.abs(f5);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.OB);
                if (f5 != 0.0f && !ZAy(this.uBq, f5) && ZAy(this, false, (int) f5, (int) x7, (int) y11)) {
                    this.uBq = x7;
                    this.SEt = y11;
                    this.lU = true;
                    return false;
                }
                int i9 = this.ms;
                if (fAbs > i9 && fAbs * 0.5f > fAbs2) {
                    this.Ztl = true;
                    JXf(true);
                    setScrollState(1);
                    this.uBq = f5 > 0.0f ? this.Dvk + this.ms : this.Dvk - this.ms;
                    this.SEt = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i9) {
                    this.lU = true;
                }
                if (this.Ztl && ed(x7)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            ZAy(motionEvent);
        }
        if (this.DZJ == null) {
            this.DZJ = VelocityTracker.obtain();
        }
        this.DZJ.addMovement(motionEvent);
        return this.Ztl;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.CjQ.JXf.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        C0053JXf c0053JXf;
        C0053JXf c0053JXf2;
        int i10;
        setMeasuredDimension(View.getDefaultSize(0, i7), View.getDefaultSize(0, i9));
        int measuredWidth = getMeasuredWidth();
        this.gp = Math.min(measuredWidth / 10, this.RMZ);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            boolean z3 = true;
            int i12 = 1073741824;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && (c0053JXf2 = (C0053JXf) childAt.getLayoutParams()) != null && c0053JXf2.ZAy) {
                int i13 = c0053JXf2.ed;
                int i14 = i13 & 7;
                int i15 = i13 & 112;
                boolean z7 = i15 == 48 || i15 == 80;
                if (i14 != 3 && i14 != 5) {
                    z3 = false;
                }
                int i16 = Integer.MIN_VALUE;
                if (z7) {
                    i10 = Integer.MIN_VALUE;
                    i16 = 1073741824;
                } else {
                    i10 = z3 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i17 = ((ViewGroup.LayoutParams) c0053JXf2).width;
                if (i17 != -2) {
                    if (i17 == -1) {
                        i17 = paddingLeft;
                    }
                    i16 = 1073741824;
                } else {
                    i17 = paddingLeft;
                }
                int i18 = ((ViewGroup.LayoutParams) c0053JXf2).height;
                if (i18 == -2) {
                    i18 = measuredHeight;
                    i12 = i10;
                } else if (i18 == -1) {
                    i18 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i17, i16), View.MeasureSpec.makeMeasureSpec(i18, i12));
                if (z7) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z3) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i11++;
        }
        this.lw = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.hjQ = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.ycf = true;
        JXf();
        this.ycf = false;
        int childCount2 = getChildCount();
        for (int i19 = 0; i19 < childCount2; i19++) {
            View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8 && ((c0053JXf = (C0053JXf) childAt2.getLayoutParams()) == null || !c0053JXf.ZAy)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0053JXf.JXf), 1073741824), this.hjQ);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i7, Rect rect) {
        int i9;
        int i10;
        int i11;
        ed edVarZAy;
        int childCount = getChildCount();
        if ((i7 & 2) != 0) {
            i10 = childCount;
            i9 = 0;
            i11 = 1;
        } else {
            i9 = childCount - 1;
            i10 = -1;
            i11 = -1;
        }
        while (i9 != i10) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() == 0 && (edVarZAy = ZAy(childAt)) != null && edVarZAy.ed == this.f17201pc && childAt.requestFocus(i7, rect)) {
                return true;
            }
            i9 += i11;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof qQ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        qQ qQVar = (qQ) parcelable;
        super.onRestoreInstanceState(qQVar.ZAy());
        if (this.JXf != null) {
            ZAy(qQVar.ed, false, true);
            return;
        }
        this.cMH = qQVar.ed;
        this.par = qQVar.JXf;
        this.QgL = qQVar.f17204pc;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        qQ qQVar = new qQ(super.onSaveInstanceState());
        qQVar.ed = this.f17201pc;
        com.bytedance.adsdk.ugeno.CjQ.ed edVar = this.JXf;
        if (edVar != null) {
            qQVar.JXf = edVar.ed();
        }
        return qQVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        if (i7 != i10) {
            int i12 = this.NJ;
            ZAy(i7, i10, i12, i12);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.CjQ.ed edVar;
        int iFindPointerIndex;
        if (this.Zv) {
            return true;
        }
        boolean zCjQ = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (edVar = this.JXf) == null || edVar.ZAy() == 0) {
            return false;
        }
        if (this.DZJ == null) {
            this.DZJ = VelocityTracker.obtain();
        }
        this.DZJ.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.TH.abortAnimation();
            this.Vgq = false;
            JXf();
            float x3 = motionEvent.getX();
            this.Dvk = x3;
            this.uBq = x3;
            float y10 = motionEvent.getY();
            this.OB = y10;
            this.SEt = y10;
            this.pOH = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.uBq = motionEvent.getX(actionIndex);
                            this.pOH = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        ZAy(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.pOH);
                        if (iFindPointerIndex2 != -1) {
                            this.uBq = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.Ztl) {
                    ZAy(this.f17201pc, true, 0, false);
                    zCjQ = CjQ();
                }
            } else if (!this.Ztl) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.pOH);
                if (iFindPointerIndex3 == -1) {
                    zCjQ = CjQ();
                } else {
                    float x7 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x7 - this.uBq);
                    float y11 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y11 - this.SEt);
                    if (fAbs > this.ms && fAbs > fAbs2) {
                        this.Ztl = true;
                        JXf(true);
                        float f5 = this.Dvk;
                        this.uBq = x7 - f5 > 0.0f ? f5 + this.ms : f5 - this.ms;
                        this.SEt = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.Ztl) {
                        zCjQ = ed(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.Ztl && (iFindPointerIndex = motionEvent.findPointerIndex(this.pOH)) != -1) {
                zCjQ = ed(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.Ztl) {
            VelocityTracker velocityTracker = this.DZJ;
            velocityTracker.computeCurrentVelocity(1000, this.bE);
            int xVelocity = (int) velocityTracker.getXVelocity(this.pOH);
            this.Vgq = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ed edVarJEb = JEb();
            float f10 = clientWidth;
            int i7 = edVarJEb.ed;
            float f11 = ((scrollX / f10) - edVarJEb.ys) / (edVarJEb.f17203pc + (this.NJ / f10));
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.pOH);
            if (iFindPointerIndex4 != -1) {
                ZAy(ZAy(i7, f11, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.Dvk)), true, true, xVelocity);
                zCjQ = CjQ();
            }
        }
        if (zCjQ) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.ycf) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.CjQ.ed edVar) {
        com.bytedance.adsdk.ugeno.CjQ.ed edVar2 = this.JXf;
        if (edVar2 != null) {
            edVar2.ZAy((DataSetObserver) null);
            for (int i7 = 0; i7 < this.qQ.size(); i7++) {
                ed edVar3 = this.qQ.get(i7);
                this.JXf.ZAy((ViewGroup) this, edVar3.ed, edVar3.ZAy);
            }
            this.qQ.clear();
            HFI();
            this.f17201pc = 0;
            scrollTo(0, 0);
        }
        this.JXf = edVar;
        this.ZAy = 0;
        if (edVar != null) {
            if (this.GEA == null) {
                this.GEA = new HFI();
            }
            this.JXf.ZAy((DataSetObserver) this.GEA);
            this.Vgq = false;
            boolean z3 = this.uk;
            this.uk = true;
            this.ZAy = this.JXf.ZAy();
            int i9 = this.cMH;
            if (i9 >= 0) {
                ZAy(i9, false, true);
                this.cMH = -1;
                this.par = null;
                this.QgL = null;
            } else if (z3) {
                requestLayout();
            } else {
                JXf();
            }
        }
        List<Object> list = this.gon;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.gon.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.gon.get(i10);
        }
    }

    public void setCurrentItem(int i7) {
        this.Vgq = false;
        ZAy(i7, !this.uk, false);
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i7 + " too small; defaulting to 1");
            i7 = 1;
        }
        if (i7 != this.uH) {
            this.uH = i7;
            JXf();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(pc pcVar) {
        this.bkN = pcVar;
    }

    public void setPageMargin(int i7) {
        int i9 = this.NJ;
        this.NJ = i7;
        int width = getWidth();
        ZAy(width, width, i7, i9);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.uLe = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i7) {
        if (this.th == i7) {
            return;
        }
        this.th = i7;
        if (this.mtK != null) {
            ed(i7 != 0);
        }
        HFI(i7);
    }

    public void setScroller(Scroller scroller) {
        this.TH = scroller;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.uLe;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.CjQ.JXf$JXf, reason: collision with other inner class name */
    public static class C0053JXf extends ViewGroup.LayoutParams {
        int HFI;
        float JXf;
        public boolean ZAy;
        public int ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        boolean f17202pc;
        int ys;

        public C0053JXf() {
            super(-1, -1);
            this.JXf = 0.0f;
        }

        public C0053JXf(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.JXf = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JXf.ed);
            this.ed = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static boolean JXf(View view) {
        return view.getClass().getAnnotation(ZAy.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0053JXf(getContext(), attributeSet);
    }

    public void ed() {
        int iZAy = this.JXf.ZAy();
        this.ZAy = iZAy;
        boolean z3 = this.qQ.size() < (this.uH * 2) + 1 && this.qQ.size() < iZAy;
        int iMax = this.f17201pc;
        int i7 = 0;
        while (i7 < this.qQ.size()) {
            ed edVar = this.qQ.get(i7);
            int iZAy2 = this.JXf.ZAy(edVar.ZAy);
            if (iZAy2 != -1) {
                if (iZAy2 == -2) {
                    this.qQ.remove(i7);
                    i7--;
                    this.JXf.ZAy((ViewGroup) this, edVar.ed, edVar.ZAy);
                    int i9 = this.f17201pc;
                    if (i9 == edVar.ed) {
                        iMax = Math.max(0, Math.min(i9, iZAy - 1));
                    }
                } else {
                    int i10 = edVar.ed;
                    if (i10 != iZAy2) {
                        if (i10 == this.f17201pc) {
                            iMax = iZAy2;
                        }
                        edVar.ed = iZAy2;
                    }
                }
                z3 = true;
            }
            i7++;
        }
        Collections.sort(this.qQ, ys);
        if (z3) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                C0053JXf c0053JXf = (C0053JXf) getChildAt(i11).getLayoutParams();
                if (!c0053JXf.ZAy) {
                    c0053JXf.JXf = 0.0f;
                }
            }
            ZAy(iMax, false, true);
            requestLayout();
        }
    }

    private void JXf(boolean z3) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z3);
        }
    }

    public void setPageMarginDrawable(int i7) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i7));
    }

    private void HFI(int i7) {
        pc pcVar = this.bkN;
        if (pcVar != null) {
            pcVar.QgL(i7);
        }
        List<pc> list = this.qld;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                pc pcVar2 = this.qld.get(i9);
                if (pcVar2 != null) {
                    pcVar2.QgL(i7);
                }
            }
        }
        pc pcVar3 = this.Zei;
        if (pcVar3 != null) {
            pcVar3.QgL(i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean JXf(int r5) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.CjQ.JXf.JXf(int):boolean");
    }

    public boolean ys() {
        com.bytedance.adsdk.ugeno.CjQ.ed edVar = this.JXf;
        if (edVar == null || this.f17201pc >= edVar.ZAy() - 1) {
            return false;
        }
        ZAy(this.f17201pc + 1, true);
        return true;
    }

    public void ZAy(int i7, boolean z3) {
        this.Vgq = false;
        ZAy(i7, z3, false);
    }

    public boolean pc() {
        int i7 = this.f17201pc;
        if (i7 <= 0) {
            return false;
        }
        ZAy(i7 - 1, true);
        return true;
    }

    public void ZAy(int i7, boolean z3, boolean z7) {
        ZAy(i7, z3, z7, 0);
    }

    public void ZAy(int i7, boolean z3, boolean z7, int i9) {
        com.bytedance.adsdk.ugeno.CjQ.ed edVar = this.JXf;
        if (edVar != null && edVar.ZAy() > 0) {
            if (!z7 && this.f17201pc == i7 && this.qQ.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i7 < 0) {
                i7 = 0;
            } else if (i7 >= this.JXf.ZAy()) {
                i7 = this.JXf.ZAy() - 1;
            }
            int i10 = this.uH;
            int i11 = this.f17201pc;
            if (i7 > i11 + i10 || i7 < i11 - i10) {
                for (int i12 = 0; i12 < this.qQ.size(); i12++) {
                    this.qQ.get(i12).JXf = true;
                }
            }
            boolean z10 = this.f17201pc != i7;
            if (this.uk) {
                this.f17201pc = i7;
                if (z10) {
                    ys(i7);
                }
                requestLayout();
                return;
            }
            ZAy(i7);
            ZAy(i7, z3, i9, z10);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public ed ed(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return ZAy(view);
            }
        }
    }

    public ed ed(int i7) {
        for (int i9 = 0; i9 < this.qQ.size(); i9++) {
            ed edVar = this.qQ.get(i9);
            if (edVar.ed == i7) {
                return edVar;
            }
        }
        return null;
    }

    private void ed(int i7, float f5, int i9) {
        pc pcVar = this.bkN;
        if (pcVar != null) {
            pcVar.ZAy(i7, f5, i9);
        }
        List<pc> list = this.qld;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                pc pcVar2 = this.qld.get(i10);
                if (pcVar2 != null) {
                    pcVar2.ZAy(i7, f5, i9);
                }
            }
        }
        pc pcVar3 = this.Zei;
        if (pcVar3 != null) {
            pcVar3.ZAy(i7, f5, i9);
        }
    }

    private void ZAy(int i7, boolean z3, int i9, boolean z7) {
        int iMax;
        ed edVarEd = ed(i7);
        if (edVarEd != null) {
            iMax = (int) (Math.max(this.VN, Math.min(edVarEd.ys, this.nZD)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (z3) {
            ZAy(iMax, 0, i9);
            if (z7) {
                ys(i7);
                return;
            }
            return;
        }
        if (z7) {
            ys(i7);
        }
        ZAy(false);
        scrollTo(iMax, 0);
        pc(iMax);
    }

    private void ed(boolean z3) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            getChildAt(i7).setLayerType(z3 ? this.zEM : 0, null);
        }
    }

    private boolean ed(float f5) {
        boolean z3;
        boolean z7;
        float f10 = this.uBq - f5;
        this.uBq = f5;
        float scrollX = getScrollX() + f10;
        float clientWidth = getClientWidth();
        float f11 = this.VN * clientWidth;
        float f12 = this.nZD * clientWidth;
        boolean z10 = false;
        ed edVar = this.qQ.get(0);
        ed edVar2 = (ed) AbstractC3879d.j(1, this.qQ);
        if (edVar.ed != 0) {
            f11 = edVar.ys * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (edVar2.ed != this.JXf.ZAy() - 1) {
            f12 = edVar2.ys * clientWidth;
            z7 = false;
        } else {
            z7 = true;
        }
        if (scrollX < f11) {
            if (z3) {
                this.yZ.onPull(Math.abs(f11 - scrollX) / clientWidth);
                z10 = true;
            }
            scrollX = f11;
        } else if (scrollX > f12) {
            if (z7) {
                this.RW.onPull(Math.abs(scrollX - f12) / clientWidth);
                z10 = true;
            }
            scrollX = f12;
        }
        int i7 = (int) scrollX;
        this.uBq = (scrollX - i7) + this.uBq;
        scrollTo(i7, getScrollY());
        pc(i7);
        return z10;
    }

    public void ZAy(pc pcVar) {
        if (this.qld == null) {
            this.qld = new ArrayList();
        }
        this.qld.add(pcVar);
    }

    public void ZAy(boolean z3, ys ysVar) {
        ZAy(z3, ysVar, 2);
    }

    public void ZAy(boolean z3, ys ysVar, int i7) {
        boolean z7 = ysVar != null;
        boolean z10 = z7 != (this.mtK != null);
        this.mtK = ysVar;
        setChildrenDrawingOrderEnabled(z7);
        if (z7) {
            this.f17200Ka = z3 ? 2 : 1;
            this.zEM = i7;
        } else {
            this.f17200Ka = 0;
        }
        if (z10) {
            JXf();
        }
    }

    public float ZAy(float f5) {
        return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
    }

    public void ZAy(int i7, int i9, int i10) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.TH;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.bzE ? this.TH.getCurrX() : this.TH.getStartX();
            this.TH.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i11 = scrollX;
        int scrollY = getScrollY();
        int i12 = i7 - i11;
        int i13 = i9 - scrollY;
        if (i12 == 0 && i13 == 0) {
            ZAy(false);
            JXf();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i14 = clientWidth / 2;
        float f5 = clientWidth;
        float f10 = i14;
        float fZAy = (ZAy(Math.min(1.0f, (Math.abs(i12) * 1.0f) / f5)) * f10) + f10;
        int iAbs2 = Math.abs(i10);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fZAy / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i12) / ((this.JXf.ZAy(this.f17201pc) * f5) + this.NJ)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.bzE = false;
        this.TH.startScroll(i11, scrollY, i12, i13, iMin);
        postInvalidateOnAnimation();
    }

    public ed ZAy(int i7, int i9) {
        ed edVar = new ed();
        edVar.ed = i7;
        edVar.ZAy = this.JXf.ZAy((ViewGroup) this, i7);
        edVar.f17203pc = this.JXf.ZAy(i7);
        if (i9 >= 0 && i9 < this.qQ.size()) {
            this.qQ.add(i9, edVar);
        } else {
            this.qQ.add(edVar);
        }
        return edVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c5 A[PHI: r7 r10 r14
  0x00c5: PHI (r7v7 int) = (r7v6 int), (r7v5 int), (r7v10 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r14v6 float) = (r14v4 float), (r14v5 float), (r14v3 float) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(int r18) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.CjQ.JXf.ZAy(int):void");
    }

    private void ZAy(ed edVar, int i7, ed edVar2) {
        int i9;
        int i10;
        ed edVar3;
        ed edVar4;
        int iZAy = this.JXf.ZAy();
        int clientWidth = getClientWidth();
        float f5 = clientWidth > 0 ? this.NJ / clientWidth : 0.0f;
        if (edVar2 != null) {
            int i11 = edVar2.ed;
            int i12 = edVar.ed;
            if (i11 < i12) {
                float fZAy = edVar2.ys + edVar2.f17203pc + f5;
                int i13 = i11 + 1;
                int i14 = 0;
                while (i13 <= edVar.ed && i14 < this.qQ.size()) {
                    ed edVar5 = this.qQ.get(i14);
                    while (true) {
                        edVar4 = edVar5;
                        if (i13 <= edVar4.ed || i14 >= this.qQ.size() - 1) {
                            break;
                        }
                        i14++;
                        edVar5 = this.qQ.get(i14);
                    }
                    while (i13 < edVar4.ed) {
                        fZAy += this.JXf.ZAy(i13) + f5;
                        i13++;
                    }
                    edVar4.ys = fZAy;
                    fZAy += edVar4.f17203pc + f5;
                    i13++;
                }
            } else if (i11 > i12) {
                int size = this.qQ.size() - 1;
                float fZAy2 = edVar2.ys;
                while (true) {
                    i11--;
                    if (i11 < edVar.ed || size < 0) {
                        break;
                    }
                    ed edVar6 = this.qQ.get(size);
                    while (true) {
                        edVar3 = edVar6;
                        if (i11 >= edVar3.ed || size <= 0) {
                            break;
                        }
                        size--;
                        edVar6 = this.qQ.get(size);
                    }
                    while (i11 > edVar3.ed) {
                        fZAy2 -= this.JXf.ZAy(i11) + f5;
                        i11--;
                    }
                    fZAy2 -= edVar3.f17203pc + f5;
                    edVar3.ys = fZAy2;
                }
            }
        }
        int size2 = this.qQ.size();
        float fZAy3 = edVar.ys;
        int i15 = edVar.ed;
        int i16 = i15 - 1;
        this.VN = i15 == 0 ? fZAy3 : -3.4028235E38f;
        int i17 = iZAy - 1;
        this.nZD = i15 == i17 ? (edVar.f17203pc + fZAy3) - 1.0f : Float.MAX_VALUE;
        int i18 = i7 - 1;
        while (i18 >= 0) {
            ed edVar7 = this.qQ.get(i18);
            while (true) {
                i10 = edVar7.ed;
                if (i16 <= i10) {
                    break;
                }
                fZAy3 -= this.JXf.ZAy(i16) + f5;
                i16--;
            }
            fZAy3 -= edVar7.f17203pc + f5;
            edVar7.ys = fZAy3;
            if (i10 == 0) {
                this.VN = fZAy3;
            }
            i18--;
            i16--;
        }
        float fZAy4 = edVar.ys + edVar.f17203pc + f5;
        int i19 = edVar.ed + 1;
        int i20 = i7 + 1;
        while (i20 < size2) {
            ed edVar8 = this.qQ.get(i20);
            while (true) {
                i9 = edVar8.ed;
                if (i19 >= i9) {
                    break;
                }
                fZAy4 += this.JXf.ZAy(i19) + f5;
                i19++;
            }
            if (i9 == i17) {
                this.nZD = (edVar8.f17203pc + fZAy4) - 1.0f;
            }
            edVar8.ys = fZAy4;
            fZAy4 += edVar8.f17203pc + f5;
            i20++;
            i19++;
        }
        this.Dh = false;
    }

    public ed ZAy(View view) {
        for (int i7 = 0; i7 < this.qQ.size(); i7++) {
            ed edVar = this.qQ.get(i7);
            if (this.JXf.ZAy(view, edVar.ZAy)) {
                return edVar;
            }
        }
        return null;
    }

    private void ZAy(int i7, int i9, int i10, int i11) {
        if (i9 > 0 && !this.qQ.isEmpty()) {
            if (!this.TH.isFinished()) {
                this.TH.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i9 - getPaddingLeft()) - getPaddingRight()) + i11)) * (((i7 - getPaddingLeft()) - getPaddingRight()) + i10)), getScrollY());
                return;
            }
        }
        ed edVarEd = ed(this.f17201pc);
        int iMin = (int) ((edVarEd != null ? Math.min(edVarEd.ys, this.nZD) : 0.0f) * ((i7 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            ZAy(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.iXK
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.CjQ.JXf$JXf r9 = (com.bytedance.adsdk.ugeno.CjQ.JXf.C0053JXf) r9
            boolean r10 = r9.ZAy
            if (r10 == 0) goto L68
            int r9 = r9.ed
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5c
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L45:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5c
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L45
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.ed(r13, r14, r15)
            com.bytedance.adsdk.ugeno.CjQ.JXf$ys r13 = r12.mtK
            if (r13 == 0) goto L9e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.CjQ.JXf$JXf r0 = (com.bytedance.adsdk.ugeno.CjQ.JXf.C0053JXf) r0
            boolean r0 = r0.ZAy
            if (r0 != 0) goto L9b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.CjQ.JXf$ys r3 = r12.mtK
            r3.ZAy(r15, r0)
        L9b:
            int r1 = r1 + 1
            goto L7a
        L9e:
            r12.Al = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.CjQ.JXf.ZAy(int, float, int):void");
    }

    private void ZAy(boolean z3) {
        boolean z7 = this.th == 2;
        if (z7) {
            setScrollingCacheEnabled(false);
            if (!this.TH.isFinished()) {
                this.TH.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.TH.getCurrX();
                int currY = this.TH.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pc(currX);
                    }
                }
            }
        }
        this.Vgq = false;
        for (int i7 = 0; i7 < this.qQ.size(); i7++) {
            ed edVar = this.qQ.get(i7);
            if (edVar.JXf) {
                edVar.JXf = false;
                z7 = true;
            }
        }
        if (z7) {
            if (z3) {
                postOnAnimation(this.Re);
            } else {
                this.Re.run();
            }
        }
    }

    private boolean ZAy(float f5, float f10) {
        if (f5 >= this.gp || f10 <= 0.0f) {
            return f5 > ((float) (getWidth() - this.gp)) && f10 < 0.0f;
        }
        return true;
    }

    private int ZAy(int i7, float f5, int i9, int i10) {
        if (Math.abs(i10) <= this.Bc || Math.abs(i9) <= this.NK) {
            i7 += (int) (f5 + (i7 >= this.f17201pc ? 0.4f : 0.6f));
        } else if (i9 <= 0) {
            i7++;
        }
        if (this.qQ.size() > 0) {
            return Math.max(this.qQ.get(0).ed, Math.min(i7, ((ed) AbstractC3879d.j(1, this.qQ)).ed));
        }
        return i7;
    }

    private void ZAy(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.pOH) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.uBq = motionEvent.getX(i7);
            this.pOH = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.DZJ;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean ZAy(View view, boolean z3, int i7, int i9, int i10) {
        int i11;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i12 = i9 + scrollX;
                if (i12 >= childAt.getLeft() && i12 < childAt.getRight() && (i11 = i10 + scrollY) >= childAt.getTop() && i11 < childAt.getBottom() && ZAy(childAt, true, i7, i12 - childAt.getLeft(), i11 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z3 && view.canScrollHorizontally(-i7);
    }

    public boolean ZAy(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return pc();
                }
                return JXf(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return ys();
                }
                return JXf(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return JXf(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return JXf(1);
                }
            }
        }
        return false;
    }

    private Rect ZAy(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
