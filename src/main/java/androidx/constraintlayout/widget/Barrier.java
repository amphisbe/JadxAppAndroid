package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;
import v.C4510a;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9429i;
    public C4510a j;

    public Barrier(Context context) {
        super(context);
        this.f9438a = new int[32];
        this.f9444g = new HashMap();
        this.f9440c = context;
        h(null);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.j.f37895t0;
    }

    public int getMargin() {
        return this.j.f37896u0;
    }

    public int getType() {
        return this.f9428h;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        C4510a c4510a = new C4510a();
        c4510a.f37894s0 = 0;
        c4510a.f37895t0 = true;
        c4510a.f37896u0 = 0;
        c4510a.f37897v0 = false;
        this.j = c4510a;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f9645b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.j.f37895t0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.j.f37896u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f9441d = this.j;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(v.d dVar, boolean z3) {
        int i7 = this.f9428h;
        this.f9429i = i7;
        if (z3) {
            if (i7 == 5) {
                this.f9429i = 1;
            } else if (i7 == 6) {
                this.f9429i = 0;
            }
        } else if (i7 == 5) {
            this.f9429i = 0;
        } else if (i7 == 6) {
            this.f9429i = 1;
        }
        if (dVar instanceof C4510a) {
            ((C4510a) dVar).f37894s0 = this.f9429i;
        }
    }

    public void setAllowsGoneWidget(boolean z3) {
        this.j.f37895t0 = z3;
    }

    public void setDpMargin(int i7) {
        this.j.f37896u0 = (int) ((i7 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i7) {
        this.j.f37896u0 = i7;
    }

    public void setType(int i7) {
        this.f9428h = i7;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
