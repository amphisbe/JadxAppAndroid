package com.google.android.material.appbar;

import M.AbstractC0561e0;
import M.S;
import R5.k;
import Yb.l;
import Z5.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import m.MenuC3888m;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f20062c0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f20063U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f20064V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f20065W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ImageView.ScaleType f20066a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Boolean f20067b0;

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray typedArrayG = k.g(context2, attributeSet, C5.a.f948y, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayG.hasValue(2)) {
            setNavigationIconTint(typedArrayG.getColor(2, -1));
        }
        this.f20064V = typedArrayG.getBoolean(4, false);
        this.f20065W = typedArrayG.getBoolean(3, false);
        int i7 = typedArrayG.getInt(1, -1);
        if (i7 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f20062c0;
            if (i7 < scaleTypeArr.length) {
                this.f20066a0 = scaleTypeArr[i7];
            }
        }
        if (typedArrayG.hasValue(0)) {
            this.f20067b0 = Boolean.valueOf(typedArrayG.getBoolean(0, false));
        }
        typedArrayG.recycle();
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : AbstractC4550a.m(background);
        if (colorStateListValueOf != null) {
            g gVar = new g();
            gVar.k(colorStateListValueOf);
            gVar.i(context2);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            gVar.j(S.i(this));
            setBackground(gVar);
        }
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.f20066a0;
    }

    @Nullable
    public Integer getNavigationIconTint() {
        return this.f20063U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void n(int i7) {
        Menu menu = getMenu();
        boolean z3 = menu instanceof MenuC3888m;
        if (z3) {
            ((MenuC3888m) menu).w();
        }
        super.n(i7);
        if (z3) {
            ((MenuC3888m) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            l.a0(this, (g) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z3, i7, i9, i10, i11);
        int i12 = 0;
        ImageView imageView2 = null;
        if (this.f20064V || this.f20065W) {
            ArrayList arrayListE = k.e(this, getTitle());
            boolean zIsEmpty = arrayListE.isEmpty();
            R5.l lVar = k.f7045c;
            TextView textView = zIsEmpty ? null : (TextView) Collections.min(arrayListE, lVar);
            ArrayList arrayListE2 = k.e(this, getSubtitle());
            TextView textView2 = arrayListE2.isEmpty() ? null : (TextView) Collections.max(arrayListE2, lVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i13 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt = getChildAt(i14);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i13 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i13 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f20064V && textView != null) {
                    y(textView, pair);
                }
                if (this.f20065W && textView2 != null) {
                    y(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i12 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i12);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i12++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f20067b0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f20066a0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).j(f5);
        }
    }

    public void setLogoAdjustViewBounds(boolean z3) {
        Boolean bool = this.f20067b0;
        if (bool == null || bool.booleanValue() != z3) {
            this.f20067b0 = Boolean.valueOf(z3);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f20066a0 != scaleType) {
            this.f20066a0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null && this.f20063U != null) {
            drawable = drawable.mutate();
            F.a.g(drawable, this.f20063U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i7) {
        this.f20063U = Integer.valueOf(i7);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z3) {
        if (this.f20065W != z3) {
            this.f20065W = z3;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z3) {
        if (this.f20064V != z3) {
            this.f20064V = z3;
            requestLayout();
        }
    }

    public final void y(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i7 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i9 = measuredWidth2 + i7;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i7, 0), Math.max(i9 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i7 += iMax;
            i9 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i9 - i7, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i7, textView.getTop(), i9, textView.getBottom());
    }
}
