package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import h.a;
import m.AbstractC3878c;
import m.C3877b;
import m.C3890o;
import m.InterfaceC3870A;
import m.InterfaceC3887l;
import m.MenuC3888m;
import n.C3961e0;
import n.InterfaceC3970j;
import n.o1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C3961e0 implements InterfaceC3870A, View.OnClickListener, InterfaceC3970j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3890o f9207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f9208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f9209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3887l f9210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3877b f9211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC3878c f9212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9214i;
    public final int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9215l;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f9213h = b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f32479c, 0, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f9215l = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.k = -1;
        setSaveEnabled(false);
    }

    public final boolean b() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        return i7 >= 480 || (i7 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // m.InterfaceC3870A
    public final void c(C3890o c3890o) {
        this.f9207b = c3890o;
        setIcon(c3890o.getIcon());
        setTitle(c3890o.getTitleCondensed());
        setId(c3890o.f34395a);
        setVisibility(c3890o.isVisible() ? 0 : 8);
        setEnabled(c3890o.isEnabled());
        if (c3890o.hasSubMenu() && this.f9211f == null) {
            this.f9211f = new C3877b(this);
        }
    }

    public final void d() {
        boolean z3 = true;
        boolean z7 = !TextUtils.isEmpty(this.f9208c);
        if (this.f9209d != null && ((this.f9207b.f34417y & 4) != 4 || (!this.f9213h && !this.f9214i))) {
            z3 = false;
        }
        boolean z10 = z7 & z3;
        setText(z10 ? this.f9208c : null);
        CharSequence charSequence = this.f9207b.f34409q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z10 ? null : this.f9207b.f34399e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f9207b.f34410r;
        if (TextUtils.isEmpty(charSequence2)) {
            o1.a(this, z10 ? null : this.f9207b.f34399e);
        } else {
            o1.a(this, charSequence2);
        }
    }

    @Override // n.InterfaceC3970j
    public final boolean g() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // m.InterfaceC3870A
    public C3890o getItemData() {
        return this.f9207b;
    }

    @Override // n.InterfaceC3970j
    public final boolean h() {
        return !TextUtils.isEmpty(getText()) && this.f9207b.getIcon() == null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC3887l interfaceC3887l = this.f9210e;
        if (interfaceC3887l != null) {
            interfaceC3887l.a(this.f9207b);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f9213h = b();
        d();
    }

    @Override // n.C3961e0, android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i9) {
        int i10;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i10 = this.k) >= 0) {
            super.setPadding(i10, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i7, i9);
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int measuredWidth = getMeasuredWidth();
        int i11 = this.j;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i11) : i11;
        if (mode != 1073741824 && i11 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i9);
        }
        if (!zIsEmpty || this.f9209d == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f9209d.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C3877b c3877b;
        if (this.f9207b.hasSubMenu() && (c3877b = this.f9211f) != null && c3877b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f9214i != z3) {
            this.f9214i = z3;
            C3890o c3890o = this.f9207b;
            if (c3890o != null) {
                MenuC3888m menuC3888m = c3890o.f34406n;
                menuC3888m.k = true;
                menuC3888m.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f9209d = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i7 = this.f9215l;
            if (intrinsicWidth > i7) {
                intrinsicHeight = (int) (intrinsicHeight * (i7 / intrinsicWidth));
                intrinsicWidth = i7;
            }
            if (intrinsicHeight > i7) {
                intrinsicWidth = (int) (intrinsicWidth * (i7 / intrinsicHeight));
            } else {
                i7 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i7);
        }
        setCompoundDrawables(drawable, null, null, null);
        d();
    }

    public void setItemInvoker(InterfaceC3887l interfaceC3887l) {
        this.f9210e = interfaceC3887l;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i7, int i9, int i10, int i11) {
        this.k = i7;
        super.setPadding(i7, i9, i10, i11);
    }

    public void setPopupCallback(AbstractC3878c abstractC3878c) {
        this.f9212g = abstractC3878c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f9208c = charSequence;
        d();
    }
}
