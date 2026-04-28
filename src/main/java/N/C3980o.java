package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: renamed from: n.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3980o extends Button {
    private C3998x mAppCompatEmojiTextHelper;
    private final C3978n mBackgroundTintHelper;
    private final C3955b0 mTextHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3980o(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        e1.a(context);
        d1.a(this, getContext());
        C3978n c3978n = new C3978n(this);
        this.mBackgroundTintHelper = c3978n;
        c3978n.d(attributeSet, i7);
        C3955b0 c3955b0 = new C3955b0(this);
        this.mTextHelper = c3955b0;
        c3955b0.f(attributeSet, i7);
        c3955b0.b();
        getEmojiTextViewHelper().a(attributeSet, i7);
    }

    private C3998x getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C3998x(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (r1.f34807b) {
            return super.getAutoSizeMaxTextSize();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            return Math.round(c3955b0.f34680i.f34758e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (r1.f34807b) {
            return super.getAutoSizeMinTextSize();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            return Math.round(c3955b0.f34680i.f34757d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (r1.f34807b) {
            return super.getAutoSizeStepGranularity();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            return Math.round(c3955b0.f34680i.f34756c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (r1.f34807b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C3955b0 c3955b0 = this.mTextHelper;
        return c3955b0 != null ? c3955b0.f34680i.f34759f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (r1.f34807b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            return c3955b0.f34680i.f34754a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof S.p ? ((S.p) customSelectionActionModeCallback).f7157a : customSelectionActionModeCallback;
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return ((android.support.v4.media.session.a) getEmojiTextViewHelper().f34838b.f35541b).E();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 == null || r1.f34807b) {
            return;
        }
        c3955b0.f34680i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        super.onTextChanged(charSequence, i7, i9, i10);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 == null || r1.f34807b || !c3955b0.f34680i.f()) {
            return;
        }
        this.mTextHelper.f34680i.a();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i7, int i9, int i10, int i11) throws IllegalArgumentException {
        if (r1.f34807b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i7, i9, i10, i11);
            return;
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.i(i7, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i7) throws IllegalArgumentException {
        if (r1.f34807b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i7);
            return;
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.j(iArr, i7);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i7) {
        if (r1.f34807b) {
            super.setAutoSizeTextTypeWithDefaults(i7);
            return;
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.k(i7);
        }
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(P4.f.O(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        getEmojiTextViewHelper().c(z3);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((android.support.v4.media.session.a) getEmojiTextViewHelper().f34838b.f35541b).w(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z3) {
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.f34672a.setAllCaps(z3);
        }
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.g(context, i7);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i7, float f5) {
        boolean z3 = r1.f34807b;
        if (z3) {
            super.setTextSize(i7, f5);
            return;
        }
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 == null || z3) {
            return;
        }
        C3975l0 c3975l0 = c3955b0.f34680i;
        if (c3975l0.f()) {
            return;
        }
        c3975l0.g(f5, i7);
    }
}
