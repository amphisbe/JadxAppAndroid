package L5;

import D.i;
import D.o;
import L1.d;
import L1.e;
import L1.f;
import R5.k;
import U5.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.g;
import com.formal.shortsky.R;
import f6.AbstractC3470a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k6.AbstractC3777b;
import n.C3982p;
import w1.AbstractC4549a;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends C3982p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f5318u = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f5319v = {R.attr.state_error};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[][] f5320w = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f5321x = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f5322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f5323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f5324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f5328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f5329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f5330i;
    public boolean j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f5331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f5332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f5334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f5336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f5337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f5338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f5339t;

    public b(Context context, AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f5322a = new LinkedHashSet();
        this.f5323b = new LinkedHashSet();
        Context context2 = getContext();
        f fVar = new f(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = o.f1132a;
        Drawable drawableA = i.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        fVar.f2369b = drawableA;
        drawableA.setCallback(fVar.f5250g);
        new e(((Drawable) fVar.f2369b).getConstantState(), 0);
        this.f5338s = fVar;
        this.f5339t = new c(2, this);
        Context context3 = getContext();
        this.f5329h = S.c.a(this);
        this.k = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = C5.a.f943t;
        k.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        k.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        a2.f fVar2 = new a2.f(context3, typedArrayObtainStyledAttributes);
        this.f5330i = fVar2.s(2);
        if (this.f5329h != null && AbstractC3777b.w(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == f5321x && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f5329h = AbstractC4550a.o(context3, R.drawable.mtrl_checkbox_button);
                this.j = true;
                if (this.f5330i == null) {
                    this.f5330i = AbstractC4550a.o(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f5331l = AbstractC4550a.k(context3, fVar2, 3);
        this.f5332m = k.h(typedArrayObtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f5325d = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f5326e = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f5327f = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f5328g = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        fVar2.B();
        a();
    }

    @NonNull
    private String getButtonStateDescription() {
        int i7 = this.f5333n;
        return i7 == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i7 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f5324c == null) {
            int iP = g.p(R.attr.colorControlActivated, this);
            int iP2 = g.p(R.attr.colorError, this);
            int iP3 = g.p(R.attr.colorSurface, this);
            int iP4 = g.p(R.attr.colorOnSurface, this);
            this.f5324c = new ColorStateList(f5320w, new int[]{g.t(1.0f, iP3, iP2), g.t(1.0f, iP3, iP), g.t(0.54f, iP3, iP4), g.t(0.38f, iP3, iP4), g.t(0.38f, iP3, iP4)});
        }
        return this.f5324c;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.k;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        G5.a aVar;
        Drawable drawableMutate = this.f5329h;
        ColorStateList colorStateList3 = this.k;
        PorterDuff.Mode modeB = S.b.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                F.a.i(drawableMutate, modeB);
            }
        }
        this.f5329h = drawableMutate;
        Drawable drawableMutate2 = this.f5330i;
        ColorStateList colorStateList4 = this.f5331l;
        PorterDuff.Mode mode = this.f5332m;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                F.a.i(drawableMutate2, mode);
            }
        }
        this.f5330i = drawableMutate2;
        if (this.j) {
            f fVar = this.f5338s;
            if (fVar != null) {
                Drawable drawable = (Drawable) fVar.f2369b;
                c cVar = this.f5339t;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (cVar.f7775a == null) {
                        cVar.f7775a = new L1.b(cVar);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(cVar.f7775a);
                }
                ArrayList arrayList = fVar.f5249f;
                d dVar = fVar.f5246c;
                if (arrayList != null && cVar != null) {
                    arrayList.remove(cVar);
                    if (fVar.f5249f.size() == 0 && (aVar = fVar.f5248e) != null) {
                        dVar.f5241b.removeListener(aVar);
                        fVar.f5248e = null;
                    }
                }
                Drawable drawable2 = (Drawable) fVar.f2369b;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (cVar.f7775a == null) {
                        cVar.f7775a = new L1.b(cVar);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(cVar.f7775a);
                } else if (cVar != null) {
                    if (fVar.f5249f == null) {
                        fVar.f5249f = new ArrayList();
                    }
                    if (!fVar.f5249f.contains(cVar)) {
                        fVar.f5249f.add(cVar);
                        if (fVar.f5248e == null) {
                            fVar.f5248e = new G5.a(fVar, 5);
                        }
                        dVar.f5241b.addListener(fVar.f5248e);
                    }
                }
            }
            Drawable drawable3 = this.f5329h;
            if ((drawable3 instanceof AnimatedStateListDrawable) && fVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, fVar, false);
                ((AnimatedStateListDrawable) this.f5329h).addTransition(R.id.indeterminate, R.id.unchecked, fVar, false);
            }
        }
        Drawable drawable4 = this.f5329h;
        if (drawable4 != null && (colorStateList2 = this.k) != null) {
            F.a.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f5330i;
        if (drawable5 != null && (colorStateList = this.f5331l) != null) {
            F.a.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.f5329h;
        Drawable drawable7 = this.f5330i;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f5 = intrinsicWidth / intrinsicHeight;
                if (f5 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f5);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f5 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public Drawable getButtonDrawable() {
        return this.f5329h;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f5330i;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f5331l;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f5332m;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public ColorStateList getButtonTintList() {
        return this.k;
    }

    public int getCheckedState() {
        return this.f5333n;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.f5328g;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f5333n == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5325d && this.k == null && this.f5331l == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5318u);
        }
        if (this.f5327f) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5319v);
        }
        int i9 = 0;
        while (true) {
            if (i9 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i10 = iArrOnCreateDrawableState[i9];
            if (i10 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i10 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i9] = 16842912;
                break;
            }
            i9++;
        }
        this.f5334o = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f5326e || !TextUtils.isEmpty(getText()) || (drawableA = S.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (k.f(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            F.a.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f5327f) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f5328g));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setCheckedState(aVar.f5317a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f5317a = getCheckedState();
        return aVar;
    }

    @Override // n.C3982p, android.widget.CompoundButton
    public void setButtonDrawable(int i7) {
        setButtonDrawable(AbstractC4550a.o(getContext(), i7));
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f5330i = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i7) {
        setButtonIconDrawable(AbstractC4550a.o(getContext(), i7));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f5331l == colorStateList) {
            return;
        }
        this.f5331l = colorStateList;
        a();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f5332m == mode) {
            return;
        }
        this.f5332m = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.k == colorStateList) {
            return;
        }
        this.k = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z3) {
        this.f5326e = z3;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        setCheckedState(z3 ? 1 : 0);
    }

    public void setCheckedState(int i7) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f5333n != i7) {
            this.f5333n = i7;
            super.setChecked(i7 == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.f5336q == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f5335p) {
                return;
            }
            this.f5335p = true;
            LinkedHashSet linkedHashSet = this.f5323b;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw com.mbridge.msdk.video.bt.component.e.e(it);
                }
            }
            if (this.f5333n != 2 && (onCheckedChangeListener = this.f5337r) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f5335p = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z3) {
        super.setEnabled(z3);
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.f5328g = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i7) {
        setErrorAccessibilityLabel(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setErrorShown(boolean z3) {
        if (this.f5327f == z3) {
            return;
        }
        this.f5327f = z3;
        refreshDrawableState();
        Iterator it = this.f5322a.iterator();
        if (it.hasNext()) {
            AbstractC4549a.o(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f5337r = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f5336q = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.f5325d = z3;
        if (z3) {
            S.b.c(this, getMaterialThemeColorsTintList());
        } else {
            S.b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // n.C3982p, android.widget.CompoundButton
    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f5329h = drawable;
        this.j = false;
        a();
    }
}
