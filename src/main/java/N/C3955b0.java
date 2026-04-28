package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k6.AbstractC3777b;
import m.AbstractC3879d;

/* JADX INFO: renamed from: n.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3955b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f34672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I.e f34673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I.e f34674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I.e f34675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I.e f34676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.e f34677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I.e f34678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I.e f34679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3975l0 f34680i;
    public int j = 0;
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f34681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34682m;

    public C3955b0(TextView textView) {
        this.f34672a = textView;
        this.f34680i = new C3975l0(textView);
    }

    public static I.e c(Context context, C3990t c3990t, int i7) {
        ColorStateList colorStateListF;
        synchronized (c3990t) {
            colorStateListF = c3990t.f34820a.f(context, i7);
        }
        if (colorStateListF == null) {
            return null;
        }
        I.e eVar = new I.e();
        eVar.f3870b = true;
        eVar.f3871c = colorStateListF;
        return eVar;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i7 >= 30) {
            R.a.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i7 >= 30) {
            R.a.a(editorInfo, text);
            return;
        }
        int i9 = editorInfo.initialSelStart;
        int i10 = editorInfo.initialSelEnd;
        int i11 = i9 > i10 ? i10 : i9;
        if (i9 <= i10) {
            i9 = i10;
        }
        int length = text.length();
        if (i11 < 0 || i9 > length) {
            AbstractC3777b.B(editorInfo, null, 0, 0);
            return;
        }
        int i12 = editorInfo.inputType & 4095;
        if (i12 == 129 || i12 == 225 || i12 == 18) {
            AbstractC3777b.B(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            AbstractC3777b.B(editorInfo, text, i11, i9);
            return;
        }
        int i13 = i9 - i11;
        int i14 = i13 > 1024 ? 0 : i13;
        int i15 = 2048 - i14;
        int iMin = Math.min(text.length() - i9, i15 - Math.min(i11, (int) (((double) i15) * 0.8d)));
        int iMin2 = Math.min(i11, i15 - iMin);
        int i16 = i11 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i16))) {
            i16++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i9 + iMin) - 1))) {
            iMin--;
        }
        int i17 = iMin2 + i14;
        AbstractC3777b.B(editorInfo, i14 != i13 ? TextUtils.concat(text.subSequence(i16, i16 + iMin2), text.subSequence(i9, iMin + i9)) : text.subSequence(i16, i17 + iMin + i16), iMin2, i17);
    }

    public final void a(Drawable drawable, I.e eVar) {
        if (drawable == null || eVar == null) {
            return;
        }
        C3990t.e(drawable, eVar, this.f34672a.getDrawableState());
    }

    public final void b() {
        I.e eVar = this.f34673b;
        TextView textView = this.f34672a;
        if (eVar != null || this.f34674c != null || this.f34675d != null || this.f34676e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f34673b);
            a(compoundDrawables[1], this.f34674c);
            a(compoundDrawables[2], this.f34675d);
            a(compoundDrawables[3], this.f34676e);
        }
        if (this.f34677f == null && this.f34678g == null) {
            return;
        }
        Drawable[] drawableArrA = X.a(textView);
        a(drawableArrA[0], this.f34677f);
        a(drawableArrA[2], this.f34678g);
    }

    public final ColorStateList d() {
        I.e eVar = this.f34679h;
        if (eVar != null) {
            return (ColorStateList) eVar.f3871c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        I.e eVar = this.f34679h;
        if (eVar != null) {
            return (PorterDuff.Mode) eVar.f3872d;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i7) {
        boolean z3;
        boolean z7;
        String string;
        String string2;
        boolean z10;
        int i9;
        ColorStateList colorStateList;
        int resourceId;
        int i10;
        int resourceId2;
        int i11;
        TextView textView = this.f34672a;
        Context context = textView.getContext();
        C3990t c3990tA = C3990t.a();
        int[] iArr = h.a.f32484h;
        a2.f fVarZ = a2.f.z(context, attributeSet, iArr, i7);
        AbstractC0561e0.o(textView, textView.getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, i7);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f34673b = c(context, c3990tA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f34674c = c(context, c3990tA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f34675d = c(context, c3990tA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f34676e = c(context, c3990tA, typedArray.getResourceId(2, 0));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f34677f = c(context, c3990tA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f34678g = c(context, c3990tA, typedArray.getResourceId(6, 0));
        }
        fVarZ.B();
        boolean z11 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = h.a.f32497w;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            a2.f fVar = new a2.f(context, typedArrayObtainStyledAttributes);
            if (z11 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z3 = false;
                z7 = false;
            } else {
                z3 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z7 = true;
            }
            n(context, fVar);
            if (typedArrayObtainStyledAttributes.hasValue(15)) {
                string2 = typedArrayObtainStyledAttributes.getString(15);
                i11 = 13;
            } else {
                i11 = 13;
                string2 = null;
            }
            string = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getString(i11) : null;
            fVar.B();
        } else {
            z3 = false;
            z7 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i7, 0);
        a2.f fVar2 = new a2.f(context, typedArrayObtainStyledAttributes2);
        if (z11 || !typedArrayObtainStyledAttributes2.hasValue(14)) {
            z10 = z3;
        } else {
            z10 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z7 = true;
        }
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i12 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, fVar2);
        fVar2.B();
        if (!z11 && z7) {
            textView.setAllCaps(z10);
        }
        Typeface typeface = this.f34681l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            Z.d(textView, string);
        }
        if (string2 != null) {
            Y.b(textView, Y.a(string2));
        }
        int[] iArr3 = h.a.f32485i;
        C3975l0 c3975l0 = this.f34680i;
        Context context2 = c3975l0.j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i7, 0);
        TextView textView2 = c3975l0.f34762i;
        AbstractC0561e0.o(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i7);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c3975l0.f34754a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i13 = 0; i13 < length; i13++) {
                    iArr4[i13] = typedArrayObtainTypedArray.getDimensionPixelSize(i13, -1);
                }
                c3975l0.f34759f = C3975l0.b(iArr4);
                c3975l0.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c3975l0.j()) {
            c3975l0.f34754a = 0;
        } else if (c3975l0.f34754a == 1) {
            if (!c3975l0.f34760g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i10 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i10 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i10, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c3975l0.k(dimension2, dimension3, dimension);
            }
            c3975l0.h();
        }
        if (r1.f34807b && c3975l0.f34754a != 0) {
            int[] iArr5 = c3975l0.f34759f;
            if (iArr5.length > 0) {
                if (Z.a(textView) != -1.0f) {
                    Z.b(textView, Math.round(c3975l0.f34757d), Math.round(c3975l0.f34758e), Math.round(c3975l0.f34756c), 0);
                } else {
                    Z.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? c3990tA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? c3990tA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? c3990tA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? c3990tA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? c3990tA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? c3990tA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] drawableArrA = X.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA[3];
            }
            X.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] drawableArrA2 = X.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA2[3];
                }
                X.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = C.h.getColorStateList(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            S.m.f(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            i9 = -1;
            S.m.g(textView, AbstractC3985q0.b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i9 = -1;
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, i9);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, i9);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, i9);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i9) {
            P4.f.G(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i9) {
            P4.f.H(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i9) {
            L.f.c(dimensionPixelSize3);
            if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(dimensionPixelSize3 - r1, 1.0f);
            }
        }
    }

    public final void g(Context context, int i7) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, h.a.f32497w);
        a2.f fVar = new a2.f(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f34672a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, fVar);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            Z.d(textView, string);
        }
        fVar.B();
        Typeface typeface = this.f34681l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i7, int i9, int i10, int i11) {
        C3975l0 c3975l0 = this.f34680i;
        if (c3975l0.j()) {
            DisplayMetrics displayMetrics = c3975l0.j.getResources().getDisplayMetrics();
            c3975l0.k(TypedValue.applyDimension(i11, i7, displayMetrics), TypedValue.applyDimension(i11, i9, displayMetrics), TypedValue.applyDimension(i11, i10, displayMetrics));
            if (c3975l0.h()) {
                c3975l0.a();
            }
        }
    }

    public final void j(int[] iArr, int i7) {
        C3975l0 c3975l0 = this.f34680i;
        if (c3975l0.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i7 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c3975l0.j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArrCopyOf[i9] = Math.round(TypedValue.applyDimension(i7, iArr[i9], displayMetrics));
                    }
                }
                c3975l0.f34759f = C3975l0.b(iArrCopyOf);
                if (!c3975l0.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c3975l0.f34760g = false;
            }
            if (c3975l0.h()) {
                c3975l0.a();
            }
        }
    }

    public final void k(int i7) {
        C3975l0 c3975l0 = this.f34680i;
        if (c3975l0.j()) {
            if (i7 == 0) {
                c3975l0.f34754a = 0;
                c3975l0.f34757d = -1.0f;
                c3975l0.f34758e = -1.0f;
                c3975l0.f34756c = -1.0f;
                c3975l0.f34759f = new int[0];
                c3975l0.f34755b = false;
                return;
            }
            if (i7 != 1) {
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c3975l0.j.getResources().getDisplayMetrics();
            c3975l0.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c3975l0.h()) {
                c3975l0.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f34679h == null) {
            this.f34679h = new I.e();
        }
        I.e eVar = this.f34679h;
        eVar.f3871c = colorStateList;
        eVar.f3870b = colorStateList != null;
        this.f34673b = eVar;
        this.f34674c = eVar;
        this.f34675d = eVar;
        this.f34676e = eVar;
        this.f34677f = eVar;
        this.f34678g = eVar;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f34679h == null) {
            this.f34679h = new I.e();
        }
        I.e eVar = this.f34679h;
        eVar.f3872d = mode;
        eVar.f3869a = mode != null;
        this.f34673b = eVar;
        this.f34674c = eVar;
        this.f34675d = eVar;
        this.f34676e = eVar;
        this.f34677f = eVar;
        this.f34678g = eVar;
    }

    public final void n(Context context, a2.f fVar) {
        String string;
        int i7 = this.j;
        TypedArray typedArray = (TypedArray) fVar.f9077c;
        this.j = typedArray.getInt(2, i7);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int i10 = typedArray.getInt(11, -1);
            this.k = i10;
            if (i10 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f34682m = false;
                int i11 = typedArray.getInt(1, 1);
                if (i11 == 1) {
                    this.f34681l = Typeface.SANS_SERIF;
                    return;
                } else if (i11 == 2) {
                    this.f34681l = Typeface.SERIF;
                    return;
                } else {
                    if (i11 != 3) {
                        return;
                    }
                    this.f34681l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f34681l = null;
        int i12 = typedArray.hasValue(12) ? 12 : 10;
        int i13 = this.k;
        int i14 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceU = fVar.u(i12, this.j, new W(this, i13, i14, new WeakReference(this.f34672a)));
                if (typefaceU != null) {
                    if (i9 < 28 || this.k == -1) {
                        this.f34681l = typefaceU;
                    } else {
                        this.f34681l = AbstractC3953a0.a(Typeface.create(typefaceU, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.f34682m = this.f34681l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f34681l != null || (string = typedArray.getString(i12)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.f34681l = Typeface.create(string, this.j);
        } else {
            this.f34681l = AbstractC3953a0.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
