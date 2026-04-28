package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9430a;

    public Guideline(Context context) {
        super(context);
        this.f9430a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z3) {
        this.f9430a = z3;
    }

    public void setGuidelineBegin(int i7) {
        d dVar = (d) getLayoutParams();
        if (this.f9430a && dVar.f9471a == i7) {
            return;
        }
        dVar.f9471a = i7;
        setLayoutParams(dVar);
    }

    public void setGuidelineEnd(int i7) {
        d dVar = (d) getLayoutParams();
        if (this.f9430a && dVar.f9473b == i7) {
            return;
        }
        dVar.f9473b = i7;
        setLayoutParams(dVar);
    }

    public void setGuidelinePercent(float f5) {
        d dVar = (d) getLayoutParams();
        if (this.f9430a && dVar.f9475c == f5) {
            return;
        }
        dVar.f9475c = f5;
        setLayoutParams(dVar);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9430a = true;
        super.setVisibility(8);
    }
}
