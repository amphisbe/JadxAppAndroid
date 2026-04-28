package com.google.android.material.chip;

import C.h;
import C5.a;
import D2.F;
import F.g;
import M.AbstractC0561e0;
import M.S;
import M5.b;
import M5.c;
import M5.d;
import M5.e;
import R5.i;
import R5.k;
import Yb.l;
import Z5.v;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f6.AbstractC3470a;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import n.C3982p;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public class Chip extends C3982p implements d, v, Checkable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Rect f20175s = new Rect();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f20176t = {R.attr.state_selected};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f20177u = {R.attr.state_checkable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f20178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InsetDrawable f20179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RippleDrawable f20180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View.OnClickListener f20181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f20182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20186i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f20188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f20189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f20190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f20191p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f20192q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f20193r;

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(AbstractC3470a.a(context, attributeSet, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.formal.shortsky.R.attr.chipStyle);
        this.f20191p = new Rect();
        this.f20192q = new RectF();
        this.f20193r = new b(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        e eVar = new e(context2, attributeSet);
        int[] iArr = a.f932g;
        TypedArray typedArrayG = k.g(eVar.f5737f0, attributeSet, iArr, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        eVar.f5712F0 = typedArrayG.hasValue(37);
        Context context3 = eVar.f5737f0;
        ColorStateList colorStateListL = AbstractC4550a.l(context3, typedArrayG, 24);
        if (eVar.f5755y != colorStateListL) {
            eVar.f5755y = colorStateListL;
            eVar.onStateChange(eVar.getState());
        }
        ColorStateList colorStateListL2 = AbstractC4550a.l(context3, typedArrayG, 11);
        if (eVar.f5757z != colorStateListL2) {
            eVar.f5757z = colorStateListL2;
            eVar.onStateChange(eVar.getState());
        }
        float dimension = typedArrayG.getDimension(19, 0.0f);
        if (eVar.f5701A != dimension) {
            eVar.f5701A = dimension;
            eVar.invalidateSelf();
            eVar.v();
        }
        if (typedArrayG.hasValue(12)) {
            eVar.B(typedArrayG.getDimension(12, 0.0f));
        }
        eVar.G(AbstractC4550a.l(context3, typedArrayG, 22));
        eVar.H(typedArrayG.getDimension(23, 0.0f));
        eVar.Q(AbstractC4550a.l(context3, typedArrayG, 36));
        String text = typedArrayG.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(eVar.f5711F, text);
        i iVar = eVar.l0;
        if (!zEquals) {
            eVar.f5711F = text;
            iVar.f7040e = true;
            eVar.invalidateSelf();
            eVar.v();
        }
        W5.d dVar = (!typedArrayG.hasValue(0) || (resourceId3 = typedArrayG.getResourceId(0, 0)) == 0) ? null : new W5.d(context3, resourceId3);
        dVar.k = typedArrayG.getDimension(1, dVar.k);
        iVar.b(dVar, context3);
        int i7 = typedArrayG.getInt(3, 0);
        if (i7 == 1) {
            eVar.f5706C0 = TextUtils.TruncateAt.START;
        } else if (i7 == 2) {
            eVar.f5706C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i7 == 3) {
            eVar.f5706C0 = TextUtils.TruncateAt.END;
        }
        eVar.F(typedArrayG.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            eVar.F(typedArrayG.getBoolean(15, false));
        }
        eVar.C(AbstractC4550a.p(context3, typedArrayG, 14));
        if (typedArrayG.hasValue(17)) {
            eVar.E(AbstractC4550a.l(context3, typedArrayG, 17));
        }
        eVar.D(typedArrayG.getDimension(16, -1.0f));
        eVar.N(typedArrayG.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            eVar.N(typedArrayG.getBoolean(26, false));
        }
        eVar.I(AbstractC4550a.p(context3, typedArrayG, 25));
        eVar.M(AbstractC4550a.l(context3, typedArrayG, 30));
        eVar.K(typedArrayG.getDimension(28, 0.0f));
        eVar.x(typedArrayG.getBoolean(6, false));
        eVar.A(typedArrayG.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            eVar.A(typedArrayG.getBoolean(8, false));
        }
        eVar.y(AbstractC4550a.p(context3, typedArrayG, 7));
        if (typedArrayG.hasValue(9)) {
            eVar.z(AbstractC4550a.l(context3, typedArrayG, 9));
        }
        eVar.f5727V = (!typedArrayG.hasValue(39) || (resourceId2 = typedArrayG.getResourceId(39, 0)) == 0) ? null : D5.c.a(context3, resourceId2);
        eVar.f5728W = (!typedArrayG.hasValue(33) || (resourceId = typedArrayG.getResourceId(33, 0)) == 0) ? null : D5.c.a(context3, resourceId);
        float dimension2 = typedArrayG.getDimension(21, 0.0f);
        if (eVar.f5729X != dimension2) {
            eVar.f5729X = dimension2;
            eVar.invalidateSelf();
            eVar.v();
        }
        eVar.P(typedArrayG.getDimension(35, 0.0f));
        eVar.O(typedArrayG.getDimension(34, 0.0f));
        float dimension3 = typedArrayG.getDimension(41, 0.0f);
        if (eVar.f5732a0 != dimension3) {
            eVar.f5732a0 = dimension3;
            eVar.invalidateSelf();
            eVar.v();
        }
        float dimension4 = typedArrayG.getDimension(40, 0.0f);
        if (eVar.f5733b0 != dimension4) {
            eVar.f5733b0 = dimension4;
            eVar.invalidateSelf();
            eVar.v();
        }
        eVar.L(typedArrayG.getDimension(29, 0.0f));
        eVar.J(typedArrayG.getDimension(27, 0.0f));
        float dimension5 = typedArrayG.getDimension(13, 0.0f);
        if (eVar.f5736e0 != dimension5) {
            eVar.f5736e0 = dimension5;
            eVar.invalidateSelf();
            eVar.v();
        }
        eVar.f5710E0 = typedArrayG.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayG.recycle();
        k.a(context2, attributeSet, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action);
        this.j = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f20187l = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(k.d(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(eVar);
        eVar.j(S.i(this));
        k.a(context2, attributeSet, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.formal.shortsky.R.attr.chipStyle, com.formal.shortsky.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f20189n = new c(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new B9.a(1, this));
        }
        setChecked(this.f20183f);
        setText(eVar.f5711F);
        setEllipsize(eVar.f5706C0);
        h();
        if (!this.f20178a.f5708D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.j) {
            setMinHeight(this.f20187l);
        }
        this.k = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: M5.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f5695a.f20182e;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z3);
                }
            }
        });
    }

    @NonNull
    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f20192q;
        rectF.setEmpty();
        if (c() && this.f20181d != null) {
            e eVar = this.f20178a;
            Rect bounds = eVar.getBounds();
            rectF.setEmpty();
            if (eVar.T()) {
                float f5 = eVar.f5736e0 + eVar.f5735d0 + eVar.f5721P + eVar.f5734c0 + eVar.f5733b0;
                if (F.b.a(eVar) == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f5;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f5;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i7 = (int) closeIconTouchBounds.left;
        int i9 = (int) closeIconTouchBounds.top;
        int i10 = (int) closeIconTouchBounds.right;
        int i11 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f20191p;
        rect.set(i7, i9, i10, i11);
        return rect;
    }

    @Nullable
    private W5.d getTextAppearance() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.l0.f7042g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z3) {
        if (this.f20185h != z3) {
            this.f20185h = z3;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z3) {
        if (this.f20184g != z3) {
            this.f20184g = z3;
            refreshDrawableState();
        }
    }

    public final void b(int i7) {
        this.f20187l = i7;
        if (!this.j) {
            InsetDrawable insetDrawable = this.f20179b;
            if (insetDrawable == null) {
                int[] iArr = X5.a.f8314a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f20179b = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = X5.a.f8314a;
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i7 - ((int) this.f20178a.f5701A));
        int iMax2 = Math.max(0, i7 - this.f20178a.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f20179b;
            if (insetDrawable2 == null) {
                int[] iArr3 = X5.a.f8314a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f20179b = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = X5.a.f8314a;
                    f();
                    return;
                }
                return;
            }
        }
        int i9 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i10 = iMax > 0 ? iMax / 2 : 0;
        if (this.f20179b != null) {
            Rect rect = new Rect();
            this.f20179b.getPadding(rect);
            if (rect.top == i10 && rect.bottom == i10 && rect.left == i9 && rect.right == i9) {
                int[] iArr5 = X5.a.f8314a;
                f();
                return;
            }
        }
        if (getMinHeight() != i7) {
            setMinHeight(i7);
        }
        if (getMinWidth() != i7) {
            setMinWidth(i7);
        }
        this.f20179b = new InsetDrawable((Drawable) this.f20178a, i9, i10, i9, i10);
        int[] iArr6 = X5.a.f8314a;
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0011 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c() {
        /*
            r2 = this;
            M5.e r0 = r2.f20178a
            if (r0 == 0) goto L13
            android.graphics.drawable.Drawable r0 = r0.f5718M
            if (r0 == 0) goto Le
            boolean r1 = r0 instanceof F.g
            if (r1 == 0) goto Lf
            F.g r0 = (F.g) r0
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.c():boolean");
    }

    public final boolean d() {
        e eVar = this.f20178a;
        return eVar != null && eVar.f5723R;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i7;
        if (!this.f20190o) {
            return super.dispatchHoverEvent(motionEvent);
        }
        c cVar = this.f20189n;
        AccessibilityManager accessibilityManager = cVar.f31999e;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x3 = motionEvent.getX();
                float y10 = motionEvent.getY();
                Chip chip = cVar.f5698n;
                int i9 = (chip.c() && chip.getCloseIconTouchBounds().contains(x3, y10)) ? 1 : 0;
                int i10 = cVar.j;
                if (i10 != i9) {
                    cVar.j = i9;
                    cVar.h(i9, 128);
                    cVar.h(i10, 256);
                }
                if (i9 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i7 = cVar.j) != Integer.MIN_VALUE) {
                if (i7 == Integer.MIN_VALUE) {
                    return true;
                }
                cVar.j = Integer.MIN_VALUE;
                cVar.h(i7, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.f20190o
            if (r0 != 0) goto L9
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        L9:
            M5.c r0 = r9.f20189n
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r3) goto L9f
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L89
            r5 = 66
            if (r1 == r5) goto L58
            switch(r1) {
                case 19: goto L2a;
                case 20: goto L2a;
                case 21: goto L2a;
                case 22: goto L2a;
                case 23: goto L58;
                default: goto L28;
            }
        L28:
            goto L9f
        L2a:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L9f
            r7 = 19
            if (r1 == r7) goto L42
            r7 = 21
            if (r1 == r7) goto L3f
            r7 = 22
            if (r1 == r7) goto L44
            r5 = 130(0x82, float:1.82E-43)
            goto L44
        L3f:
            r5 = 17
            goto L44
        L42:
            r5 = 33
        L44:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r2
        L4a:
            if (r2 >= r1) goto L56
            boolean r8 = r0.d(r5, r6)
            if (r8 == 0) goto L56
            int r2 = r2 + 1
            r7 = r3
            goto L4a
        L56:
            r2 = r7
            goto L9f
        L58:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L9f
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L9f
            int r1 = r0.f32003i
            if (r1 == r4) goto L87
            com.google.android.material.chip.Chip r5 = r0.f5698n
            if (r1 != 0) goto L71
            boolean r2 = r5.performClick()
            goto L87
        L71:
            if (r1 != r3) goto L87
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r1 = r5.f20181d
            if (r1 == 0) goto L7e
            r1.onClick(r5)
            r2 = r3
        L7e:
            boolean r1 = r5.f20190o
            if (r1 == 0) goto L87
            M5.c r1 = r5.f20189n
            r1.h(r3, r3)
        L87:
            r2 = r3
            goto L9f
        L89:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L95
            r1 = 2
            boolean r2 = r0.d(r1, r6)
            goto L9f
        L95:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L9f
            boolean r2 = r0.d(r3, r6)
        L9f:
            if (r2 == 0) goto La6
            int r0 = r0.f32003i
            if (r0 == r4) goto La6
            return r3
        La6:
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // n.C3982p, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i7;
        super.drawableStateChanged();
        e eVar = this.f20178a;
        boolean zW = false;
        if (eVar != null && e.u(eVar.f5718M)) {
            e eVar2 = this.f20178a;
            ?? IsEnabled = isEnabled();
            int i9 = IsEnabled;
            if (this.f20186i) {
                i9 = IsEnabled + 1;
            }
            int i10 = i9;
            if (this.f20185h) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (this.f20184g) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (isChecked()) {
                i12 = i11 + 1;
            }
            int[] iArr = new int[i12];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if (this.f20186i) {
                iArr[i7] = 16842908;
                i7++;
            }
            if (this.f20185h) {
                iArr[i7] = 16843623;
                i7++;
            }
            if (this.f20184g) {
                iArr[i7] = 16842919;
                i7++;
            }
            if (isChecked()) {
                iArr[i7] = 16842913;
            }
            if (!Arrays.equals(eVar2.f5758z0, iArr)) {
                eVar2.f5758z0 = iArr;
                if (eVar2.T()) {
                    zW = eVar2.w(eVar2.getState(), iArr);
                }
            }
        }
        if (zW) {
            invalidate();
        }
    }

    public final void e() {
        e eVar;
        if (!c() || (eVar = this.f20178a) == null || !eVar.f5717L || this.f20181d == null) {
            AbstractC0561e0.p(this, null);
            this.f20190o = false;
        } else {
            AbstractC0561e0.p(this, this.f20189n);
            this.f20190o = true;
        }
    }

    public final void f() {
        this.f20180c = new RippleDrawable(X5.a.b(this.f20178a.f5709E), getBackgroundDrawable(), null);
        this.f20178a.getClass();
        RippleDrawable rippleDrawable = this.f20180c;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        e eVar;
        if (TextUtils.isEmpty(getText()) || (eVar = this.f20178a) == null) {
            return;
        }
        int iR = (int) (eVar.r() + eVar.f5736e0 + eVar.f5733b0);
        e eVar2 = this.f20178a;
        int iQ = (int) (eVar2.q() + eVar2.f5729X + eVar2.f5732a0);
        if (this.f20179b != null) {
            Rect rect = new Rect();
            this.f20179b.getPadding(rect);
            iQ += rect.left;
            iR += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        setPaddingRelative(iQ, paddingTop, iR, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f20188m)) {
            return this.f20188m;
        }
        if (!d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f20179b;
        return insetDrawable == null ? this.f20178a : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5725T;
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5726U;
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5757z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return Math.max(0.0f, eVar.s());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f20178a;
    }

    public float getChipEndPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5736e0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    @Nullable
    public Drawable getChipIcon() {
        Object obj;
        e eVar = this.f20178a;
        if (eVar == null || (obj = eVar.H) == null) {
            return null;
        }
        if (obj instanceof g) {
            obj = null;
        }
        return obj;
    }

    public float getChipIconSize() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5715J;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5714I;
        }
        return null;
    }

    public float getChipMinHeight() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5701A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5729X;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5705C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5707D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    @Nullable
    public Drawable getCloseIcon() {
        Object obj;
        e eVar = this.f20178a;
        if (eVar == null || (obj = eVar.f5718M) == null) {
            return null;
        }
        if (obj instanceof g) {
            obj = null;
        }
        return obj;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5722Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5735d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5721P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5734c0;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5720O;
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5706C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f20190o) {
            c cVar = this.f20189n;
            if (cVar.f32003i == 1 || cVar.f32002h == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Nullable
    public D5.c getHideMotionSpec() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5728W;
        }
        return null;
    }

    public float getIconEndPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5731Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5730Y;
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5709E;
        }
        return null;
    }

    @NonNull
    public Z5.k getShapeAppearanceModel() {
        return this.f20178a.f8783a.f8768a;
    }

    @Nullable
    public D5.c getShowMotionSpec() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5727V;
        }
        return null;
    }

    public float getTextEndPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5733b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        e eVar = this.f20178a;
        if (eVar != null) {
            return eVar.f5732a0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        e eVar = this.f20178a;
        if (eVar != null) {
            paint.drawableState = eVar.getState();
        }
        W5.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f20193r);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.a0(this, this.f20178a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20176t);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20177u);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z3, int i7, Rect rect) {
        super.onFocusChanged(z3, i7, rect);
        if (this.f20190o) {
            c cVar = this.f20189n;
            int i9 = cVar.f32003i;
            if (i9 != Integer.MIN_VALUE) {
                cVar.a(i9);
            }
            if (z3) {
                cVar.d(i7, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i7) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i7);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        if (this.k != i7) {
            this.k = i7;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f20184g
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r2)
        L2a:
            r0 = r3
            goto L51
        L2c:
            boolean r0 = r5.f20184g
            if (r0 == 0) goto L45
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.f20181d
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f20190o
            if (r0 == 0) goto L43
            M5.c r0 = r5.f20189n
            r0.h(r3, r3)
        L43:
            r0 = r3
            goto L46
        L45:
            r0 = r2
        L46:
            r5.setCloseIconPressed(r2)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r3)
            goto L2a
        L50:
            r0 = r2
        L51:
            if (r0 != 0) goto L59
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L5a
        L59:
            r2 = r3
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f20188m = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f20180c) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // n.C3982p, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f20180c) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // n.C3982p, android.view.View
    public void setBackgroundResource(int i7) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z3) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.x(z3);
        }
    }

    public void setCheckableResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.x(eVar.f5737f0.getResources().getBoolean(i7));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        e eVar = this.f20178a;
        if (eVar == null) {
            this.f20183f = z3;
        } else if (eVar.f5723R) {
            super.setChecked(z3);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.y(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z3) {
        setCheckedIconVisible(z3);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i7) {
        setCheckedIconVisible(i7);
    }

    public void setCheckedIconResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.y(AbstractC4550a.o(eVar.f5737f0, i7));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.z(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.z(h.getColorStateList(eVar.f5737f0, i7));
        }
    }

    public void setCheckedIconVisible(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.A(eVar.f5737f0.getResources().getBoolean(i7));
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5757z == colorStateList) {
            return;
        }
        eVar.f5757z = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    public void setChipBackgroundColorResource(int i7) {
        ColorStateList colorStateList;
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5757z == (colorStateList = h.getColorStateList(eVar.f5737f0, i7))) {
            return;
        }
        eVar.f5757z = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.B(f5);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.B(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setChipDrawable(@NonNull e eVar) {
        e eVar2 = this.f20178a;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.f5704B0 = new WeakReference(null);
            }
            this.f20178a = eVar;
            eVar.f5708D0 = false;
            eVar.f5704B0 = new WeakReference(this);
            b(this.f20187l);
        }
    }

    public void setChipEndPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5736e0 == f5) {
            return;
        }
        eVar.f5736e0 = f5;
        eVar.invalidateSelf();
        eVar.v();
    }

    public void setChipEndPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            float dimension = eVar.f5737f0.getResources().getDimension(i7);
            if (eVar.f5736e0 != dimension) {
                eVar.f5736e0 = dimension;
                eVar.invalidateSelf();
                eVar.v();
            }
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.C(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z3) {
        setChipIconVisible(z3);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i7) {
        setChipIconVisible(i7);
    }

    public void setChipIconResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.C(AbstractC4550a.o(eVar.f5737f0, i7));
        }
    }

    public void setChipIconSize(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.D(f5);
        }
    }

    public void setChipIconSizeResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.D(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.E(colorStateList);
        }
    }

    public void setChipIconTintResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.E(h.getColorStateList(eVar.f5737f0, i7));
        }
    }

    public void setChipIconVisible(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.F(eVar.f5737f0.getResources().getBoolean(i7));
        }
    }

    public void setChipMinHeight(float f5) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5701A == f5) {
            return;
        }
        eVar.f5701A = f5;
        eVar.invalidateSelf();
        eVar.v();
    }

    public void setChipMinHeightResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            float dimension = eVar.f5737f0.getResources().getDimension(i7);
            if (eVar.f5701A != dimension) {
                eVar.f5701A = dimension;
                eVar.invalidateSelf();
                eVar.v();
            }
        }
    }

    public void setChipStartPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5729X == f5) {
            return;
        }
        eVar.f5729X = f5;
        eVar.invalidateSelf();
        eVar.v();
    }

    public void setChipStartPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            float dimension = eVar.f5737f0.getResources().getDimension(i7);
            if (eVar.f5729X != dimension) {
                eVar.f5729X = dimension;
                eVar.invalidateSelf();
                eVar.v();
            }
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.G(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.G(h.getColorStateList(eVar.f5737f0, i7));
        }
    }

    public void setChipStrokeWidth(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.H(f5);
        }
    }

    public void setChipStrokeWidthResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.H(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i7) {
        setText(getResources().getString(i7));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.I(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5722Q == charSequence) {
            return;
        }
        String str = K.b.f4591b;
        K.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? K.b.f4594e : K.b.f4593d;
        bVar.getClass();
        F f5 = K.h.f4601a;
        eVar.f5722Q = bVar.c(charSequence);
        eVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z3) {
        setCloseIconVisible(z3);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i7) {
        setCloseIconVisible(i7);
    }

    public void setCloseIconEndPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.J(f5);
        }
    }

    public void setCloseIconEndPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.J(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.I(AbstractC4550a.o(eVar.f5737f0, i7));
        }
        e();
    }

    public void setCloseIconSize(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.K(f5);
        }
    }

    public void setCloseIconSizeResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.K(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconStartPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.L(f5);
        }
    }

    public void setCloseIconStartPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.L(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.M(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.M(h.getColorStateList(eVar.f5737f0, i7));
        }
    }

    public void setCloseIconVisible(int i7) {
        setCloseIconVisible(getResources().getBoolean(i7));
    }

    @Override // n.C3982p, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // n.C3982p, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i9, int i10, int i11) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i9, i10, i11);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i7, int i9, int i10, int i11) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i7, i9, i10, i11);
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.j(f5);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f20178a == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5706C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z3) {
        this.j = z3;
        b(this.f20187l);
    }

    @Override // android.widget.TextView
    public void setGravity(int i7) {
        if (i7 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i7);
        }
    }

    public void setHideMotionSpec(@Nullable D5.c cVar) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5728W = cVar;
        }
    }

    public void setHideMotionSpecResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5728W = D5.c.a(eVar.f5737f0, i7);
        }
    }

    public void setIconEndPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.O(f5);
        }
    }

    public void setIconEndPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.O(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setIconStartPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.P(f5);
        }
    }

    public void setIconStartPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.P(eVar.f5737f0.getResources().getDimension(i7));
        }
    }

    public void setInternalOnCheckedChangeListener(@Nullable R5.e eVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        if (this.f20178a == null) {
            return;
        }
        super.setLayoutDirection(i7);
    }

    @Override // android.widget.TextView
    public void setLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i7) {
        super.setMaxWidth(i7);
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5710E0 = i7;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i7);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f20182e = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f20181d = onClickListener;
        e();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.Q(colorStateList);
        }
        this.f20178a.getClass();
        f();
    }

    public void setRippleColorResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.Q(h.getColorStateList(eVar.f5737f0, i7));
            this.f20178a.getClass();
            f();
        }
    }

    @Override // Z5.v
    public void setShapeAppearanceModel(@NonNull Z5.k kVar) {
        this.f20178a.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(@Nullable D5.c cVar) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5727V = cVar;
        }
    }

    public void setShowMotionSpecResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.f5727V = D5.c.a(eVar.f5737f0, i7);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z3) {
        if (!z3) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z3);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        e eVar = this.f20178a;
        if (eVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(eVar.f5708D0 ? null : charSequence, bufferType);
        e eVar2 = this.f20178a;
        if (eVar2 == null || TextUtils.equals(eVar2.f5711F, charSequence)) {
            return;
        }
        eVar2.f5711F = charSequence;
        eVar2.l0.f7040e = true;
        eVar2.invalidateSelf();
        eVar2.v();
    }

    public void setTextAppearance(@Nullable W5.d dVar) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.l0.b(dVar, eVar.f5737f0);
        }
        h();
    }

    public void setTextAppearanceResource(int i7) {
        setTextAppearance(getContext(), i7);
    }

    public void setTextEndPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5733b0 == f5) {
            return;
        }
        eVar.f5733b0 = f5;
        eVar.invalidateSelf();
        eVar.v();
    }

    public void setTextEndPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            float dimension = eVar.f5737f0.getResources().getDimension(i7);
            if (eVar.f5733b0 != dimension) {
                eVar.f5733b0 = dimension;
                eVar.invalidateSelf();
                eVar.v();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i7, float f5) {
        super.setTextSize(i7, f5);
        e eVar = this.f20178a;
        if (eVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i7, f5, getResources().getDisplayMetrics());
            i iVar = eVar.l0;
            W5.d dVar = iVar.f7042g;
            if (dVar != null) {
                dVar.k = fApplyDimension;
                iVar.f7036a.setTextSize(fApplyDimension);
                eVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f5) {
        e eVar = this.f20178a;
        if (eVar == null || eVar.f5732a0 == f5) {
            return;
        }
        eVar.f5732a0 = f5;
        eVar.invalidateSelf();
        eVar.v();
    }

    public void setTextStartPaddingResource(int i7) {
        e eVar = this.f20178a;
        if (eVar != null) {
            float dimension = eVar.f5737f0.getResources().getDimension(i7);
            if (eVar.f5732a0 != dimension) {
                eVar.f5732a0 = dimension;
                eVar.invalidateSelf();
                eVar.v();
            }
        }
    }

    public void setCloseIconVisible(boolean z3) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.N(z3);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z3) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.A(z3);
        }
    }

    public void setChipIconVisible(boolean z3) {
        e eVar = this.f20178a;
        if (eVar != null) {
            eVar.F(z3);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        e eVar = this.f20178a;
        if (eVar != null) {
            Context context2 = eVar.f5737f0;
            eVar.l0.b(new W5.d(context2, i7), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i7) {
        super.setTextAppearance(i7);
        e eVar = this.f20178a;
        if (eVar != null) {
            Context context = eVar.f5737f0;
            eVar.l0.b(new W5.d(context, i7), context);
        }
        h();
    }
}
