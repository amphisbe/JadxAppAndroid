package com.google.android.material.progressindicator;

import L1.n;
import L1.o;
import U5.d;
import U5.e;
import U5.h;
import U5.i;
import U5.k;
import U5.p;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public class CircularProgressIndicator extends d {
    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        e eVar = new e();
        i iVar = this.f7778a;
        eVar.f7835a = iVar;
        Context context2 = getContext();
        h hVar = new h(iVar);
        p pVar = new p(context2, iVar);
        pVar.f7836l = eVar;
        pVar.f7837m = hVar;
        hVar.f3896a = pVar;
        Resources resources = context2.getResources();
        o oVar = new o();
        ThreadLocal threadLocal = D.o.f1132a;
        oVar.f2369b = D.i.a(resources, R.drawable.indeterminate_static, null);
        new n(((Drawable) oVar.f2369b).getConstantState());
        pVar.f7838n = oVar;
        setIndeterminateDrawable(pVar);
        setProgressDrawable(new k(getContext(), iVar, eVar));
    }

    public int getIndicatorDirection() {
        return this.f7778a.j;
    }

    public int getIndicatorInset() {
        return this.f7778a.f7814i;
    }

    public int getIndicatorSize() {
        return this.f7778a.f7813h;
    }

    public void setIndicatorDirection(int i7) {
        this.f7778a.j = i7;
        invalidate();
    }

    public void setIndicatorInset(int i7) {
        i iVar = this.f7778a;
        if (iVar.f7814i != i7) {
            iVar.f7814i = i7;
            invalidate();
        }
    }

    public void setIndicatorSize(int i7) {
        int iMax = Math.max(i7, getTrackThickness() * 2);
        i iVar = this.f7778a;
        if (iVar.f7813h != iMax) {
            iVar.f7813h = iMax;
            iVar.a();
            requestLayout();
            invalidate();
        }
    }

    @Override // U5.d
    public void setTrackThickness(int i7) {
        super.setTrackThickness(i7);
        this.f7778a.a();
    }
}
