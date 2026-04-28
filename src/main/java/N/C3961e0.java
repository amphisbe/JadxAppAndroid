package n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import d4.C3303a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3961e0 extends TextView {
    private final C3978n mBackgroundTintHelper;
    private C3998x mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<K.f> mPrecomputedTextFuture;
    private InterfaceC3957c0 mSuperCaller;
    private final V mTextClassifierHelper;
    private final C3955b0 mTextHelper;

    public C3961e0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C3998x getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C3998x(this);
        }
        return this.mEmojiTextViewHelper;
    }

    public final void a() {
        Future<K.f> future = this.mPrecomputedTextFuture;
        if (future == null) {
            return;
        }
        try {
            this.mPrecomputedTextFuture = null;
            if (future.get() != null) {
                throw new ClassCastException();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            P4.f.v(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC3957c0 getSuperCaller() {
        if (this.mSuperCaller == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.mSuperCaller = new C3959d0(this);
            } else {
                this.mSuperCaller = new C3303a(this, 15);
            }
        }
        return this.mSuperCaller;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        a();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = v10.f34656b;
        return textClassifier == null ? U.a(v10.f34655a) : textClassifier;
    }

    public K.e getTextMetricsParamsCompat() {
        return P4.f.v(this);
    }

    public boolean isEmojiCompatEnabled() {
        return ((android.support.v4.media.session.a) getEmojiTextViewHelper().f34838b.f35541b).E();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        C3955b0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        C8.a.p(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i7, int i9) {
        a();
        super.onMeasure(i7, i9);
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

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().l(i7);
        } else {
            P4.f.G(this, i7);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i7) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().i(i7);
        } else {
            P4.f.H(this, i7);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i7) {
        L.f.c(i7);
        if (i7 != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i7 - r0, 1.0f);
        }
    }

    public void setPrecomputedText(K.f fVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        P4.f.v(this);
        throw null;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            v10.f34656b = textClassifier;
        }
    }

    public void setTextFuture(Future<K.f> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(K.e eVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = eVar.f4597b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i7 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i7 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i7 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i7 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i7 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i7 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i7 = 7;
            }
        }
        setTextDirection(i7);
        getPaint().set(eVar.f4596a);
        S.m.e(this, eVar.f4598c);
        S.m.h(this, eVar.f4599d);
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

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i7) {
        Typeface typefaceCreate;
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        if (typeface == null || i7 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            android.support.v4.media.session.a aVar = E.h.f2037a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i7);
        }
        this.mIsSetTypefaceProcessing = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i7);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3961e0(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        e1.a(context);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        d1.a(this, getContext());
        C3978n c3978n = new C3978n(this);
        this.mBackgroundTintHelper = c3978n;
        c3978n.d(attributeSet, i7);
        C3955b0 c3955b0 = new C3955b0(this);
        this.mTextHelper = c3955b0;
        c3955b0.f(attributeSet, i7);
        c3955b0.b();
        V v10 = new V();
        v10.f34655a = this;
        this.mTextClassifierHelper = v10;
        getEmojiTextViewHelper().a(attributeSet, i7);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i7 != 0 ? AbstractC4550a.o(context, i7) : null, i9 != 0 ? AbstractC4550a.o(context, i9) : null, i10 != 0 ? AbstractC4550a.o(context, i10) : null, i11 != 0 ? AbstractC4550a.o(context, i11) : null);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i7, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i7 != 0 ? AbstractC4550a.o(context, i7) : null, i9 != 0 ? AbstractC4550a.o(context, i9) : null, i10 != 0 ? AbstractC4550a.o(context, i10) : null, i11 != 0 ? AbstractC4550a.o(context, i11) : null);
        C3955b0 c3955b0 = this.mTextHelper;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }
}
