package com.google.android.material.timepicker;

import B.RunnableC0324a;
import M.AbstractC0561e0;
import Z5.j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.formal.shortsky.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RunnableC0324a f20474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.g f20476c;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        Z5.g gVar = new Z5.g();
        this.f20476c = gVar;
        Z5.h hVar = new Z5.h(0.5f);
        j jVarE = gVar.f8783a.f8768a.e();
        jVarE.f8809e = hVar;
        jVarE.f8810f = hVar;
        jVarE.f8811g = hVar;
        jVarE.f8812h = hVar;
        gVar.setShapeAppearanceModel(jVarE.a());
        this.f20476c.k(ColorStateList.valueOf(-1));
        Z5.g gVar2 = this.f20476c;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f949z, R.attr.materialClockStyle, 0);
        this.f20475b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f20474a = new RunnableC0324a(this, 28);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i7, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0324a runnableC0324a = this.f20474a;
            handler.removeCallbacks(runnableC0324a);
            handler.post(runnableC0324a);
        }
    }

    public abstract void i();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0324a runnableC0324a = this.f20474a;
            handler.removeCallbacks(runnableC0324a);
            handler.post(runnableC0324a);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i7) {
        this.f20476c.k(ColorStateList.valueOf(i7));
    }
}
