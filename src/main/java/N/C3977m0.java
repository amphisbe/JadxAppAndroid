package n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: n.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3977m0 extends ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3978n f34769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3955b0 f34770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3998x f34771c;

    public C3977m0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        d1.a(this, getContext());
        C3978n c3978n = new C3978n(this);
        this.f34769a = c3978n;
        c3978n.d(attributeSet, R.attr.buttonStyleToggle);
        C3955b0 c3955b0 = new C3955b0(this);
        this.f34770b = c3955b0;
        c3955b0.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyleToggle);
    }

    private C3998x getEmojiTextViewHelper() {
        if (this.f34771c == null) {
            this.f34771c = new C3998x(this);
        }
        return this.f34771c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            c3978n.a();
        }
        C3955b0 c3955b0 = this.f34770b;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34770b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34770b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34770b;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34770b;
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
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.f34769a;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C3955b0 c3955b0 = this.f34770b;
        c3955b0.l(colorStateList);
        c3955b0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C3955b0 c3955b0 = this.f34770b;
        c3955b0.m(mode);
        c3955b0.b();
    }
}
