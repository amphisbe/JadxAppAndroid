package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.formal.shortsky.R;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3984q extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3986r f34794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3978n f34795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3955b0 f34796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3998x f34797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3984q(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        e1.a(context);
        d1.a(this, getContext());
        C3955b0 c3955b0 = new C3955b0(this);
        this.f34796c = c3955b0;
        c3955b0.f(attributeSet, R.attr.checkedTextViewStyle);
        c3955b0.b();
        C3978n c3978n = new C3978n(this);
        this.f34795b = c3978n;
        c3978n.d(attributeSet, R.attr.checkedTextViewStyle);
        this.f34794a = new C3986r(this);
        Context context2 = getContext();
        int[] iArr = h.a.f32486l;
        a2.f fVarZ = a2.f.z(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        AbstractC0561e0.o(this, getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(AbstractC4550a.o(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(AbstractC4550a.o(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(AbstractC4550a.o(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(fVarZ.r(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(AbstractC3985q0.b(typedArray.getInt(3, -1), null));
            }
            fVarZ.B();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            fVarZ.B();
            throw th;
        }
    }

    private C3998x getEmojiTextViewHelper() {
        if (this.f34797d == null) {
            this.f34797d = new C3998x(this);
        }
        return this.f34797d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3955b0 c3955b0 = this.f34796c;
        if (c3955b0 != null) {
            c3955b0.b();
        }
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            c3978n.a();
        }
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            c3986r.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof S.p ? ((S.p) customSelectionActionModeCallback).f7157a : customSelectionActionModeCallback;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            return c3986r.f34801b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            return c3986r.f34802c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f34796c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f34796c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C8.a.p(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        getEmojiTextViewHelper().b(z3);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            if (c3986r.f34805f) {
                c3986r.f34805f = false;
            } else {
                c3986r.f34805f = true;
                c3986r.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34796c;
        if (c3955b0 != null) {
            c3955b0.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3955b0 c3955b0 = this.f34796c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.f34795b;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            c3986r.f34801b = colorStateList;
            c3986r.f34803d = true;
            c3986r.a();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C3986r c3986r = this.f34794a;
        if (c3986r != null) {
            c3986r.f34802c = mode;
            c3986r.f34804e = true;
            c3986r.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C3955b0 c3955b0 = this.f34796c;
        c3955b0.l(colorStateList);
        c3955b0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C3955b0 c3955b0 = this.f34796c;
        c3955b0.m(mode);
        c3955b0.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C3955b0 c3955b0 = this.f34796c;
        if (c3955b0 != null) {
            c3955b0.g(context, i7);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i7) {
        setCheckMarkDrawable(AbstractC4550a.o(getContext(), i7));
    }
}
