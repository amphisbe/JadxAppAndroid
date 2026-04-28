package com.google.android.material.floatingactionbutton;

import C5.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import z.AbstractC4735c;
import z.f;

/* JADX INFO: loaded from: classes3.dex */
public class FloatingActionButton$BaseBehavior<T> extends AbstractC4735c {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // z.AbstractC4735c
    public final boolean e(View view) {
        throw new ClassCastException();
    }

    @Override // z.AbstractC4735c
    public final void g(f fVar) {
        if (fVar.f39837h == 0) {
            fVar.f39837h = 80;
        }
    }

    @Override // z.AbstractC4735c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // z.AbstractC4735c
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        throw new ClassCastException();
    }

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f935l);
        typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
