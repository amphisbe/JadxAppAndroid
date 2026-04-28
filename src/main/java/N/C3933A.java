package n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3933A extends MultiAutoCompleteTextView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34560d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3978n f34561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3955b0 f34562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3996w f34563c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3933A(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.formal.shortsky.R.attr.autoCompleteTextViewStyle);
        e1.a(context);
        d1.a(this, getContext());
        a2.f fVarZ = a2.f.z(getContext(), attributeSet, f34560d, com.formal.shortsky.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) fVarZ.f9077c).hasValue(0)) {
            setDropDownBackgroundDrawable(fVarZ.s(0));
        }
        fVarZ.B();
        C3978n c3978n = new C3978n(this);
        this.f34561a = c3978n;
        c3978n.d(attributeSet, com.formal.shortsky.R.attr.autoCompleteTextViewStyle);
        C3955b0 c3955b0 = new C3955b0(this);
        this.f34562b = c3955b0;
        c3955b0.f(attributeSet, com.formal.shortsky.R.attr.autoCompleteTextViewStyle);
        c3955b0.b();
        C3996w c3996w = new C3996w(this);
        this.f34563c = c3996w;
        c3996w.b(attributeSet, com.formal.shortsky.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerA = c3996w.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            c3978n.a();
        }
        C3955b0 c3955b0 = this.f34562b;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34562b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34562b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C8.a.p(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.f34563c.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34562b;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34562b;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i7) {
        setDropDownBackgroundDrawable(AbstractC4550a.o(getContext(), i7));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        this.f34563c.d(z3);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f34563c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.f34561a;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C3955b0 c3955b0 = this.f34562b;
        c3955b0.l(colorStateList);
        c3955b0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C3955b0 c3955b0 = this.f34562b;
        c3955b0.m(mode);
        c3955b0.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C3955b0 c3955b0 = this.f34562b;
        if (c3955b0 != null) {
            c3955b0.g(context, i7);
        }
    }
}
