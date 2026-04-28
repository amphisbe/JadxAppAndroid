package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.s;
import androidx.constraintlayout.widget.u;
import java.util.ArrayList;
import v.d;
import v.g;
import w.b;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends u {
    public g j;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.u, androidx.constraintlayout.widget.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        g gVar = new g();
        gVar.f38052s0 = 0;
        gVar.f38053t0 = 0;
        gVar.f38054u0 = 0;
        gVar.f38055v0 = 0;
        gVar.f38056w0 = 0;
        gVar.f38057x0 = 0;
        gVar.f38058y0 = false;
        gVar.f38059z0 = 0;
        gVar.f38024A0 = 0;
        gVar.f38025B0 = new b();
        gVar.f38026C0 = null;
        gVar.f38027D0 = -1;
        gVar.f38028E0 = -1;
        gVar.f38029F0 = -1;
        gVar.f38030G0 = -1;
        gVar.f38031H0 = -1;
        gVar.f38032I0 = -1;
        gVar.f38033J0 = 0.5f;
        gVar.f38034K0 = 0.5f;
        gVar.f38035L0 = 0.5f;
        gVar.f38036M0 = 0.5f;
        gVar.f38037N0 = 0.5f;
        gVar.f38038O0 = 0.5f;
        gVar.f38039P0 = 0;
        gVar.f38040Q0 = 0;
        gVar.f38041R0 = 2;
        gVar.f38042S0 = 2;
        gVar.f38043T0 = 0;
        gVar.f38044U0 = -1;
        gVar.f38045V0 = 0;
        gVar.f38046W0 = new ArrayList();
        gVar.f38047X0 = null;
        gVar.f38048Y0 = null;
        gVar.f38049Z0 = null;
        gVar.f38051b1 = 0;
        this.j = gVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.f9645b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == 0) {
                    this.j.f38045V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar2 = this.j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f38052s0 = dimensionPixelSize;
                    gVar2.f38053t0 = dimensionPixelSize;
                    gVar2.f38054u0 = dimensionPixelSize;
                    gVar2.f38055v0 = dimensionPixelSize;
                } else if (index == 18) {
                    g gVar3 = this.j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar3.f38054u0 = dimensionPixelSize2;
                    gVar3.f38056w0 = dimensionPixelSize2;
                    gVar3.f38057x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.j.f38055v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.j.f38056w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.j.f38052s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.j.f38057x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.j.f38053t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.j.f38043T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.j.f38027D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.j.f38028E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.j.f38029F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.j.f38031H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.j.f38030G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.j.f38032I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.j.f38033J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.j.f38035L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.j.f38037N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.j.f38036M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.j.f38038O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.j.f38034K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.j.f38041R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.j.f38042S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.j.f38039P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.j.f38040Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.j.f38044U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f9441d = this.j;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(d dVar, boolean z3) {
        g gVar = this.j;
        int i7 = gVar.f38054u0;
        if (i7 > 0 || gVar.f38055v0 > 0) {
            if (z3) {
                gVar.f38056w0 = gVar.f38055v0;
                gVar.f38057x0 = i7;
            } else {
                gVar.f38056w0 = i7;
                gVar.f38057x0 = gVar.f38055v0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x00ce A[EDGE_INSN: B:427:0x00ce->B:59:0x00ce BREAK  A[LOOP:1: B:53:0x00ba->B:58:0x00ca], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011c  */
    @Override // androidx.constraintlayout.widget.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(v.g r42, int r43, int r44) {
        /*
            Method dump skipped, instruction units count: 2057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.l(v.g, int, int):void");
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    public final void onMeasure(int i7, int i9) {
        l(this.j, i7, i9);
    }

    public void setFirstHorizontalBias(float f5) {
        this.j.f38035L0 = f5;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i7) {
        this.j.f38029F0 = i7;
        requestLayout();
    }

    public void setFirstVerticalBias(float f5) {
        this.j.f38036M0 = f5;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i7) {
        this.j.f38030G0 = i7;
        requestLayout();
    }

    public void setHorizontalAlign(int i7) {
        this.j.f38041R0 = i7;
        requestLayout();
    }

    public void setHorizontalBias(float f5) {
        this.j.f38033J0 = f5;
        requestLayout();
    }

    public void setHorizontalGap(int i7) {
        this.j.f38039P0 = i7;
        requestLayout();
    }

    public void setHorizontalStyle(int i7) {
        this.j.f38027D0 = i7;
        requestLayout();
    }

    public void setLastHorizontalBias(float f5) {
        this.j.f38037N0 = f5;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i7) {
        this.j.f38031H0 = i7;
        requestLayout();
    }

    public void setLastVerticalBias(float f5) {
        this.j.f38038O0 = f5;
        requestLayout();
    }

    public void setLastVerticalStyle(int i7) {
        this.j.f38032I0 = i7;
        requestLayout();
    }

    public void setMaxElementsWrap(int i7) {
        this.j.f38044U0 = i7;
        requestLayout();
    }

    public void setOrientation(int i7) {
        this.j.f38045V0 = i7;
        requestLayout();
    }

    public void setPadding(int i7) {
        g gVar = this.j;
        gVar.f38052s0 = i7;
        gVar.f38053t0 = i7;
        gVar.f38054u0 = i7;
        gVar.f38055v0 = i7;
        requestLayout();
    }

    public void setPaddingBottom(int i7) {
        this.j.f38053t0 = i7;
        requestLayout();
    }

    public void setPaddingLeft(int i7) {
        this.j.f38056w0 = i7;
        requestLayout();
    }

    public void setPaddingRight(int i7) {
        this.j.f38057x0 = i7;
        requestLayout();
    }

    public void setPaddingTop(int i7) {
        this.j.f38052s0 = i7;
        requestLayout();
    }

    public void setVerticalAlign(int i7) {
        this.j.f38042S0 = i7;
        requestLayout();
    }

    public void setVerticalBias(float f5) {
        this.j.f38034K0 = f5;
        requestLayout();
    }

    public void setVerticalGap(int i7) {
        this.j.f38040Q0 = i7;
        requestLayout();
    }

    public void setVerticalStyle(int i7) {
        this.j.f38028E0 = i7;
        requestLayout();
    }

    public void setWrapMode(int i7) {
        this.j.f38043T0 = i7;
        requestLayout();
    }
}
