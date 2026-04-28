package com.google.android.material.internal;

import D.o;
import F.a;
import I5.i;
import M.AbstractC0561e0;
import R5.d;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.WeakHashMap;
import m.C3890o;
import m.InterfaceC3870A;
import n.A0;
import n.o1;

/* JADX INFO: loaded from: classes3.dex */
public class NavigationMenuItemView extends d implements InterfaceC3870A {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int[] f20282G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public FrameLayout f20283A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C3890o f20284B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f20285C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f20286D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f20287E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final i f20288F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20289v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f20290w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f20291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f20292y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f20293z;

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20292y = true;
        i iVar = new i(this, 3);
        this.f20288F = iVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.formal.shortsky.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.formal.shortsky.R.id.design_menu_item_text);
        this.f20293z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        AbstractC0561e0.p(checkedTextView, iVar);
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.f20283A == null) {
                this.f20283A = (FrameLayout) ((ViewStub) findViewById(com.formal.shortsky.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f20283A.removeAllViews();
            this.f20283A.addView(view);
        }
    }

    @Override // m.InterfaceC3870A
    public final void c(C3890o c3890o) {
        StateListDrawable stateListDrawable;
        this.f20284B = c3890o;
        int i7 = c3890o.f34395a;
        if (i7 > 0) {
            setId(i7);
        }
        setVisibility(c3890o.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.formal.shortsky.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f20282G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            setBackground(stateListDrawable);
        }
        setCheckable(c3890o.isCheckable());
        setChecked(c3890o.isChecked());
        setEnabled(c3890o.isEnabled());
        setTitle(c3890o.f34399e);
        setIcon(c3890o.getIcon());
        setActionView(c3890o.getActionView());
        setContentDescription(c3890o.f34409q);
        o1.a(this, c3890o.f34410r);
        C3890o c3890o2 = this.f20284B;
        CharSequence charSequence = c3890o2.f34399e;
        CheckedTextView checkedTextView = this.f20293z;
        if (charSequence == null && c3890o2.getIcon() == null && this.f20284B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f20283A;
            if (frameLayout != null) {
                A0 a02 = (A0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) a02).width = -1;
                this.f20283A.setLayoutParams(a02);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f20283A;
        if (frameLayout2 != null) {
            A0 a03 = (A0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) a03).width = -2;
            this.f20283A.setLayoutParams(a03);
        }
    }

    @Override // m.InterfaceC3870A
    public C3890o getItemData() {
        return this.f20284B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        C3890o c3890o = this.f20284B;
        if (c3890o != null && c3890o.isCheckable() && this.f20284B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20282G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z3) {
        refreshDrawableState();
        if (this.f20291x != z3) {
            this.f20291x = z3;
            this.f20288F.sendAccessibilityEvent(this.f20293z, 2048);
        }
    }

    public void setChecked(boolean z3) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f20293z;
        checkedTextView.setChecked(z3);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z3 && this.f20292y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i7) {
        setPadding(i7, getPaddingTop(), i7, getPaddingBottom());
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.f20286D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                a.h(drawable, this.f20285C);
            }
            int i7 = this.f20289v;
            drawable.setBounds(0, 0, i7, i7);
        } else if (this.f20290w) {
            if (this.f20287E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = o.f1132a;
                Drawable drawableA = D.i.a(resources, com.formal.shortsky.R.drawable.navigation_empty_icon, theme);
                this.f20287E = drawableA;
                if (drawableA != null) {
                    int i9 = this.f20289v;
                    drawableA.setBounds(0, 0, i9, i9);
                }
            }
            drawable = this.f20287E;
        }
        this.f20293z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i7) {
        this.f20293z.setCompoundDrawablePadding(i7);
    }

    public void setIconSize(int i7) {
        this.f20289v = i7;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f20285C = colorStateList;
        this.f20286D = colorStateList != null;
        C3890o c3890o = this.f20284B;
        if (c3890o != null) {
            setIcon(c3890o.getIcon());
        }
    }

    public void setMaxLines(int i7) {
        this.f20293z.setMaxLines(i7);
    }

    public void setNeedsEmptyIcon(boolean z3) {
        this.f20290w = z3;
    }

    public void setTextAppearance(int i7) {
        this.f20293z.setTextAppearance(i7);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f20293z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f20293z.setText(charSequence);
    }
}
