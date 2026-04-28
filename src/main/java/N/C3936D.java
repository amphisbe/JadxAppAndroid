package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3936D extends RadioButton implements S.r {
    private C3998x mAppCompatEmojiTextHelper;
    private final C3978n mBackgroundTintHelper;
    private final C3988s mCompoundButtonHelper;
    private final C3955b0 mTextHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3936D(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        e1.a(context);
        d1.a(this, getContext());
        C3988s c3988s = new C3988s(this);
        this.mCompoundButtonHelper = c3988s;
        c3988s.b(attributeSet, i7);
        C3978n c3978n = new C3978n(this);
        this.mBackgroundTintHelper = c3978n;
        c3978n.d(attributeSet, i7);
        C3955b0 c3955b0 = new C3955b0(this);
        this.mTextHelper = c3955b0;
        c3955b0.f(attributeSet, i7);
        getEmojiTextViewHelper().a(attributeSet, i7);
    }

    private C3998x getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C3998x(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.a();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            c3988s.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    @Override // S.r
    public ColorStateList getSupportButtonTintList() {
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            return c3988s.f34809b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            return c3988s.f34810c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return ((android.support.v4.media.session.a) getEmojiTextViewHelper().f34838b.f35541b).E();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            if (c3988s.f34813f) {
                c3988s.f34813f = false;
            } else {
                c3988s.f34813f = true;
                c3988s.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z3) {
        getEmojiTextViewHelper().c(z3);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((android.support.v4.media.session.a) getEmojiTextViewHelper().f34838b.f35541b).w(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.mBackgroundTintHelper;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    @Override // S.r
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            c3988s.f34809b = colorStateList;
            c3988s.f34811d = true;
            c3988s.a();
        }
    }

    @Override // S.r
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C3988s c3988s = this.mCompoundButtonHelper;
        if (c3988s != null) {
            c3988s.f34810c = mode;
            c3988s.f34812e = true;
            c3988s.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i7) {
        setButtonDrawable(AbstractC4550a.o(getContext(), i7));
    }
}
