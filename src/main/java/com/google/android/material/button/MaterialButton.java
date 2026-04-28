package com.google.android.material.button;

import C.h;
import J5.a;
import J5.b;
import J5.c;
import M.AbstractC0561e0;
import R1.q;
import R5.k;
import Yb.l;
import Z5.j;
import Z5.v;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import f6.AbstractC3470a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n.C3980o;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialButton extends C3980o implements Checkable, v {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f20149o = {R.attr.state_checkable};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f20150p = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f20151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f20152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f20153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f20154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f20155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f20156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f20157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20159i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20161m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20162n;

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, com.formal.shortsky.R.attr.materialButtonStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Button), attributeSet, com.formal.shortsky.R.attr.materialButtonStyle);
        this.f20152b = new LinkedHashSet();
        this.f20160l = false;
        this.f20161m = false;
        Context context2 = getContext();
        TypedArray typedArrayG = k.g(context2, attributeSet, C5.a.f939p, com.formal.shortsky.R.attr.materialButtonStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.k = typedArrayG.getDimensionPixelSize(12, 0);
        int i7 = typedArrayG.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f20154d = k.h(i7, mode);
        this.f20155e = AbstractC4550a.l(getContext(), typedArrayG, 14);
        this.f20156f = AbstractC4550a.p(getContext(), typedArrayG, 10);
        this.f20162n = typedArrayG.getInteger(11, 1);
        this.f20158h = typedArrayG.getDimensionPixelSize(13, 0);
        c cVar = new c(this, Z5.k.b(context2, attributeSet, com.formal.shortsky.R.attr.materialButtonStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Button).a());
        this.f20151a = cVar;
        cVar.f4399c = typedArrayG.getDimensionPixelOffset(1, 0);
        cVar.f4400d = typedArrayG.getDimensionPixelOffset(2, 0);
        cVar.f4401e = typedArrayG.getDimensionPixelOffset(3, 0);
        cVar.f4402f = typedArrayG.getDimensionPixelOffset(4, 0);
        if (typedArrayG.hasValue(8)) {
            int dimensionPixelSize = typedArrayG.getDimensionPixelSize(8, -1);
            cVar.f4403g = dimensionPixelSize;
            float f5 = dimensionPixelSize;
            j jVarE = cVar.f4398b.e();
            jVarE.f8809e = new Z5.a(f5);
            jVarE.f8810f = new Z5.a(f5);
            jVarE.f8811g = new Z5.a(f5);
            jVarE.f8812h = new Z5.a(f5);
            cVar.c(jVarE.a());
            cVar.f4410p = true;
        }
        cVar.f4404h = typedArrayG.getDimensionPixelSize(20, 0);
        cVar.f4405i = k.h(typedArrayG.getInt(7, -1), mode);
        cVar.j = AbstractC4550a.l(getContext(), typedArrayG, 6);
        cVar.k = AbstractC4550a.l(getContext(), typedArrayG, 19);
        cVar.f4406l = AbstractC4550a.l(getContext(), typedArrayG, 16);
        cVar.f4411q = typedArrayG.getBoolean(5, false);
        cVar.f4414t = typedArrayG.getDimensionPixelSize(9, 0);
        cVar.f4412r = typedArrayG.getBoolean(21, true);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayG.hasValue(0)) {
            cVar.f4409o = true;
            setSupportBackgroundTintList(cVar.j);
            setSupportBackgroundTintMode(cVar.f4405i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.f4399c, paddingTop + cVar.f4401e, paddingEnd + cVar.f4400d, paddingBottom + cVar.f4402f);
        typedArrayG.recycle();
        setCompoundDrawablePadding(this.k);
        d(this.f20156f != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i7 = 0; i7 < lineCount; i7++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i7));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.f20151a;
        return cVar != null && cVar.f4411q;
    }

    public final boolean b() {
        c cVar = this.f20151a;
        return (cVar == null || cVar.f4409o) ? false : true;
    }

    public final void c() {
        int i7 = this.f20162n;
        boolean z3 = true;
        if (i7 != 1 && i7 != 2) {
            z3 = false;
        }
        if (z3) {
            setCompoundDrawablesRelative(this.f20156f, null, null, null);
            return;
        }
        if (i7 == 3 || i7 == 4) {
            setCompoundDrawablesRelative(null, null, this.f20156f, null);
        } else if (i7 == 16 || i7 == 32) {
            setCompoundDrawablesRelative(null, this.f20156f, null, null);
        }
    }

    public final void d(boolean z3) {
        Drawable drawable = this.f20156f;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f20156f = drawableMutate;
            F.a.h(drawableMutate, this.f20155e);
            PorterDuff.Mode mode = this.f20154d;
            if (mode != null) {
                F.a.i(this.f20156f, mode);
            }
            int intrinsicWidth = this.f20158h;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f20156f.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f20158h;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f20156f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f20156f;
            int i7 = this.f20159i;
            int i9 = this.j;
            drawable2.setBounds(i7, i9, intrinsicWidth + i7, intrinsicHeight + i9);
            this.f20156f.setVisible(true, z3);
        }
        if (z3) {
            c();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i10 = this.f20162n;
        if (((i10 == 1 || i10 == 2) && drawable3 != this.f20156f) || (((i10 == 3 || i10 == 4) && drawable5 != this.f20156f) || ((i10 == 16 || i10 == 32) && drawable4 != this.f20156f))) {
            c();
        }
    }

    public final void e(int i7, int i9) {
        if (this.f20156f == null || getLayout() == null) {
            return;
        }
        int i10 = this.f20162n;
        if (!(i10 == 1 || i10 == 2) && i10 != 3 && i10 != 4) {
            if (i10 == 16 || i10 == 32) {
                this.f20159i = 0;
                if (i10 == 16) {
                    this.j = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.f20158h;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f20156f.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i9 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.k) - getPaddingBottom()) / 2);
                if (this.j != iMax) {
                    this.j = iMax;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.j = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i11 = this.f20162n;
        if (i11 == 1 || i11 == 3 || ((i11 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i11 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f20159i = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.f20158h;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f20156f.getIntrinsicWidth();
        }
        int textLayoutWidth = i7 - getTextLayoutWidth();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.k) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f20162n == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f20159i != paddingEnd) {
            this.f20159i = paddingEnd;
            d(false);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f20157g)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f20157g;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.f20151a.f4403g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f20156f;
    }

    public int getIconGravity() {
        return this.f20162n;
    }

    public int getIconPadding() {
        return this.k;
    }

    public int getIconSize() {
        return this.f20158h;
    }

    public ColorStateList getIconTint() {
        return this.f20155e;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f20154d;
    }

    public int getInsetBottom() {
        return this.f20151a.f4402f;
    }

    public int getInsetTop() {
        return this.f20151a.f4401e;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f20151a.f4406l;
        }
        return null;
    }

    @NonNull
    public Z5.k getShapeAppearanceModel() {
        if (b()) {
            return this.f20151a.f4398b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f20151a.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f20151a.f4404h;
        }
        return 0;
    }

    @Override // n.C3980o
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f20151a.j : super.getSupportBackgroundTintList();
    }

    @Override // n.C3980o
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f20151a.f4405i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f20160l;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            l.a0(this, this.f20151a.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20149o);
        }
        if (this.f20160l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20150p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // n.C3980o, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f20160l);
    }

    @Override // n.C3980o, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(this.f20160l);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // n.C3980o, android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setChecked(bVar.f4396a);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f4396a = this.f20160l;
        return bVar;
    }

    @Override // n.C3980o, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        super.onTextChanged(charSequence, i7, i9, i10);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f20151a.f4412r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f20156f != null) {
            if (this.f20156f.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(@Nullable String str) {
        this.f20157g = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        if (!b()) {
            super.setBackgroundColor(i7);
            return;
        }
        c cVar = this.f20151a;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i7);
        }
    }

    @Override // n.C3980o, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f20151a;
        cVar.f4409o = true;
        ColorStateList colorStateList = cVar.j;
        MaterialButton materialButton = cVar.f4397a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.f4405i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // n.C3980o, android.view.View
    public void setBackgroundResource(int i7) {
        setBackgroundDrawable(i7 != 0 ? AbstractC4550a.o(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z3) {
        if (b()) {
            this.f20151a.f4411q = z3;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z3) {
        if (a() && isEnabled() && this.f20160l != z3) {
            this.f20160l = z3;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z7 = this.f20160l;
                if (!materialButtonToggleGroup.f20168f) {
                    materialButtonToggleGroup.b(getId(), z7);
                }
            }
            if (this.f20161m) {
                return;
            }
            this.f20161m = true;
            Iterator it = this.f20152b.iterator();
            if (it.hasNext()) {
                throw e.e(it);
            }
            this.f20161m = false;
        }
    }

    public void setCornerRadius(int i7) {
        if (b()) {
            c cVar = this.f20151a;
            if (cVar.f4410p && cVar.f4403g == i7) {
                return;
            }
            cVar.f4403g = i7;
            cVar.f4410p = true;
            float f5 = i7;
            j jVarE = cVar.f4398b.e();
            jVarE.f8809e = new Z5.a(f5);
            jVarE.f8810f = new Z5.a(f5);
            jVarE.f8811g = new Z5.a(f5);
            jVarE.f8812h = new Z5.a(f5);
            cVar.c(jVarE.a());
        }
    }

    public void setCornerRadiusResource(int i7) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        if (b()) {
            this.f20151a.b(false).j(f5);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f20156f != drawable) {
            this.f20156f = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i7) {
        if (this.f20162n != i7) {
            this.f20162n = i7;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i7) {
        if (this.k != i7) {
            this.k = i7;
            setCompoundDrawablePadding(i7);
        }
    }

    public void setIconResource(int i7) {
        setIcon(i7 != 0 ? AbstractC4550a.o(getContext(), i7) : null);
    }

    public void setIconSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f20158h != i7) {
            this.f20158h = i7;
            d(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f20155e != colorStateList) {
            this.f20155e = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f20154d != mode) {
            this.f20154d = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i7) {
        setIconTint(h.getColorStateList(getContext(), i7));
    }

    public void setInsetBottom(int i7) {
        c cVar = this.f20151a;
        cVar.d(cVar.f4401e, i7);
    }

    public void setInsetTop(int i7) {
        c cVar = this.f20151a;
        cVar.d(i7, cVar.f4402f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable a aVar) {
        this.f20153c = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z3) {
        a aVar = this.f20153c;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((q) aVar).f6940b).invalidate();
        }
        super.setPressed(z3);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f20151a;
            if (cVar.f4406l != colorStateList) {
                cVar.f4406l = colorStateList;
                MaterialButton materialButton = cVar.f4397a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(X5.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i7) {
        if (b()) {
            setRippleColor(h.getColorStateList(getContext(), i7));
        }
    }

    @Override // Z5.v
    public void setShapeAppearanceModel(@NonNull Z5.k kVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f20151a.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z3) {
        if (b()) {
            c cVar = this.f20151a;
            cVar.f4408n = z3;
            cVar.f();
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (b()) {
            c cVar = this.f20151a;
            if (cVar.k != colorStateList) {
                cVar.k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i7) {
        if (b()) {
            setStrokeColor(h.getColorStateList(getContext(), i7));
        }
    }

    public void setStrokeWidth(int i7) {
        if (b()) {
            c cVar = this.f20151a;
            if (cVar.f4404h != i7) {
                cVar.f4404h = i7;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i7) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // n.C3980o
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f20151a;
        if (cVar.j != colorStateList) {
            cVar.j = colorStateList;
            if (cVar.b(false) != null) {
                F.a.h(cVar.b(false), cVar.j);
            }
        }
    }

    @Override // n.C3980o
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f20151a;
        if (cVar.f4405i != mode) {
            cVar.f4405i = mode;
            if (cVar.b(false) == null || cVar.f4405i == null) {
                return;
            }
            F.a.i(cVar.b(false), cVar.f4405i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i7) {
        super.setTextAlignment(i7);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z3) {
        this.f20151a.f4412r = z3;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f20160l);
    }
}
