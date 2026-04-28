package androidx.appcompat.widget;

import M.AbstractC0561e0;
import a2.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import n.A0;
import n.r1;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f9318i;
    public int[] j;
    public Drawable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9322o;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof A0;
    }

    public final void f(Canvas canvas, int i7) {
        this.k.setBounds(getPaddingLeft() + this.f9322o, i7, (getWidth() - getPaddingRight()) - this.f9322o, this.f9320m + i7);
        this.k.draw(canvas);
    }

    public final void g(Canvas canvas, int i7) {
        this.k.setBounds(i7, getPaddingTop() + this.f9322o, this.f9319l + i7, (getHeight() - getPaddingBottom()) - this.f9322o);
        this.k.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i7;
        if (this.f9311b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i9 = this.f9311b;
        if (childCount <= i9) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i9);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f9311b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f9312c;
        if (this.f9313d == 1 && (i7 = this.f9314e & 112) != 48) {
            if (i7 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f9315f) / 2;
            } else if (i7 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f9315f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((A0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f9311b;
    }

    public Drawable getDividerDrawable() {
        return this.k;
    }

    public int getDividerPadding() {
        return this.f9322o;
    }

    public int getDividerWidth() {
        return this.f9319l;
    }

    public int getGravity() {
        return this.f9314e;
    }

    public int getOrientation() {
        return this.f9313d;
    }

    public int getShowDividers() {
        return this.f9321n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f9316g;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public A0 generateDefaultLayoutParams() {
        int i7 = this.f9313d;
        if (i7 == 0) {
            return new A0(-2, -2);
        }
        if (i7 == 1) {
            return new A0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public A0 generateLayoutParams(AttributeSet attributeSet) {
        return new A0(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public A0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new A0(layoutParams);
    }

    public final boolean k(int i7) {
        if (i7 == 0) {
            return (this.f9321n & 1) != 0;
        }
        if (i7 == getChildCount()) {
            return (this.f9321n & 4) != 0;
        }
        if ((this.f9321n & 2) == 0) {
            return false;
        }
        for (int i9 = i7 - 1; i9 >= 0; i9--) {
            if (getChildAt(i9).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i7;
        if (this.k == null) {
            return;
        }
        int i9 = 0;
        if (this.f9313d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i9 < virtualChildCount) {
                View childAt = getChildAt(i9);
                if (childAt != null && childAt.getVisibility() != 8 && k(i9)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((A0) childAt.getLayoutParams())).topMargin) - this.f9320m);
                }
                i9++;
            }
            if (k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                f(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f9320m : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((A0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = r1.a(this);
        while (i9 < virtualChildCount2) {
            View childAt3 = getChildAt(i9);
            if (childAt3 != null && childAt3.getVisibility() != 8 && k(i9)) {
                A0 a02 = (A0) childAt3.getLayoutParams();
                g(canvas, zA ? childAt3.getRight() + ((LinearLayout.LayoutParams) a02).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) a02).leftMargin) - this.f9319l);
            }
            i9++;
        }
        if (k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                A0 a03 = (A0) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) a03).leftMargin;
                    i7 = this.f9319l;
                    right = left - i7;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) a03).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i7 = this.f9319l;
                right = left - i7;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:442:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 2208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z3) {
        this.f9310a = z3;
    }

    public void setBaselineAlignedChildIndex(int i7) {
        if (i7 >= 0 && i7 < getChildCount()) {
            this.f9311b = i7;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.k) {
            return;
        }
        this.k = drawable;
        if (drawable != null) {
            this.f9319l = drawable.getIntrinsicWidth();
            this.f9320m = drawable.getIntrinsicHeight();
        } else {
            this.f9319l = 0;
            this.f9320m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i7) {
        this.f9322o = i7;
    }

    public void setGravity(int i7) {
        if (this.f9314e != i7) {
            if ((8388615 & i7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            this.f9314e = i7;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i7) {
        int i9 = i7 & 8388615;
        int i10 = this.f9314e;
        if ((8388615 & i10) != i9) {
            this.f9314e = i9 | ((-8388616) & i10);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.f9317h = z3;
    }

    public void setOrientation(int i7) {
        if (this.f9313d != i7) {
            this.f9313d = i7;
            requestLayout();
        }
    }

    public void setShowDividers(int i7) {
        if (i7 != this.f9321n) {
            requestLayout();
        }
        this.f9321n = i7;
    }

    public void setVerticalGravity(int i7) {
        int i9 = i7 & 112;
        int i10 = this.f9314e;
        if ((i10 & 112) != i9) {
            this.f9314e = i9 | (i10 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f5) {
        this.f9316g = Math.max(0.0f, f5);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f9310a = true;
        this.f9311b = -1;
        this.f9312c = 0;
        this.f9314e = 8388659;
        int[] iArr = h.a.f32488n;
        f fVarZ = f.z(context, attributeSet, iArr, i7);
        AbstractC0561e0.o(this, context, iArr, attributeSet, (TypedArray) fVarZ.f9077c, i7);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        int i9 = typedArray.getInt(1, -1);
        if (i9 >= 0) {
            setOrientation(i9);
        }
        int i10 = typedArray.getInt(0, -1);
        if (i10 >= 0) {
            setGravity(i10);
        }
        boolean z3 = typedArray.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.f9316g = typedArray.getFloat(4, -1.0f);
        this.f9311b = typedArray.getInt(3, -1);
        this.f9317h = typedArray.getBoolean(7, false);
        setDividerDrawable(fVarZ.s(5));
        this.f9321n = typedArray.getInt(8, 0);
        this.f9322o = typedArray.getDimensionPixelSize(6, 0);
        fVarZ.B();
    }
}
