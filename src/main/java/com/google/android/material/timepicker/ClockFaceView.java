package com.google.android.material.timepicker;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.k;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.p;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
class ClockFaceView extends e implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ClockHandView f20445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f20446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f20447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f20448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray f20449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f20450i;
    public final int[] j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f20451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f20453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f20454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String[] f20455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f20456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ColorStateList f20457r;

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20446e = new Rect();
        this.f20447f = new RectF();
        this.f20448g = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f20449h = sparseArray;
        this.k = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f934i, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListL = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 1);
        this.f20457r = colorStateListL;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f20445d = clockHandView;
        this.f20451l = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListL.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListL.getDefaultColor());
        this.j = new int[]{colorForState, colorForState, colorStateListL.getDefaultColor()};
        clockHandView.f20460c.add(this);
        int defaultColor = C.h.getColorStateList(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListL2 = AbstractC4550a.l(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListL2 != null ? colorStateListL2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f20450i = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f20455p = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z3 = false;
        for (int i7 = 0; i7 < Math.max(this.f20455p.length, size); i7++) {
            TextView textView = (TextView) sparseArray.get(i7);
            if (i7 >= this.f20455p.length) {
                removeView(textView);
                sparseArray.remove(i7);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i7, textView);
                    addView(textView);
                }
                textView.setText(this.f20455p[i7]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i7));
                int i9 = (i7 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i9));
                z3 = i9 > 1 ? true : z3;
                AbstractC0561e0.p(textView, this.f20450i);
                textView.setTextColor(this.f20457r);
            }
        }
        ClockHandView clockHandView2 = this.f20445d;
        if (clockHandView2.f20459b && !z3) {
            clockHandView2.f20468m = 1;
        }
        clockHandView2.f20459b = z3;
        clockHandView2.invalidate();
        this.f20452m = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f20453n = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f20454o = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.e
    public final void i() {
        p pVar = new p();
        pVar.b(this);
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i9 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i9 == null) {
                    i9 = 1;
                }
                if (!map.containsKey(i9)) {
                    map.put(i9, new ArrayList());
                }
                ((List) map.get(i9)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f20475b * 0.66f) : this.f20475b;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap map2 = pVar.f9643c;
                if (!map2.containsKey(Integer.valueOf(id))) {
                    map2.put(Integer.valueOf(id), new k());
                }
                l lVar = ((k) map2.get(Integer.valueOf(id))).f9546d;
                lVar.f9612z = R.id.circle_center;
                lVar.f9550A = iRound;
                lVar.f9551B = size;
                size += 360.0f / list.size();
            }
        }
        pVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f20449h;
            if (i10 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i10)).setVisibility(0);
            i10++;
        }
    }

    public final void j() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f20445d.f20464g;
        float f5 = Float.MAX_VALUE;
        TextView textView = null;
        int i7 = 0;
        while (true) {
            sparseArray = this.f20449h;
            int size = sparseArray.size();
            rectF = this.f20447f;
            rect = this.f20446e;
            if (i7 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i7);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f5) {
                    textView = textView2;
                    f5 = fHeight;
                }
            }
            i7++;
        }
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            TextView textView3 = (TextView) sparseArray.get(i9);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f20448g);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.j, this.k, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f20455p.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        j();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f20454o / Math.max(Math.max(this.f20452m / displayMetrics.heightPixels, this.f20453n / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
