package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3988s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f34808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f34809b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f34810c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34811d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34812e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34813f;

    public C3988s(CompoundButton compoundButton) {
        this.f34808a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f34808a;
        Drawable drawableA = S.c.a(compoundButton);
        if (drawableA != null) {
            if (this.f34811d || this.f34812e) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f34811d) {
                    F.a.h(drawableMutate, this.f34809b);
                }
                if (this.f34812e) {
                    F.a.i(drawableMutate, this.f34810c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i7) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.f34808a;
        Context context = compoundButton.getContext();
        int[] iArr = h.a.f32487m;
        a2.f fVarZ = a2.f.z(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        AbstractC0561e0.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, i7);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC4550a.o(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(AbstractC4550a.o(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC4550a.o(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                S.b.c(compoundButton, fVarZ.r(2));
            }
            if (typedArray.hasValue(3)) {
                S.b.d(compoundButton, AbstractC3985q0.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            fVarZ.B();
        }
    }
}
