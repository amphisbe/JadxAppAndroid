package c6;

import M.AbstractC0561e0;
import M.D;
import M.U;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import n.o1;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f12160l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f12161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f12162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f12163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f12164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F5.a f12165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f12166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f12167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f12168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f12169i;
    public int j;
    public final /* synthetic */ TabLayout k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TabLayout tabLayout, Context context) {
        super(context);
        this.k = tabLayout;
        this.j = 2;
        e(context);
        int i7 = tabLayout.f20347e;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setPaddingRelative(i7, tabLayout.f20348f, tabLayout.f20349g, tabLayout.f20350h);
        setGravity(17);
        setOrientation(!tabLayout.f20325C ? 1 : 0);
        setClickable(true);
        U.d(this, D.b(getContext(), 1002));
    }

    @Nullable
    private F5.a getBadge() {
        return this.f12165e;
    }

    @NonNull
    private F5.a getOrCreateBadge() {
        if (this.f12165e == null) {
            this.f12165e = new F5.a(getContext());
        }
        b();
        F5.a aVar = this.f12165e;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a() {
        if (this.f12165e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f12164d;
            if (view != null) {
                F5.a aVar = this.f12165e;
                if (aVar != null) {
                    if (aVar.c() != null) {
                        aVar.c().setForeground(null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f12164d = null;
            }
        }
    }

    public final void b() {
        if (this.f12165e != null) {
            if (this.f12166f != null) {
                a();
                return;
            }
            TextView textView = this.f12162b;
            if (textView == null || this.f12161a == null) {
                a();
                return;
            }
            if (this.f12164d == textView) {
                c(textView);
                return;
            }
            a();
            TextView textView2 = this.f12162b;
            if (this.f12165e == null || textView2 == null) {
                return;
            }
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            F5.a aVar = this.f12165e;
            Rect rect = new Rect();
            textView2.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.h(textView2, null);
            if (aVar.c() != null) {
                aVar.c().setForeground(aVar);
            } else {
                textView2.getOverlay().add(aVar);
            }
            this.f12164d = textView2;
        }
    }

    public final void c(View view) {
        F5.a aVar = this.f12165e;
        if (aVar == null || view != this.f12164d) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.h(view, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r3 = this;
            r3.f()
            c6.g r0 = r3.f12161a
            if (r0 == 0) goto L20
            com.google.android.material.tabs.TabLayout r1 = r0.f12152d
            if (r1 == 0) goto L18
            int r1 = r1.getSelectedTabPosition()
            r2 = -1
            if (r1 == r2) goto L20
            int r0 = r0.f12150b
            if (r1 != r0) goto L20
            r0 = 1
            goto L21
        L18:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Tab not attached to a TabLayout"
            r0.<init>(r1)
            throw r0
        L20:
            r0 = 0
        L21:
            r3.setSelected(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c6.j.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f12169i;
        if ((drawable == null || !drawable.isStateful()) ? false : this.f12169i.setState(drawableState)) {
            invalidate();
            this.k.invalidate();
        }
    }

    public final void e(Context context) {
        TabLayout tabLayout = this.k;
        int i7 = tabLayout.f20359s;
        if (i7 != 0) {
            Drawable drawableO = AbstractC4550a.o(context, i7);
            this.f12169i = drawableO;
            if (drawableO != null && drawableO.isStateful()) {
                this.f12169i.setState(getDrawableState());
            }
        } else {
            this.f12169i = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (tabLayout.f20354n != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = tabLayout.f20354n;
            int[] iArr = X5.a.f8317d;
            int iA = X5.a.a(colorStateList, X5.a.f8316c);
            int[] iArr2 = X5.a.f8315b;
            ColorStateList colorStateList2 = new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{iA, X5.a.a(colorStateList, iArr2), X5.a.a(colorStateList, X5.a.f8314a)});
            boolean z3 = tabLayout.f20329G;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z3) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateList2, gradientDrawable3, z3 ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void f() {
        int i7;
        ViewParent parent;
        g gVar = this.f12161a;
        View view = gVar != null ? gVar.f12151c : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f12166f;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f12166f);
                }
                addView(view);
            }
            this.f12166f = view;
            TextView textView = this.f12162b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f12163c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f12163c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f12167g = textView2;
            if (textView2 != null) {
                this.j = textView2.getMaxLines();
            }
            this.f12168h = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.f12166f;
            if (view3 != null) {
                removeView(view3);
                this.f12166f = null;
            }
            this.f12167g = null;
            this.f12168h = null;
        }
        if (this.f12166f == null) {
            if (this.f12163c == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.formal.shortsky.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.f12163c = imageView2;
                addView(imageView2, 0);
            }
            if (this.f12162b == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.formal.shortsky.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.f12162b = textView3;
                addView(textView3);
                this.j = this.f12162b.getMaxLines();
            }
            TextView textView4 = this.f12162b;
            TabLayout tabLayout = this.k;
            textView4.setTextAppearance(tabLayout.f20351i);
            if (!isSelected() || (i7 = tabLayout.k) == -1) {
                this.f12162b.setTextAppearance(tabLayout.j);
            } else {
                this.f12162b.setTextAppearance(i7);
            }
            ColorStateList colorStateList = tabLayout.f20352l;
            if (colorStateList != null) {
                this.f12162b.setTextColor(colorStateList);
            }
            g(this.f12162b, this.f12163c, true);
            b();
            ImageView imageView3 = this.f12163c;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new i(this, imageView3));
            }
            TextView textView5 = this.f12162b;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new i(this, textView5));
            }
        } else {
            TextView textView6 = this.f12167g;
            if (textView6 != null || this.f12168h != null) {
                g(textView6, this.f12168h, false);
            }
        }
        if (gVar == null || TextUtils.isEmpty(null)) {
            return;
        }
        setContentDescription(null);
    }

    public final void g(TextView textView, ImageView imageView, boolean z3) {
        boolean z7;
        g gVar = this.f12161a;
        CharSequence charSequence = gVar != null ? gVar.f12149a : null;
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                z7 = false;
            } else {
                this.f12161a.getClass();
                z7 = true;
            }
            textView.setText(!zIsEmpty ? charSequence : null);
            textView.setVisibility(z7 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
        } else {
            z7 = false;
        }
        if (z3 && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iD = (z7 && imageView.getVisibility() == 0) ? (int) R5.k.d(getContext(), 8) : 0;
            if (this.k.f20325C) {
                if (iD != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iD);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iD != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iD;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        o1.a(this, zIsEmpty ? null : charSequence);
    }

    public int getContentHeight() {
        View[] viewArr = {this.f12162b, this.f12163c, this.f12166f};
        int iMax = 0;
        int iMin = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < 3; i7++) {
            View view = viewArr[i7];
            if (view != null && view.getVisibility() == 0) {
                iMin = z3 ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z3 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z3 = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f12162b, this.f12163c, this.f12166f};
        int iMax = 0;
        int iMin = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < 3; i7++) {
            View view = viewArr[i7];
            if (view != null && view.getVisibility() == 0) {
                iMin = z3 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z3 ? Math.max(iMax, view.getRight()) : view.getRight();
                z3 = true;
            }
        }
        return iMax - iMin;
    }

    @Nullable
    public g getTab() {
        return this.f12161a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r8) {
        /*
            r7 = this;
            super.onInitializeAccessibilityNodeInfo(r8)
            F5.a r0 = r7.f12165e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L81
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L81
            F5.a r0 = r7.f12165e
            boolean r3 = r0.isVisible()
            r4 = 0
            if (r3 != 0) goto L1a
            goto L7e
        L1a:
            F5.c r3 = r0.f2964e
            F5.b r3 = r3.f3000b
            java.lang.String r5 = r3.j
            if (r5 == 0) goto L24
            r6 = r2
            goto L25
        L24:
            r6 = r1
        L25:
            if (r6 == 0) goto L2f
            java.lang.String r0 = r3.f2987o
            if (r0 == 0) goto L2d
            r4 = r0
            goto L7e
        L2d:
            r4 = r5
            goto L7e
        L2f:
            boolean r5 = r0.f()
            if (r5 == 0) goto L7c
            int r5 = r3.f2989q
            if (r5 == 0) goto L7e
            java.lang.ref.WeakReference r5 = r0.f2960a
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            if (r5 != 0) goto L44
            goto L7e
        L44:
            int r4 = r0.f2967h
            r6 = -2
            if (r4 == r6) goto L61
            int r4 = r0.d()
            int r6 = r0.f2967h
            if (r4 > r6) goto L52
            goto L61
        L52:
            int r0 = r3.f2990r
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = r5.getString(r0, r3)
            goto L7e
        L61:
            android.content.res.Resources r4 = r5.getResources()
            int r3 = r3.f2989q
            int r5 = r0.d()
            int r0 = r0.d()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = r4.getQuantityString(r3, r5, r0)
            goto L7e
        L7c:
            java.lang.CharSequence r4 = r3.f2988p
        L7e:
            r8.setContentDescription(r4)
        L81:
            c6.g r0 = r7.f12161a
            int r0 = r0.f12150b
            boolean r3 = r7.isSelected()
            N.h r0 = N.h.a(r1, r2, r0, r2, r3)
            android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r0 = r0.f5842a
            r8.setCollectionItemInfo(r0)
            boolean r0 = r7.isSelected()
            if (r0 == 0) goto La4
            r8.setClickable(r1)
            N.d r0 = N.d.f5832e
            java.lang.Object r0 = r0.f5838a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r0
            r8.removeAction(r0)
        La4:
            android.content.res.Resources r0 = r7.getResources()
            r1 = 2131886342(0x7f120106, float:1.940726E38)
            java.lang.String r0 = r0.getString(r1)
            android.os.Bundle r8 = r8.getExtras()
            java.lang.String r1 = "AccessibilityNodeInfo.roleDescription"
            r8.putCharSequence(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c6.j.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        TabLayout tabLayout = this.k;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i7 = View.MeasureSpec.makeMeasureSpec(tabLayout.f20360t, Integer.MIN_VALUE);
        }
        super.onMeasure(i7, i9);
        if (this.f12162b != null) {
            float f5 = tabLayout.f20357q;
            int i10 = this.j;
            ImageView imageView = this.f12163c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f12162b;
                if (textView != null && textView.getLineCount() > 1) {
                    f5 = tabLayout.f20358r;
                }
            } else {
                i10 = 1;
            }
            float textSize = this.f12162b.getTextSize();
            int lineCount = this.f12162b.getLineCount();
            int maxLines = this.f12162b.getMaxLines();
            if (f5 != textSize || (maxLines >= 0 && i10 != maxLines)) {
                if (tabLayout.f20324B == 1 && f5 > textSize && lineCount == 1) {
                    Layout layout = this.f12162b.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f5 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.f12162b.setTextSize(0, f5);
                this.f12162b.setMaxLines(i10);
                super.onMeasure(i7, i9);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f12161a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        g gVar = this.f12161a;
        TabLayout tabLayout = gVar.f12152d;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.f(gVar, true);
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z3) {
        isSelected();
        super.setSelected(z3);
        TextView textView = this.f12162b;
        if (textView != null) {
            textView.setSelected(z3);
        }
        ImageView imageView = this.f12163c;
        if (imageView != null) {
            imageView.setSelected(z3);
        }
        View view = this.f12166f;
        if (view != null) {
            view.setSelected(z3);
        }
    }

    public void setTab(@Nullable g gVar) {
        if (gVar != this.f12161a) {
            this.f12161a = gVar;
            d();
        }
    }
}
