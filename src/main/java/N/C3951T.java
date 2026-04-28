package n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import m.ViewTreeObserverOnGlobalLayoutListenerC3880e;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.T, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3951T extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f34643i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3978n f34644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3941I f34646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f34647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3950S f34649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f34651h;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3951T(android.content.Context r13, android.util.AttributeSet r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C3951T.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i7 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f34651h;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            c3978n.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        return interfaceC3950S != null ? interfaceC3950S.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        return interfaceC3950S != null ? interfaceC3950S.k() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f34649f != null ? this.f34650g : super.getDropDownWidth();
    }

    public final InterfaceC3950S getInternalPopup() {
        return this.f34649f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        return interfaceC3950S != null ? interfaceC3950S.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f34645b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        return interfaceC3950S != null ? interfaceC3950S.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            return c3978n.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            return c3978n.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S == null || !interfaceC3950S.b()) {
            return;
        }
        interfaceC3950S.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (this.f34649f == null || View.MeasureSpec.getMode(i7) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i7)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C3949Q c3949q = (C3949Q) parcelable;
        super.onRestoreInstanceState(c3949q.getSuperState());
        if (!c3949q.f34634a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC3880e(this, 2));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C3949Q c3949q = new C3949Q(super.onSaveInstanceState());
        InterfaceC3950S interfaceC3950S = this.f34649f;
        c3949q.f34634a = interfaceC3950S != null && interfaceC3950S.b();
        return c3949q;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C3941I c3941i = this.f34646c;
        if (c3941i == null || !c3941i.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S == null) {
            return super.performClick();
        }
        if (interfaceC3950S.b()) {
            return true;
        }
        this.f34649f.j(AbstractC3943K.b(this), AbstractC3943K.a(this));
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            c3978n.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            c3978n.f(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i7) {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S == null) {
            super.setDropDownHorizontalOffset(i7);
        } else {
            interfaceC3950S.i(i7);
            interfaceC3950S.d(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i7) {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S != null) {
            interfaceC3950S.h(i7);
        } else {
            super.setDropDownVerticalOffset(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i7) {
        if (this.f34649f != null) {
            this.f34650g = i7;
        } else {
            super.setDropDownWidth(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S != null) {
            interfaceC3950S.n(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i7) {
        setPopupBackgroundDrawable(AbstractC4550a.o(getPopupContext(), i7));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S != null) {
            interfaceC3950S.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            c3978n.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3978n c3978n = this.f34644a;
        if (c3978n != null) {
            c3978n.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f34648e) {
            this.f34647d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC3950S interfaceC3950S = this.f34649f;
        if (interfaceC3950S != null) {
            Context context = this.f34645b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C3946N c3946n = new C3946N();
            c3946n.f34615a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c3946n.f34616b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC3944L.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC3950S.l(c3946n);
        }
    }
}
