package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: n.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3978n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f34774a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I.e f34777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.e f34778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.e f34779f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34776c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3990t f34775b = C3990t.a();

    public C3978n(View view) {
        this.f34774a = view;
    }

    public final void a() {
        View view = this.f34774a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f34777d != null) {
                if (this.f34779f == null) {
                    this.f34779f = new I.e();
                }
                I.e eVar = this.f34779f;
                eVar.f3871c = null;
                eVar.f3870b = false;
                eVar.f3872d = null;
                eVar.f3869a = false;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                ColorStateList colorStateListG = M.S.g(view);
                if (colorStateListG != null) {
                    eVar.f3870b = true;
                    eVar.f3871c = colorStateListG;
                }
                PorterDuff.Mode modeH = M.S.h(view);
                if (modeH != null) {
                    eVar.f3869a = true;
                    eVar.f3872d = modeH;
                }
                if (eVar.f3870b || eVar.f3869a) {
                    C3990t.e(background, eVar, view.getDrawableState());
                    return;
                }
            }
            I.e eVar2 = this.f34778e;
            if (eVar2 != null) {
                C3990t.e(background, eVar2, view.getDrawableState());
                return;
            }
            I.e eVar3 = this.f34777d;
            if (eVar3 != null) {
                C3990t.e(background, eVar3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        I.e eVar = this.f34778e;
        if (eVar != null) {
            return (ColorStateList) eVar.f3871c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        I.e eVar = this.f34778e;
        if (eVar != null) {
            return (PorterDuff.Mode) eVar.f3872d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListF;
        View view = this.f34774a;
        Context context = view.getContext();
        int[] iArr = h.a.f32500z;
        a2.f fVarZ = a2.f.z(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        View view2 = this.f34774a;
        AbstractC0561e0.o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, i7);
        try {
            if (typedArray.hasValue(0)) {
                this.f34776c = typedArray.getResourceId(0, -1);
                C3990t c3990t = this.f34775b;
                Context context2 = view.getContext();
                int i9 = this.f34776c;
                synchronized (c3990t) {
                    colorStateListF = c3990t.f34820a.f(context2, i9);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                M.S.q(view, fVarZ.r(1));
            }
            if (typedArray.hasValue(2)) {
                M.S.r(view, AbstractC3985q0.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            fVarZ.B();
        }
    }

    public final void e() {
        this.f34776c = -1;
        g(null);
        a();
    }

    public final void f(int i7) {
        ColorStateList colorStateListF;
        this.f34776c = i7;
        C3990t c3990t = this.f34775b;
        if (c3990t != null) {
            Context context = this.f34774a.getContext();
            synchronized (c3990t) {
                colorStateListF = c3990t.f34820a.f(context, i7);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f34777d == null) {
                this.f34777d = new I.e();
            }
            I.e eVar = this.f34777d;
            eVar.f3871c = colorStateList;
            eVar.f3870b = true;
        } else {
            this.f34777d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f34778e == null) {
            this.f34778e = new I.e();
        }
        I.e eVar = this.f34778e;
        eVar.f3871c = colorStateList;
        eVar.f3870b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f34778e == null) {
            this.f34778e = new I.e();
        }
        I.e eVar = this.f34778e;
        eVar.f3872d = mode;
        eVar.f3869a = true;
        a();
    }
}
