package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: n.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3940H extends C3935C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3939G f34575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f34576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f34577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f34578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34580i;

    public C3940H(C3939G c3939g) {
        super(c3939g);
        this.f34577f = null;
        this.f34578g = null;
        this.f34579h = false;
        this.f34580i = false;
        this.f34575d = c3939g;
    }

    @Override // n.C3935C
    public final void a(AttributeSet attributeSet, int i7) {
        super.a(attributeSet, R.attr.seekBarStyle);
        C3939G c3939g = this.f34575d;
        Context context = c3939g.getContext();
        int[] iArr = h.a.f32483g;
        a2.f fVarZ = a2.f.z(context, attributeSet, iArr, R.attr.seekBarStyle);
        AbstractC0561e0.o(c3939g, c3939g.getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, R.attr.seekBarStyle);
        Drawable drawableT = fVarZ.t(0);
        if (drawableT != null) {
            c3939g.setThumb(drawableT);
        }
        Drawable drawableS = fVarZ.s(1);
        Drawable drawable = this.f34576e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f34576e = drawableS;
        if (drawableS != null) {
            drawableS.setCallback(c3939g);
            F.b.b(drawableS, c3939g.getLayoutDirection());
            if (drawableS.isStateful()) {
                drawableS.setState(c3939g.getDrawableState());
            }
            c();
        }
        c3939g.invalidate();
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        if (typedArray.hasValue(3)) {
            this.f34578g = AbstractC3985q0.b(typedArray.getInt(3, -1), this.f34578g);
            this.f34580i = true;
        }
        if (typedArray.hasValue(2)) {
            this.f34577f = fVarZ.r(2);
            this.f34579h = true;
        }
        fVarZ.B();
        c();
    }

    public final void c() {
        Drawable drawable = this.f34576e;
        if (drawable != null) {
            if (this.f34579h || this.f34580i) {
                Drawable drawableMutate = drawable.mutate();
                this.f34576e = drawableMutate;
                if (this.f34579h) {
                    F.a.h(drawableMutate, this.f34577f);
                }
                if (this.f34580i) {
                    F.a.i(this.f34576e, this.f34578g);
                }
                if (this.f34576e.isStateful()) {
                    this.f34576e.setState(this.f34575d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f34576e != null) {
            int max = this.f34575d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f34576e.getIntrinsicWidth();
                int intrinsicHeight = this.f34576e.getIntrinsicHeight();
                int i7 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i9 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f34576e.setBounds(-i7, -i9, i7, i9);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f34576e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
