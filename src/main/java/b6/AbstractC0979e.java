package b6;

import I5.j;
import M.AbstractC0561e0;
import M.P;
import M.S;
import Z5.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import java.util.WeakHashMap;
import u0.C4480a;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: b6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0979e extends FrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final j f11751l = new j(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f11752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f11753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f11759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f11760i;
    public Rect j;
    public boolean k;

    public AbstractC0979e(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(AbstractC3470a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C5.a.f921D);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            S.s(this, dimensionPixelSize);
        }
        this.f11754c = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f11753b = k.b(context2, attributeSet, 0, 0).a();
        }
        this.f11755d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AbstractC4550a.l(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(R5.k.h(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f11756e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f11757f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f11758g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f11751l);
        setFocusable(true);
        if (getBackground() == null) {
            int iT = com.facebook.appevents.g.t(getBackgroundOverlayColorAlpha(), com.facebook.appevents.g.p(R.attr.colorSurface, this), com.facebook.appevents.g.p(R.attr.colorOnSurface, this));
            k kVar = this.f11753b;
            if (kVar != null) {
                C4480a c4480a = f.f11761u;
                Z5.g gVar = new Z5.g(kVar);
                gVar.k(ColorStateList.valueOf(iT));
                drawable = gVar;
            } else {
                Resources resources = getResources();
                C4480a c4480a2 = f.f11761u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iT);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f11759h;
            if (colorStateList != null) {
                F.a.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(f fVar) {
        this.f11752a = fVar;
    }

    public float getActionTextColorAlpha() {
        return this.f11756e;
    }

    public int getAnimationMode() {
        return this.f11754c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f11755d;
    }

    public int getMaxInlineActionWidth() {
        return this.f11758g;
    }

    public int getMaxWidth() {
        return this.f11757f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        super.onAttachedToWindow();
        f fVar = this.f11752a;
        if (fVar != null && Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = fVar.f11775i.getRootWindowInsets()) != null) {
            fVar.f11780p = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
            fVar.e();
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        P.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z3;
        super.onDetachedFromWindow();
        f fVar = this.f11752a;
        if (fVar != null) {
            Y1.h hVarV = Y1.h.v();
            C0978d c0978d = fVar.f11784t;
            synchronized (hVarV.f8618b) {
                z3 = true;
                if (!hVarV.x(c0978d)) {
                    i iVar = (i) hVarV.f8621e;
                    if (!(iVar != null && iVar.f11791a.get() == c0978d)) {
                        z3 = false;
                    }
                }
            }
            if (z3) {
                f.f11764x.post(new RunnableC0977c(fVar, 1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        f fVar = this.f11752a;
        if (fVar == null || !fVar.f11782r) {
            return;
        }
        fVar.d();
        fVar.f11782r = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int i10 = this.f11757f;
        if (i10 <= 0 || getMeasuredWidth() <= i10) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
    }

    public void setAnimationMode(int i7) {
        this.f11754c = i7;
    }

    @Override // android.view.View
    public void setBackground(@Nullable Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        if (drawable != null && this.f11759h != null) {
            drawable = drawable.mutate();
            F.a.h(drawable, this.f11759h);
            F.a.i(drawable, this.f11760i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.f11759h = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            F.a.h(drawableMutate, colorStateList);
            F.a.i(drawableMutate, this.f11760i);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.f11760i = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            F.a.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        f fVar = this.f11752a;
        if (fVar != null) {
            C4480a c4480a = f.f11761u;
            fVar.e();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f11751l);
        super.setOnClickListener(onClickListener);
    }
}
