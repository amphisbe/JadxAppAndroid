package androidx.appcompat.widget;

import Aa.e;
import I5.h;
import M.AbstractC0561e0;
import M.C0581o0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import l.AbstractC3833b;
import m.InterfaceC3871B;
import m.MenuC3888m;
import n.C3960e;
import n.C3968i;
import n.r1;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f9244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3968i f9245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0581o0 f9247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f9250i;
    public CharSequence j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f9251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f9252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f9253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f9254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f9255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f9259t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f9242a = new e(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f9243b = context;
        } else {
            this.f9243b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32480d, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : AbstractC4550a.o(context, resourceId);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(drawable);
        this.f9256q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f9257r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f9246e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f9259t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i7, int i9) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), i9);
        return Math.max(0, i7 - view.getMeasuredWidth());
    }

    public static int g(View view, boolean z3, int i7, int i9, int i10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = ((i10 - measuredHeight) / 2) + i9;
        if (z3) {
            view.layout(i7 - measuredWidth, i11, i7, measuredHeight + i11);
        } else {
            view.layout(i7, i11, i7 + measuredWidth, measuredHeight + i11);
        }
        return z3 ? -measuredWidth : measuredWidth;
    }

    public final void c(AbstractC3833b abstractC3833b) {
        View view = this.k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f9259t, (ViewGroup) this, false);
            this.k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.k);
        }
        View viewFindViewById = this.k.findViewById(R.id.action_mode_close_button);
        this.f9251l = viewFindViewById;
        viewFindViewById.setOnClickListener(new h(abstractC3833b, 4));
        MenuC3888m menuC3888mC = abstractC3833b.c();
        C3968i c3968i = this.f9245d;
        if (c3968i != null) {
            c3968i.j();
            C3960e c3960e = c3968i.f34737t;
            if (c3960e != null && c3960e.b()) {
                c3960e.f34440i.dismiss();
            }
        }
        C3968i c3968i2 = new C3968i(getContext());
        this.f9245d = c3968i2;
        c3968i2.f34729l = true;
        c3968i2.f34730m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuC3888mC.b(this.f9245d, this.f9243b);
        C3968i c3968i3 = this.f9245d;
        InterfaceC3871B interfaceC3871B = c3968i3.f34727h;
        if (interfaceC3871B == null) {
            InterfaceC3871B interfaceC3871B2 = (InterfaceC3871B) c3968i3.f34723d.inflate(c3968i3.f34725f, (ViewGroup) this, false);
            c3968i3.f34727h = interfaceC3871B2;
            interfaceC3871B2.d(c3968i3.f34722c);
            c3968i3.e();
        }
        InterfaceC3871B interfaceC3871B3 = c3968i3.f34727h;
        if (interfaceC3871B != interfaceC3871B3) {
            ((ActionMenuView) interfaceC3871B3).setPresenter(c3968i3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) interfaceC3871B3;
        this.f9244c = actionMenuView;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        actionMenuView.setBackground(null);
        addView(this.f9244c, layoutParams);
    }

    public final void d() {
        if (this.f9253n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f9253n = linearLayout;
            this.f9254o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f9255p = (TextView) this.f9253n.findViewById(R.id.action_bar_subtitle);
            int i7 = this.f9256q;
            if (i7 != 0) {
                this.f9254o.setTextAppearance(getContext(), i7);
            }
            int i9 = this.f9257r;
            if (i9 != 0) {
                this.f9255p.setTextAppearance(getContext(), i9);
            }
        }
        this.f9254o.setText(this.f9250i);
        this.f9255p.setText(this.j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f9250i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.j);
        this.f9255p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f9253n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f9253n.getParent() == null) {
            addView(this.f9253n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f9252m = null;
        this.f9244c = null;
        this.f9245d = null;
        View view = this.f9251l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f9247f != null ? this.f9242a.f273b : getVisibility();
    }

    public int getContentHeight() {
        return this.f9246e;
    }

    public CharSequence getSubtitle() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.f9250i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i7) {
        if (i7 != getVisibility()) {
            C0581o0 c0581o0 = this.f9247f;
            if (c0581o0 != null) {
                c0581o0.b();
            }
            super.setVisibility(i7);
        }
    }

    public final C0581o0 i(int i7, long j) {
        C0581o0 c0581o0 = this.f9247f;
        if (c0581o0 != null) {
            c0581o0.b();
        }
        e eVar = this.f9242a;
        if (i7 != 0) {
            C0581o0 c0581o0A = AbstractC0561e0.a(this);
            c0581o0A.a(0.0f);
            c0581o0A.c(j);
            ((ActionBarContextView) eVar.f274c).f9247f = c0581o0A;
            eVar.f273b = i7;
            c0581o0A.d(eVar);
            return c0581o0A;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0581o0 c0581o0A2 = AbstractC0561e0.a(this);
        c0581o0A2.a(1.0f);
        c0581o0A2.c(j);
        ((ActionBarContextView) eVar.f274c).f9247f = c0581o0A2;
        eVar.f273b = i7;
        c0581o0A2.d(eVar);
        return c0581o0A2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, h.a.f32477a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C3968i c3968i = this.f9245d;
        if (c3968i != null) {
            Configuration configuration2 = c3968i.f34721b.getResources().getConfiguration();
            int i7 = configuration2.screenWidthDp;
            int i9 = configuration2.screenHeightDp;
            c3968i.f34733p = (configuration2.smallestScreenWidthDp > 600 || i7 > 600 || (i7 > 960 && i9 > 720) || (i7 > 720 && i9 > 960)) ? 5 : (i7 >= 500 || (i7 > 640 && i9 > 480) || (i7 > 480 && i9 > 640)) ? 4 : i7 >= 360 ? 3 : 2;
            MenuC3888m menuC3888m = c3968i.f34722c;
            if (menuC3888m != null) {
                menuC3888m.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3968i c3968i = this.f9245d;
        if (c3968i != null) {
            c3968i.j();
            C3960e c3960e = this.f9245d.f34737t;
            if (c3960e == null || !c3960e.b()) {
                return;
            }
            c3960e.f34440i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f9249h = false;
        }
        if (!this.f9249h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f9249h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f9249h = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        boolean zA = r1.a(this);
        int paddingRight = zA ? (i10 - i7) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
        View view = this.k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            int i12 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i13 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i14 = zA ? paddingRight - i12 : paddingRight + i12;
            int iG = g(this.k, zA, i14, paddingTop, paddingTop2) + i14;
            paddingRight = zA ? iG - i13 : iG + i13;
        }
        LinearLayout linearLayout = this.f9253n;
        if (linearLayout != null && this.f9252m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.f9253n, zA, paddingRight, paddingTop, paddingTop2);
        }
        View view2 = this.f9252m;
        if (view2 != null) {
            g(view2, zA, paddingRight, paddingTop, paddingTop2);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i10 - i7) - getPaddingRight();
        ActionMenuView actionMenuView = this.f9244c;
        if (actionMenuView != null) {
            g(actionMenuView, !zA, paddingLeft, paddingTop, paddingTop2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i9) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i7);
        int size2 = this.f9246e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i9);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f9244c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f9244c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f9253n;
        if (linearLayout != null && this.f9252m == null) {
            if (this.f9258s) {
                this.f9253n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f9253n.getMeasuredWidth();
                boolean z3 = measuredWidth <= paddingLeft;
                if (z3) {
                    paddingLeft -= measuredWidth;
                }
                this.f9253n.setVisibility(z3 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f9252m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = i10 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i10 >= 0) {
                paddingLeft = Math.min(i10, paddingLeft);
            }
            int i12 = layoutParams.height;
            int i13 = i12 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i12 >= 0) {
                iMin = Math.min(i12, iMin);
            }
            this.f9252m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i11), View.MeasureSpec.makeMeasureSpec(iMin, i13));
        }
        if (this.f9246e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            int measuredHeight = getChildAt(i15).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i14) {
                i14 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i14);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f9248g = false;
        }
        if (!this.f9248g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f9248g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f9248g = false;
        }
        return true;
    }

    public void setContentHeight(int i7) {
        this.f9246e = i7;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f9252m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f9252m = view;
        if (view != null && (linearLayout = this.f9253n) != null) {
            removeView(linearLayout);
            this.f9253n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f9250i = charSequence;
        d();
        AbstractC0561e0.q(this, charSequence);
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.f9258s) {
            requestLayout();
        }
        this.f9258s = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
