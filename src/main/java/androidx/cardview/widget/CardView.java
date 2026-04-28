package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.viewpager.widget.b;
import n4.C4019d;
import p.AbstractC4171a;
import q.C4233a;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f9421f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4019d f9422g = new C4019d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f9425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f9426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f9427e;

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.formal.shortsky.R.attr.cardViewStyle);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C4233a) ((Drawable) this.f9427e.f10326b)).f36118h;
    }

    public float getCardElevation() {
        return ((CardView) this.f9427e.f10327c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f9425c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f9425c.left;
    }

    public int getContentPaddingRight() {
        return this.f9425c.right;
    }

    public int getContentPaddingTop() {
        return this.f9425c.top;
    }

    public float getMaxCardElevation() {
        return ((C4233a) ((Drawable) this.f9427e.f10326b)).f36115e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f9424b;
    }

    public float getRadius() {
        return ((C4233a) ((Drawable) this.f9427e.f10326b)).f36111a;
    }

    public boolean getUseCompatPadding() {
        return this.f9423a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
    }

    public void setCardBackgroundColor(int i7) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i7);
        C4233a c4233a = (C4233a) ((Drawable) this.f9427e.f10326b);
        if (colorStateListValueOf == null) {
            c4233a.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        c4233a.f36118h = colorStateListValueOf;
        c4233a.f36112b.setColor(colorStateListValueOf.getColorForState(c4233a.getState(), c4233a.f36118h.getDefaultColor()));
        c4233a.invalidateSelf();
    }

    public void setCardElevation(float f5) {
        ((CardView) this.f9427e.f10327c).setElevation(f5);
    }

    public void setMaxCardElevation(float f5) {
        f9422g.c(this.f9427e, f5);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i7) {
        super.setMinimumHeight(i7);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i7) {
        super.setMinimumWidth(i7);
    }

    @Override // android.view.View
    public final void setPadding(int i7, int i9, int i10, int i11) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i7, int i9, int i10, int i11) {
    }

    public void setPreventCornerOverlap(boolean z3) {
        if (z3 != this.f9424b) {
            this.f9424b = z3;
            C4019d c4019d = f9422g;
            b bVar = this.f9427e;
            c4019d.c(bVar, ((C4233a) ((Drawable) bVar.f10326b)).f36115e);
        }
    }

    public void setRadius(float f5) {
        C4233a c4233a = (C4233a) ((Drawable) this.f9427e.f10326b);
        if (f5 == c4233a.f36111a) {
            return;
        }
        c4233a.f36111a = f5;
        c4233a.b(null);
        c4233a.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f9423a != z3) {
            this.f9423a = z3;
            C4019d c4019d = f9422g;
            b bVar = this.f9427e;
            c4019d.c(bVar, ((C4233a) ((Drawable) bVar.f10326b)).f36115e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i7);
        Rect rect = new Rect();
        this.f9425c = rect;
        this.f9426d = new Rect();
        b bVar = new b(this);
        this.f9427e = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4171a.f35763a, i7, com.formal.shortsky.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f9421f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.formal.shortsky.R.color.cardview_light_background) : getResources().getColor(com.formal.shortsky.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f9423a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f9424b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        C4019d c4019d = f9422g;
        C4233a c4233a = new C4233a(colorStateListValueOf, dimension);
        bVar.f10326b = c4233a;
        setBackgroundDrawable(c4233a);
        setClipToOutline(true);
        setElevation(dimension2);
        c4019d.c(bVar, dimension3);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C4233a c4233a = (C4233a) ((Drawable) this.f9427e.f10326b);
        if (colorStateList == null) {
            c4233a.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c4233a.f36118h = colorStateList;
        c4233a.f36112b.setColor(colorStateList.getColorForState(c4233a.getState(), c4233a.f36118h.getDefaultColor()));
        c4233a.invalidateSelf();
    }
}
