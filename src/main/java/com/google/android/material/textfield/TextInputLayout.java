package com.google.android.material.textfield;

import C.h;
import C1.p;
import D2.F;
import D5.a;
import M.AbstractC0561e0;
import M.V;
import R5.b;
import R5.c;
import Yb.d;
import Z5.e;
import Z5.g;
import Z5.i;
import Z5.j;
import Z5.k;
import a2.f;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.B;
import androidx.transition.C0803g;
import com.facebook.appevents.l;
import com.google.android.material.internal.CheckableImageButton;
import d6.C3315A;
import d6.C3321f;
import d6.C3322g;
import d6.m;
import d6.q;
import d6.t;
import d6.v;
import d6.w;
import d6.x;
import d6.y;
import d6.z;
import f6.AbstractC3470a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import m.AbstractC3879d;
import n.AbstractC3985q0;
import n.C3961e0;
import n.C3990t;
import w2.AbstractC4550a;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final int[][] f20369C0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f20370A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f20371A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f20372B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f20373B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f20374C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CharSequence f20375D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f20376E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public g f20377F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public g f20378G;
    public StateListDrawable H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f20379I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public g f20380J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public g f20381K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public k f20382L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f20383M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f20384N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f20385O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f20386P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f20387Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f20388R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f20389S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f20390T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f20391U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Rect f20392V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f20393W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f20394a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RectF f20395a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f20396b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Typeface f20397b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f20398c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorDrawable f20399c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f20400d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f20401d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f20402e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinkedHashSet f20403e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20404f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f20405f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20406g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f20407g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20408h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f20409h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20410i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorStateList f20411i0;
    public final q j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ColorStateList f20412j0;
    public boolean k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f20413k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20414l;
    public int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20415m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f20416m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z f20417n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ColorStateList f20418n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C3961e0 f20419o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f20420o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20421p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f20422p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20423q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f20424q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f20425r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f20426r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f20427s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f20428s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3961e0 f20429t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f20430t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f20431u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f20432u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20433v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final b f20434v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0803g f20435w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f20436w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0803g f20437x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f20438x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f20439y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ValueAnimator f20440y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f20441z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f20442z0;

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(AbstractC3470a.a(context, attributeSet, com.formal.shortsky.R.attr.textInputStyle, 2131952487), attributeSet, com.formal.shortsky.R.attr.textInputStyle);
        this.f20404f = -1;
        this.f20406g = -1;
        this.f20408h = -1;
        this.f20410i = -1;
        this.j = new q(this);
        this.f20417n = new l(11);
        this.f20392V = new Rect();
        this.f20393W = new Rect();
        this.f20395a0 = new RectF();
        this.f20403e0 = new LinkedHashSet();
        b bVar = new b(this);
        this.f20434v0 = bVar;
        this.f20373B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f20394a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = a.f1465a;
        bVar.f6979Q = linearInterpolator;
        bVar.h(false);
        bVar.f6978P = linearInterpolator;
        bVar.h(false);
        if (bVar.f7001g != 8388659) {
            bVar.f7001g = 8388659;
            bVar.h(false);
        }
        int[] iArr = C5.a.H;
        R5.k.a(context2, attributeSet, com.formal.shortsky.R.attr.textInputStyle, 2131952487);
        R5.k.b(context2, attributeSet, iArr, com.formal.shortsky.R.attr.textInputStyle, 2131952487, 22, 20, 40, 45, 49);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.formal.shortsky.R.attr.textInputStyle, 2131952487);
        f fVar = new f(context2, typedArrayObtainStyledAttributes);
        v vVar = new v(this, fVar);
        this.f20396b = vVar;
        this.f20374C = typedArrayObtainStyledAttributes.getBoolean(48, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.f20438x0 = typedArrayObtainStyledAttributes.getBoolean(47, true);
        this.f20436w0 = typedArrayObtainStyledAttributes.getBoolean(42, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f20382L = k.b(context2, attributeSet, com.formal.shortsky.R.attr.textInputStyle, 2131952487).a();
        this.f20384N = context2.getResources().getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f20386P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.f20388R = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f20389S = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f20387Q = this.f20388R;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        j jVarE = this.f20382L.e();
        if (dimension >= 0.0f) {
            jVarE.f8809e = new Z5.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            jVarE.f8810f = new Z5.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            jVarE.f8811g = new Z5.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            jVarE.f8812h = new Z5.a(dimension4);
        }
        this.f20382L = jVarE.a();
        ColorStateList colorStateListK = AbstractC4550a.k(context2, fVar, 7);
        if (colorStateListK != null) {
            int defaultColor = colorStateListK.getDefaultColor();
            this.f20420o0 = defaultColor;
            this.f20391U = defaultColor;
            if (colorStateListK.isStateful()) {
                this.f20422p0 = colorStateListK.getColorForState(new int[]{-16842910}, -1);
                this.f20424q0 = colorStateListK.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f20426r0 = colorStateListK.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f20424q0 = this.f20420o0;
                ColorStateList colorStateList = h.getColorStateList(context2, com.formal.shortsky.R.color.mtrl_filled_background_color);
                this.f20422p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.f20426r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f20391U = 0;
            this.f20420o0 = 0;
            this.f20422p0 = 0;
            this.f20424q0 = 0;
            this.f20426r0 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListR = fVar.r(1);
            this.f20412j0 = colorStateListR;
            this.f20411i0 = colorStateListR;
        }
        ColorStateList colorStateListK2 = AbstractC4550a.k(context2, fVar, 14);
        this.f20416m0 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.f20413k0 = h.getColor(context2, com.formal.shortsky.R.color.mtrl_textinput_default_box_stroke_color);
        this.f20428s0 = h.getColor(context2, com.formal.shortsky.R.color.mtrl_textinput_disabled_color);
        this.l0 = h.getColor(context2, com.formal.shortsky.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListK2 != null) {
            setBoxStrokeColorStateList(colorStateListK2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(AbstractC4550a.k(context2, fVar, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(49, 0));
        }
        this.f20370A = fVar.r(24);
        this.f20372B = fVar.r(25);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        int i7 = typedArrayObtainStyledAttributes.getInt(34, 1);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(45, 0);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(43);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(56);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.f20423q = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.f20421p = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i7);
        setCounterOverflowTextAppearance(this.f20421p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f20423q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(fVar.r(41));
        }
        if (typedArrayObtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(fVar.r(46));
        }
        if (typedArrayObtainStyledAttributes.hasValue(50)) {
            setHintTextColor(fVar.r(50));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(fVar.r(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(fVar.r(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(fVar.r(58));
        }
        m mVar = new m(this, fVar);
        this.f20398c = mVar;
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        fVar.B();
        setImportantForAccessibility(2);
        V.m(this, 1);
        frameLayout.addView(vVar);
        frameLayout.addView(mVar);
        addView(frameLayout);
        setEnabled(z11);
        setHelperTextEnabled(z7);
        setErrorEnabled(z3);
        setCounterEnabled(z10);
        setHelperText(text2);
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f20400d;
        if (!(editText instanceof AutoCompleteTextView) || AbstractC4550a.v(editText)) {
            return this.f20377F;
        }
        int iP = com.facebook.appevents.g.p(com.formal.shortsky.R.attr.colorControlHighlight, this.f20400d);
        int i7 = this.f20385O;
        int[][] iArr = f20369C0;
        if (i7 != 2) {
            if (i7 != 1) {
                return null;
            }
            g gVar = this.f20377F;
            int i9 = this.f20391U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{com.facebook.appevents.g.t(0.1f, iP, i9), i9}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.f20377F;
        TypedValue typedValueZ = AbstractC3777b.z(context, com.formal.shortsky.R.attr.colorSurface, "TextInputLayout");
        int i10 = typedValueZ.resourceId;
        int color = i10 != 0 ? h.getColor(context, i10) : typedValueZ.data;
        g gVar3 = new g(gVar2.f8783a.f8768a);
        int iT = com.facebook.appevents.g.t(0.1f, iP, color);
        gVar3.k(new ColorStateList(iArr, new int[]{iT, 0}));
        gVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iT, color});
        g gVar4 = new g(gVar2.f8783a.f8768a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.H.addState(new int[0], f(false));
        }
        return this.H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f20378G == null) {
            this.f20378G = f(true);
        }
        return this.f20378G;
    }

    public static void k(ViewGroup viewGroup, boolean z3) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            childAt.setEnabled(z3);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z3);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f20400d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f20400d = editText;
        int i7 = this.f20404f;
        if (i7 != -1) {
            setMinEms(i7);
        } else {
            setMinWidth(this.f20408h);
        }
        int i9 = this.f20406g;
        if (i9 != -1) {
            setMaxEms(i9);
        } else {
            setMaxWidth(this.f20410i);
        }
        this.f20379I = false;
        i();
        setTextInputAccessibilityDelegate(new y(this));
        Typeface typeface = this.f20400d.getTypeface();
        b bVar = this.f20434v0;
        bVar.m(typeface);
        float textSize = this.f20400d.getTextSize();
        if (bVar.f7002h != textSize) {
            bVar.f7002h = textSize;
            bVar.h(false);
        }
        int i10 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f20400d.getLetterSpacing();
        if (bVar.f6985W != letterSpacing) {
            bVar.f6985W = letterSpacing;
            bVar.h(false);
        }
        int gravity = this.f20400d.getGravity();
        int i11 = (gravity & (-113)) | 48;
        if (bVar.f7001g != i11) {
            bVar.f7001g = i11;
            bVar.h(false);
        }
        if (bVar.f6999f != gravity) {
            bVar.f6999f = gravity;
            bVar.h(false);
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        this.f20430t0 = editText.getMinimumHeight();
        this.f20400d.addTextChangedListener(new x(this, editText));
        if (this.f20411i0 == null) {
            this.f20411i0 = this.f20400d.getHintTextColors();
        }
        if (this.f20374C) {
            if (TextUtils.isEmpty(this.f20375D)) {
                CharSequence hint = this.f20400d.getHint();
                this.f20402e = hint;
                setHint(hint);
                this.f20400d.setHint((CharSequence) null);
            }
            this.f20376E = true;
        }
        if (i10 >= 29) {
            p();
        }
        if (this.f20419o != null) {
            n(this.f20400d.getText());
        }
        r();
        this.j.b();
        this.f20396b.bringToFront();
        m mVar = this.f20398c;
        mVar.bringToFront();
        Iterator it = this.f20403e0.iterator();
        while (it.hasNext()) {
            ((d6.k) it.next()).a(this);
        }
        mVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f20375D)) {
            return;
        }
        this.f20375D = charSequence;
        b bVar = this.f20434v0;
        if (charSequence == null || !TextUtils.equals(bVar.f6964A, charSequence)) {
            bVar.f6964A = charSequence;
            bVar.f6965B = null;
            Bitmap bitmap = bVar.f6968E;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.f6968E = null;
            }
            bVar.h(false);
        }
        if (this.f20432u0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z3) {
        if (this.f20427s == z3) {
            return;
        }
        if (z3) {
            C3961e0 c3961e0 = this.f20429t;
            if (c3961e0 != null) {
                this.f20394a.addView(c3961e0);
                this.f20429t.setVisibility(0);
            }
        } else {
            C3961e0 c3961e02 = this.f20429t;
            if (c3961e02 != null) {
                c3961e02.setVisibility(8);
            }
            this.f20429t = null;
        }
        this.f20427s = z3;
    }

    public final void a(float f5) {
        b bVar = this.f20434v0;
        if (bVar.f6991b == f5) {
            return;
        }
        if (this.f20440y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f20440y0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC3777b.y(getContext(), com.formal.shortsky.R.attr.motionEasingEmphasizedInterpolator, a.f1466b));
            this.f20440y0.setDuration(AbstractC3777b.x(getContext(), com.formal.shortsky.R.attr.motionDurationMedium4, 167));
            this.f20440y0.addUpdateListener(new I5.b(this, 4));
        }
        this.f20440y0.setFloatValues(bVar.f6991b, f5);
        this.f20440y0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i7, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f20394a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i7;
        int i9;
        g gVar = this.f20377F;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f8783a.f8768a;
        k kVar2 = this.f20382L;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f20385O == 2 && (i7 = this.f20387Q) > -1 && (i9 = this.f20390T) != 0) {
            g gVar2 = this.f20377F;
            gVar2.f8783a.j = i7;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i9);
            Z5.f fVar = gVar2.f8783a;
            if (fVar.f8771d != colorStateListValueOf) {
                fVar.f8771d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iG = this.f20391U;
        if (this.f20385O == 1) {
            iG = E.a.g(this.f20391U, com.facebook.appevents.g.q(getContext(), com.formal.shortsky.R.attr.colorSurface, 0));
        }
        this.f20391U = iG;
        this.f20377F.k(ColorStateList.valueOf(iG));
        g gVar3 = this.f20380J;
        if (gVar3 != null && this.f20381K != null) {
            if (this.f20387Q > -1 && this.f20390T != 0) {
                gVar3.k(this.f20400d.isFocused() ? ColorStateList.valueOf(this.f20413k0) : ColorStateList.valueOf(this.f20390T));
                this.f20381K.k(ColorStateList.valueOf(this.f20390T));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.f20374C) {
            return 0;
        }
        int i7 = this.f20385O;
        b bVar = this.f20434v0;
        if (i7 == 0) {
            fD = bVar.d();
        } else {
            if (i7 != 2) {
                return 0;
            }
            fD = bVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final C0803g d() {
        C0803g c0803g = new C0803g();
        c0803g.setDuration(AbstractC3777b.x(getContext(), com.formal.shortsky.R.attr.motionDurationShort2, 87));
        c0803g.setInterpolator(AbstractC3777b.y(getContext(), com.formal.shortsky.R.attr.motionEasingLinearInterpolator, a.f1465a));
        return c0803g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i7) {
        EditText editText = this.f20400d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i7);
            return;
        }
        if (this.f20402e != null) {
            boolean z3 = this.f20376E;
            this.f20376E = false;
            CharSequence hint = editText.getHint();
            this.f20400d.setHint(this.f20402e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i7);
                return;
            } finally {
                this.f20400d.setHint(hint);
                this.f20376E = z3;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i7);
        onProvideAutofillVirtualStructure(viewStructure, i7);
        FrameLayout frameLayout = this.f20394a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i9 = 0; i9 < frameLayout.getChildCount(); i9++) {
            View childAt = frameLayout.getChildAt(i9);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i9);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i7);
            if (childAt == this.f20400d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f20371A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f20371A0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        int i7;
        super.draw(canvas);
        boolean z3 = this.f20374C;
        b bVar = this.f20434v0;
        if (z3) {
            bVar.getClass();
            int iSave = canvas.save();
            if (bVar.f6965B != null) {
                RectF rectF = bVar.f6997e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.f6976N;
                    textPaint.setTextSize(bVar.f6970G);
                    float f5 = bVar.f7008p;
                    float f10 = bVar.f7009q;
                    float f11 = bVar.f6969F;
                    if (f11 != 1.0f) {
                        canvas.scale(f11, f11, f5, f10);
                    }
                    if (bVar.f6996d0 <= 1 || bVar.f6966C) {
                        canvas.translate(f5, f10);
                        bVar.f6987Y.draw(canvas);
                    } else {
                        float lineStart = bVar.f7008p - bVar.f6987Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f10);
                        float f12 = alpha;
                        textPaint.setAlpha((int) (bVar.f6992b0 * f12));
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.f6971I, bVar.f6972J, com.facebook.appevents.g.c(bVar.f6973K, textPaint.getAlpha()));
                        }
                        bVar.f6987Y.draw(canvas);
                        textPaint.setAlpha((int) (bVar.f6990a0 * f12));
                        if (i9 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.f6971I, bVar.f6972J, com.facebook.appevents.g.c(bVar.f6973K, textPaint.getAlpha()));
                        }
                        int lineBaseline = bVar.f6987Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f6994c0;
                        float f13 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, textPaint);
                        if (i9 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.f6971I, bVar.f6972J, bVar.f6973K);
                        }
                        String strTrim = bVar.f6994c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            i7 = 0;
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        } else {
                            i7 = 0;
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(bVar.f6987Y.getLineEnd(i7), str.length()), 0.0f, f13, (Paint) textPaint);
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.f20381K == null || (gVar = this.f20380J) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f20400d.isFocused()) {
            Rect bounds = this.f20381K.getBounds();
            Rect bounds2 = this.f20380J.getBounds();
            float f14 = bVar.f6991b;
            int iCenterX = bounds2.centerX();
            bounds.left = a.c(f14, iCenterX, bounds2.left);
            bounds.right = a.c(f14, iCenterX, bounds2.right);
            this.f20381K.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f20442z0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f20442z0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            R5.b r3 = r4.f20434v0
            if (r3 == 0) goto L2f
            r3.f6974L = r1
            android.content.res.ColorStateList r1 = r3.k
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.j
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.h(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.f20400d
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = M.AbstractC0561e0.f5514a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f20442z0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.f20374C && !TextUtils.isEmpty(this.f20375D) && (this.f20377F instanceof C3322g);
    }

    public final g f(boolean z3) {
        int i7 = 0;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_shape_corner_size_small_component);
        float f5 = z3 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f20400d;
        float popupElevation = editText instanceof t ? ((t) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.formal.shortsky.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        i iVar = new i();
        i iVar2 = new i();
        i iVar3 = new i();
        i iVar4 = new i();
        e eVar = new e(i7);
        e eVar2 = new e(i7);
        e eVar3 = new e(i7);
        e eVar4 = new e(i7);
        Z5.a aVar = new Z5.a(f5);
        Z5.a aVar2 = new Z5.a(f5);
        Z5.a aVar3 = new Z5.a(dimensionPixelOffset);
        Z5.a aVar4 = new Z5.a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f8815a = iVar;
        kVar.f8816b = iVar2;
        kVar.f8817c = iVar3;
        kVar.f8818d = iVar4;
        kVar.f8819e = aVar;
        kVar.f8820f = aVar2;
        kVar.f8821g = aVar4;
        kVar.f8822h = aVar3;
        kVar.f8823i = eVar;
        kVar.j = eVar2;
        kVar.k = eVar3;
        kVar.f8824l = eVar4;
        EditText editText2 = this.f20400d;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof t ? ((t) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = g.f8782x;
            TypedValue typedValueZ = AbstractC3777b.z(context, com.formal.shortsky.R.attr.colorSurface, g.class.getSimpleName());
            int i9 = typedValueZ.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i9 != 0 ? h.getColor(context, i9) : typedValueZ.data);
        }
        g gVar = new g();
        gVar.i(context);
        gVar.k(dropDownBackgroundTintList);
        gVar.j(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        Z5.f fVar = gVar.f8783a;
        if (fVar.f8774g == null) {
            fVar.f8774g = new Rect();
        }
        gVar.f8783a.f8774g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i7, boolean z3) {
        return ((z3 || getPrefixText() == null) ? (!z3 || getSuffixText() == null) ? this.f20400d.getCompoundPaddingLeft() : this.f20398c.c() : this.f20396b.a()) + i7;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f20400d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public g getBoxBackground() {
        int i7 = this.f20385O;
        if (i7 == 1 || i7 == 2) {
            return this.f20377F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f20391U;
    }

    public int getBoxBackgroundMode() {
        return this.f20385O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f20386P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zF = R5.k.f(this);
        RectF rectF = this.f20395a0;
        return zF ? this.f20382L.f8822h.a(rectF) : this.f20382L.f8821g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zF = R5.k.f(this);
        RectF rectF = this.f20395a0;
        return zF ? this.f20382L.f8821g.a(rectF) : this.f20382L.f8822h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zF = R5.k.f(this);
        RectF rectF = this.f20395a0;
        return zF ? this.f20382L.f8819e.a(rectF) : this.f20382L.f8820f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zF = R5.k.f(this);
        RectF rectF = this.f20395a0;
        return zF ? this.f20382L.f8820f.a(rectF) : this.f20382L.f8819e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f20416m0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.f20418n0;
    }

    public int getBoxStrokeWidth() {
        return this.f20388R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f20389S;
    }

    public int getCounterMaxLength() {
        return this.f20414l;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        C3961e0 c3961e0;
        if (this.k && this.f20415m && (c3961e0 = this.f20419o) != null) {
            return c3961e0.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.f20441z;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.f20439y;
    }

    @Nullable
    public ColorStateList getCursorColor() {
        return this.f20370A;
    }

    @Nullable
    public ColorStateList getCursorErrorColor() {
        return this.f20372B;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f20411i0;
    }

    @Nullable
    public EditText getEditText() {
        return this.f20400d;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.f20398c.f31084g.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.f20398c.f31084g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f20398c.f31088m;
    }

    public int getEndIconMode() {
        return this.f20398c.f31086i;
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f20398c.f31089n;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f20398c.f31084g;
    }

    @Nullable
    public CharSequence getError() {
        q qVar = this.j;
        if (qVar.f31124q) {
            return qVar.f31123p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.j.f31127t;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.j.f31126s;
    }

    public int getErrorCurrentTextColors() {
        C3961e0 c3961e0 = this.j.f31125r;
        if (c3961e0 != null) {
            return c3961e0.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.f20398c.f31080c.getDrawable();
    }

    @Nullable
    public CharSequence getHelperText() {
        q qVar = this.j;
        if (qVar.f31131x) {
            return qVar.f31130w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        C3961e0 c3961e0 = this.j.f31132y;
        if (c3961e0 != null) {
            return c3961e0.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f20374C) {
            return this.f20375D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f20434v0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.f20434v0;
        return bVar.e(bVar.k);
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.f20412j0;
    }

    @NonNull
    public z getLengthCounter() {
        return this.f20417n;
    }

    public int getMaxEms() {
        return this.f20406g;
    }

    public int getMaxWidth() {
        return this.f20410i;
    }

    public int getMinEms() {
        return this.f20404f;
    }

    public int getMinWidth() {
        return this.f20408h;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f20398c.f31084g.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f20398c.f31084g.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.f20427s) {
            return this.f20425r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f20433v;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.f20431u;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.f20396b.f31150c;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.f20396b.f31149b.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f20396b.f31149b;
    }

    @NonNull
    public k getShapeAppearanceModel() {
        return this.f20382L;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.f20396b.f31151d.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.f20396b.f31151d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f20396b.f31154g;
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f20396b.f31155h;
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.f20398c.f31091p;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.f20398c.f31092q.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f20398c.f31092q;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f20397b0;
    }

    public final int h(int i7, boolean z3) {
        return i7 - ((z3 || getSuffixText() == null) ? (!z3 || getPrefixText() == null) ? this.f20400d.getCompoundPaddingRight() : this.f20396b.a() : this.f20398c.c());
    }

    public final void i() {
        int i7 = this.f20385O;
        if (i7 == 0) {
            this.f20377F = null;
            this.f20380J = null;
            this.f20381K = null;
        } else if (i7 == 1) {
            this.f20377F = new g(this.f20382L);
            this.f20380J = new g();
            this.f20381K = new g();
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException(AbstractC3879d.p(new StringBuilder(), this.f20385O, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.f20374C || (this.f20377F instanceof C3322g)) {
                this.f20377F = new g(this.f20382L);
            } else {
                k kVar = this.f20382L;
                int i9 = C3322g.f31059z;
                if (kVar == null) {
                    kVar = new k();
                }
                C3321f c3321f = new C3321f(kVar, new RectF());
                C3322g c3322g = new C3322g(c3321f);
                c3322g.f31060y = c3321f;
                this.f20377F = c3322g;
            }
            this.f20380J = null;
            this.f20381K = null;
        }
        s();
        x();
        if (this.f20385O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f20386P = getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (AbstractC4550a.w(getContext())) {
                this.f20386P = getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f20400d != null && this.f20385O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f20400d;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_filled_edittext_font_2_0_padding_top), this.f20400d.getPaddingEnd(), getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (AbstractC4550a.w(getContext())) {
                EditText editText2 = this.f20400d;
                WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_filled_edittext_font_1_3_padding_top), this.f20400d.getPaddingEnd(), getResources().getDimensionPixelSize(com.formal.shortsky.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f20385O != 0) {
            t();
        }
        EditText editText3 = this.f20400d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f20385O;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(C3961e0 c3961e0, int i7) {
        try {
            c3961e0.setTextAppearance(i7);
            if (c3961e0.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        c3961e0.setTextAppearance(2131952056);
        c3961e0.setTextColor(h.getColor(getContext(), com.formal.shortsky.R.color.design_error));
    }

    public final boolean m() {
        q qVar = this.j;
        return (qVar.f31122o != 1 || qVar.f31125r == null || TextUtils.isEmpty(qVar.f31123p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((l) this.f20417n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z3 = this.f20415m;
        int i7 = this.f20414l;
        String string = null;
        if (i7 == -1) {
            this.f20419o.setText(String.valueOf(length));
            this.f20419o.setContentDescription(null);
            this.f20415m = false;
        } else {
            this.f20415m = length > i7;
            Context context = getContext();
            this.f20419o.setContentDescription(context.getString(this.f20415m ? com.formal.shortsky.R.string.character_counter_overflowed_content_description : com.formal.shortsky.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f20414l)));
            if (z3 != this.f20415m) {
                o();
            }
            String str = K.b.f4591b;
            K.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? K.b.f4594e : K.b.f4593d;
            C3961e0 c3961e0 = this.f20419o;
            String string2 = getContext().getString(com.formal.shortsky.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f20414l));
            if (string2 == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                F f5 = K.h.f4601a;
                string = bVar.c(string2).toString();
            }
            c3961e0.setText(string);
        }
        if (this.f20400d == null || z3 == this.f20415m) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C3961e0 c3961e0 = this.f20419o;
        if (c3961e0 != null) {
            l(c3961e0, this.f20415m ? this.f20421p : this.f20423q);
            if (!this.f20415m && (colorStateList2 = this.f20439y) != null) {
                this.f20419o.setTextColor(colorStateList2);
            }
            if (!this.f20415m || (colorStateList = this.f20441z) == null) {
                return;
            }
            this.f20419o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f20434v0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        m mVar = this.f20398c;
        mVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z3 = false;
        this.f20373B0 = false;
        if (this.f20400d != null && this.f20400d.getMeasuredHeight() < (iMax = Math.max(mVar.getMeasuredHeight(), this.f20396b.getMeasuredHeight()))) {
            this.f20400d.setMinimumHeight(iMax);
            z3 = true;
        }
        boolean zQ = q();
        if (z3 || zQ) {
            this.f20400d.post(new w(this, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        EditText editText = this.f20400d;
        if (editText != null) {
            ThreadLocal threadLocal = c.f7019a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f20392V;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = c.f7019a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = c.f7020b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f20380J;
            if (gVar != null) {
                int i12 = rect.bottom;
                gVar.setBounds(rect.left, i12 - this.f20388R, rect.right, i12);
            }
            g gVar2 = this.f20381K;
            if (gVar2 != null) {
                int i13 = rect.bottom;
                gVar2.setBounds(rect.left, i13 - this.f20389S, rect.right, i13);
            }
            if (this.f20374C) {
                float textSize = this.f20400d.getTextSize();
                b bVar = this.f20434v0;
                if (bVar.f7002h != textSize) {
                    bVar.f7002h = textSize;
                    bVar.h(false);
                }
                int gravity = this.f20400d.getGravity();
                int i14 = (gravity & (-113)) | 48;
                if (bVar.f7001g != i14) {
                    bVar.f7001g = i14;
                    bVar.h(false);
                }
                if (bVar.f6999f != gravity) {
                    bVar.f6999f = gravity;
                    bVar.h(false);
                }
                if (this.f20400d == null) {
                    throw new IllegalStateException();
                }
                boolean zF = R5.k.f(this);
                int i15 = rect.bottom;
                Rect rect2 = this.f20393W;
                rect2.bottom = i15;
                int i16 = this.f20385O;
                if (i16 == 1) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = rect.top + this.f20386P;
                    rect2.right = h(rect.right, zF);
                } else if (i16 != 2) {
                    rect2.left = g(rect.left, zF);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zF);
                } else {
                    rect2.left = this.f20400d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f20400d.getPaddingRight();
                }
                int i17 = rect2.left;
                int i18 = rect2.top;
                int i19 = rect2.right;
                int i20 = rect2.bottom;
                Rect rect3 = bVar.f6995d;
                if (rect3.left != i17 || rect3.top != i18 || rect3.right != i19 || rect3.bottom != i20) {
                    rect3.set(i17, i18, i19, i20);
                    bVar.f6975M = true;
                }
                if (this.f20400d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = bVar.f6977O;
                textPaint.setTextSize(bVar.f7002h);
                textPaint.setTypeface(bVar.f7013u);
                textPaint.setLetterSpacing(bVar.f6985W);
                float f5 = -textPaint.ascent();
                rect2.left = this.f20400d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f20385O != 1 || this.f20400d.getMinLines() > 1) ? rect.top + this.f20400d.getCompoundPaddingTop() : (int) (rect.centerY() - (f5 / 2.0f));
                rect2.right = rect.right - this.f20400d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f20385O != 1 || this.f20400d.getMinLines() > 1) ? rect.bottom - this.f20400d.getCompoundPaddingBottom() : (int) (rect2.top + f5);
                rect2.bottom = compoundPaddingBottom;
                int i21 = rect2.left;
                int i22 = rect2.top;
                int i23 = rect2.right;
                Rect rect4 = bVar.f6993c;
                if (rect4.left != i21 || rect4.top != i22 || rect4.right != i23 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i21, i22, i23, compoundPaddingBottom);
                    bVar.f6975M = true;
                }
                bVar.h(false);
                if (!e() || this.f20432u0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i9) {
        EditText editText;
        super.onMeasure(i7, i9);
        boolean z3 = this.f20373B0;
        m mVar = this.f20398c;
        if (!z3) {
            mVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f20373B0 = true;
        }
        if (this.f20429t != null && (editText = this.f20400d) != null) {
            this.f20429t.setGravity(editText.getGravity());
            this.f20429t.setPadding(this.f20400d.getCompoundPaddingLeft(), this.f20400d.getCompoundPaddingTop(), this.f20400d.getCompoundPaddingRight(), this.f20400d.getCompoundPaddingBottom());
        }
        mVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3315A)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3315A c3315a = (C3315A) parcelable;
        super.onRestoreInstanceState(c3315a.getSuperState());
        setError(c3315a.f31042a);
        if (c3315a.f31043b) {
            post(new p(this, 17));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        boolean z3 = i7 == 1;
        if (z3 != this.f20383M) {
            Z5.c cVar = this.f20382L.f8819e;
            RectF rectF = this.f20395a0;
            float fA = cVar.a(rectF);
            float fA2 = this.f20382L.f8820f.a(rectF);
            float fA3 = this.f20382L.f8822h.a(rectF);
            float fA4 = this.f20382L.f8821g.a(rectF);
            k kVar = this.f20382L;
            d dVar = kVar.f8815a;
            d dVar2 = kVar.f8816b;
            d dVar3 = kVar.f8818d;
            d dVar4 = kVar.f8817c;
            e eVar = new e(0);
            e eVar2 = new e(0);
            e eVar3 = new e(0);
            e eVar4 = new e(0);
            j.b(dVar2);
            j.b(dVar);
            j.b(dVar4);
            j.b(dVar3);
            Z5.a aVar = new Z5.a(fA2);
            Z5.a aVar2 = new Z5.a(fA);
            Z5.a aVar3 = new Z5.a(fA4);
            Z5.a aVar4 = new Z5.a(fA3);
            k kVar2 = new k();
            kVar2.f8815a = dVar2;
            kVar2.f8816b = dVar;
            kVar2.f8817c = dVar3;
            kVar2.f8818d = dVar4;
            kVar2.f8819e = aVar;
            kVar2.f8820f = aVar2;
            kVar2.f8821g = aVar4;
            kVar2.f8822h = aVar3;
            kVar2.f8823i = eVar;
            kVar2.j = eVar2;
            kVar2.k = eVar3;
            kVar2.f8824l = eVar4;
            this.f20383M = z3;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C3315A c3315a = new C3315A(super.onSaveInstanceState());
        if (m()) {
            c3315a.f31042a = getError();
        }
        m mVar = this.f20398c;
        c3315a.f31043b = mVar.f31086i != 0 && mVar.f31084g.f20279d;
        return c3315a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.f20370A
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r4.getContext()
            r1 = 2130903317(0x7f030115, float:1.7413449E38)
            android.util.TypedValue r1 = k6.AbstractC3777b.v(r0, r1)
            r2 = 0
            if (r1 != 0) goto L15
        L13:
            r0 = r2
            goto L26
        L15:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1e
            android.content.res.ColorStateList r0 = C.h.getColorStateList(r0, r3)
            goto L26
        L1e:
            int r0 = r1.data
            if (r0 == 0) goto L13
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L26:
            android.widget.EditText r1 = r4.f20400d
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = com.hjq.bar.a.e(r1)
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r4.f20400d
            android.graphics.drawable.Drawable r1 = com.hjq.bar.a.e(r1)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.m()
            if (r2 != 0) goto L49
            n.e0 r2 = r4.f20419o
            if (r2 == 0) goto L4e
            boolean r2 = r4.f20415m
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r2 = r4.f20372B
            if (r2 == 0) goto L4e
            r0 = r2
        L4e:
            F.a.h(r1, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q() {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        C3961e0 c3961e0;
        EditText editText = this.f20400d;
        if (editText == null || this.f20385O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC3985q0.f34798a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(C3990t.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f20415m && (c3961e0 = this.f20419o) != null) {
            drawableMutate.setColorFilter(C3990t.c(c3961e0.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f20400d.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.f20400d;
        if (editText == null || this.f20377F == null) {
            return;
        }
        if ((this.f20379I || editText.getBackground() == null) && this.f20385O != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f20400d;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            editText2.setBackground(editTextBoxBackground);
            this.f20379I = true;
        }
    }

    public void setBoxBackgroundColor(int i7) {
        if (this.f20391U != i7) {
            this.f20391U = i7;
            this.f20420o0 = i7;
            this.f20424q0 = i7;
            this.f20426r0 = i7;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i7) {
        setBoxBackgroundColor(h.getColor(getContext(), i7));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f20420o0 = defaultColor;
        this.f20391U = defaultColor;
        this.f20422p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f20424q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f20426r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i7) {
        if (i7 == this.f20385O) {
            return;
        }
        this.f20385O = i7;
        if (this.f20400d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i7) {
        this.f20386P = i7;
    }

    public void setBoxCornerFamily(int i7) {
        j jVarE = this.f20382L.e();
        Z5.c cVar = this.f20382L.f8819e;
        d dVarN = Yb.l.N(i7);
        jVarE.f8805a = dVarN;
        j.b(dVarN);
        jVarE.f8809e = cVar;
        Z5.c cVar2 = this.f20382L.f8820f;
        d dVarN2 = Yb.l.N(i7);
        jVarE.f8806b = dVarN2;
        j.b(dVarN2);
        jVarE.f8810f = cVar2;
        Z5.c cVar3 = this.f20382L.f8822h;
        d dVarN3 = Yb.l.N(i7);
        jVarE.f8808d = dVarN3;
        j.b(dVarN3);
        jVarE.f8812h = cVar3;
        Z5.c cVar4 = this.f20382L.f8821g;
        d dVarN4 = Yb.l.N(i7);
        jVarE.f8807c = dVarN4;
        j.b(dVarN4);
        jVarE.f8811g = cVar4;
        this.f20382L = jVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i7) {
        if (this.f20416m0 != i7) {
            this.f20416m0 = i7;
            x();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f20413k0 = colorStateList.getDefaultColor();
            this.f20428s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f20416m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f20416m0 != colorStateList.getDefaultColor()) {
            this.f20416m0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f20418n0 != colorStateList) {
            this.f20418n0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i7) {
        this.f20388R = i7;
        x();
    }

    public void setBoxStrokeWidthFocused(int i7) {
        this.f20389S = i7;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i7) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i7));
    }

    public void setBoxStrokeWidthResource(int i7) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public void setCounterEnabled(boolean z3) {
        if (this.k != z3) {
            q qVar = this.j;
            if (z3) {
                C3961e0 c3961e0 = new C3961e0(getContext(), null);
                this.f20419o = c3961e0;
                c3961e0.setId(com.formal.shortsky.R.id.textinput_counter);
                Typeface typeface = this.f20397b0;
                if (typeface != null) {
                    this.f20419o.setTypeface(typeface);
                }
                this.f20419o.setMaxLines(1);
                qVar.a(this.f20419o, 2);
                ((ViewGroup.MarginLayoutParams) this.f20419o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.formal.shortsky.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f20419o != null) {
                    EditText editText = this.f20400d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                qVar.g(this.f20419o, 2);
                this.f20419o = null;
            }
            this.k = z3;
        }
    }

    public void setCounterMaxLength(int i7) {
        if (this.f20414l != i7) {
            if (i7 > 0) {
                this.f20414l = i7;
            } else {
                this.f20414l = -1;
            }
            if (!this.k || this.f20419o == null) {
                return;
            }
            EditText editText = this.f20400d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i7) {
        if (this.f20421p != i7) {
            this.f20421p = i7;
            o();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f20441z != colorStateList) {
            this.f20441z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i7) {
        if (this.f20423q != i7) {
            this.f20423q = i7;
            o();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f20439y != colorStateList) {
            this.f20439y = colorStateList;
            o();
        }
    }

    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.f20370A != colorStateList) {
            this.f20370A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.f20372B != colorStateList) {
            this.f20372B = colorStateList;
            if (m() || (this.f20419o != null && this.f20415m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f20411i0 = colorStateList;
        this.f20412j0 = colorStateList;
        if (this.f20400d != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        k(this, z3);
        super.setEnabled(z3);
    }

    public void setEndIconActivated(boolean z3) {
        this.f20398c.f31084g.setActivated(z3);
    }

    public void setEndIconCheckable(boolean z3) {
        this.f20398c.f31084g.setCheckable(z3);
    }

    public void setEndIconContentDescription(int i7) {
        m mVar = this.f20398c;
        CharSequence text = i7 != 0 ? mVar.getResources().getText(i7) : null;
        CheckableImageButton checkableImageButton = mVar.f31084g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i7) {
        m mVar = this.f20398c;
        Drawable drawableO = i7 != 0 ? AbstractC4550a.o(mVar.getContext(), i7) : null;
        CheckableImageButton checkableImageButton = mVar.f31084g;
        checkableImageButton.setImageDrawable(drawableO);
        if (drawableO != null) {
            ColorStateList colorStateList = mVar.k;
            PorterDuff.Mode mode = mVar.f31087l;
            TextInputLayout textInputLayout = mVar.f31078a;
            u0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            u0.E(textInputLayout, checkableImageButton, mVar.k);
        }
    }

    public void setEndIconMinSize(int i7) {
        m mVar = this.f20398c;
        if (i7 < 0) {
            mVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i7 != mVar.f31088m) {
            mVar.f31088m = i7;
            CheckableImageButton checkableImageButton = mVar.f31084g;
            checkableImageButton.setMinimumWidth(i7);
            checkableImageButton.setMinimumHeight(i7);
            CheckableImageButton checkableImageButton2 = mVar.f31080c;
            checkableImageButton2.setMinimumWidth(i7);
            checkableImageButton2.setMinimumHeight(i7);
        }
    }

    public void setEndIconMode(int i7) {
        this.f20398c.g(i7);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        m mVar = this.f20398c;
        View.OnLongClickListener onLongClickListener = mVar.f31090o;
        CheckableImageButton checkableImageButton = mVar.f31084g;
        checkableImageButton.setOnClickListener(onClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        m mVar = this.f20398c;
        mVar.f31090o = onLongClickListener;
        CheckableImageButton checkableImageButton = mVar.f31084g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        m mVar = this.f20398c;
        mVar.f31089n = scaleType;
        mVar.f31084g.setScaleType(scaleType);
        mVar.f31080c.setScaleType(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        m mVar = this.f20398c;
        if (mVar.k != colorStateList) {
            mVar.k = colorStateList;
            u0.c(mVar.f31078a, mVar.f31084g, colorStateList, mVar.f31087l);
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        m mVar = this.f20398c;
        if (mVar.f31087l != mode) {
            mVar.f31087l = mode;
            u0.c(mVar.f31078a, mVar.f31084g, mVar.k, mode);
        }
    }

    public void setEndIconVisible(boolean z3) {
        this.f20398c.h(z3);
    }

    public void setError(@Nullable CharSequence charSequence) {
        q qVar = this.j;
        if (!qVar.f31124q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            qVar.f();
            return;
        }
        qVar.c();
        qVar.f31123p = charSequence;
        qVar.f31125r.setText(charSequence);
        int i7 = qVar.f31121n;
        if (i7 != 1) {
            qVar.f31122o = 1;
        }
        qVar.i(i7, qVar.f31122o, qVar.h(qVar.f31125r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i7) {
        q qVar = this.j;
        qVar.f31127t = i7;
        C3961e0 c3961e0 = qVar.f31125r;
        if (c3961e0 != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            c3961e0.setAccessibilityLiveRegion(i7);
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        q qVar = this.j;
        qVar.f31126s = charSequence;
        C3961e0 c3961e0 = qVar.f31125r;
        if (c3961e0 != null) {
            c3961e0.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z3) {
        q qVar = this.j;
        if (qVar.f31124q == z3) {
            return;
        }
        qVar.c();
        TextInputLayout textInputLayout = qVar.f31117h;
        if (z3) {
            C3961e0 c3961e0 = new C3961e0(qVar.f31116g, null);
            qVar.f31125r = c3961e0;
            c3961e0.setId(com.formal.shortsky.R.id.textinput_error);
            qVar.f31125r.setTextAlignment(5);
            Typeface typeface = qVar.f31109B;
            if (typeface != null) {
                qVar.f31125r.setTypeface(typeface);
            }
            int i7 = qVar.f31128u;
            qVar.f31128u = i7;
            C3961e0 c3961e02 = qVar.f31125r;
            if (c3961e02 != null) {
                textInputLayout.l(c3961e02, i7);
            }
            ColorStateList colorStateList = qVar.f31129v;
            qVar.f31129v = colorStateList;
            C3961e0 c3961e03 = qVar.f31125r;
            if (c3961e03 != null && colorStateList != null) {
                c3961e03.setTextColor(colorStateList);
            }
            CharSequence charSequence = qVar.f31126s;
            qVar.f31126s = charSequence;
            C3961e0 c3961e04 = qVar.f31125r;
            if (c3961e04 != null) {
                c3961e04.setContentDescription(charSequence);
            }
            int i9 = qVar.f31127t;
            qVar.f31127t = i9;
            C3961e0 c3961e05 = qVar.f31125r;
            if (c3961e05 != null) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                c3961e05.setAccessibilityLiveRegion(i9);
            }
            qVar.f31125r.setVisibility(4);
            qVar.a(qVar.f31125r, 0);
        } else {
            qVar.f();
            qVar.g(qVar.f31125r, 0);
            qVar.f31125r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        qVar.f31124q = z3;
    }

    public void setErrorIconDrawable(int i7) {
        m mVar = this.f20398c;
        mVar.i(i7 != 0 ? AbstractC4550a.o(mVar.getContext(), i7) : null);
        u0.E(mVar.f31078a, mVar.f31080c, mVar.f31081d);
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        m mVar = this.f20398c;
        CheckableImageButton checkableImageButton = mVar.f31080c;
        View.OnLongClickListener onLongClickListener = mVar.f31083f;
        checkableImageButton.setOnClickListener(onClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        m mVar = this.f20398c;
        mVar.f31083f = onLongClickListener;
        CheckableImageButton checkableImageButton = mVar.f31080c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        m mVar = this.f20398c;
        if (mVar.f31081d != colorStateList) {
            mVar.f31081d = colorStateList;
            u0.c(mVar.f31078a, mVar.f31080c, colorStateList, mVar.f31082e);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        m mVar = this.f20398c;
        if (mVar.f31082e != mode) {
            mVar.f31082e = mode;
            u0.c(mVar.f31078a, mVar.f31080c, mVar.f31081d, mode);
        }
    }

    public void setErrorTextAppearance(int i7) {
        q qVar = this.j;
        qVar.f31128u = i7;
        C3961e0 c3961e0 = qVar.f31125r;
        if (c3961e0 != null) {
            qVar.f31117h.l(c3961e0, i7);
        }
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        q qVar = this.j;
        qVar.f31129v = colorStateList;
        C3961e0 c3961e0 = qVar.f31125r;
        if (c3961e0 == null || colorStateList == null) {
            return;
        }
        c3961e0.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z3) {
        if (this.f20436w0 != z3) {
            this.f20436w0 = z3;
            u(false, false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        q qVar = this.j;
        if (zIsEmpty) {
            if (qVar.f31131x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!qVar.f31131x) {
            setHelperTextEnabled(true);
        }
        qVar.c();
        qVar.f31130w = charSequence;
        qVar.f31132y.setText(charSequence);
        int i7 = qVar.f31121n;
        if (i7 != 2) {
            qVar.f31122o = 2;
        }
        qVar.i(i7, qVar.f31122o, qVar.h(qVar.f31132y, charSequence));
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        q qVar = this.j;
        qVar.f31108A = colorStateList;
        C3961e0 c3961e0 = qVar.f31132y;
        if (c3961e0 == null || colorStateList == null) {
            return;
        }
        c3961e0.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z3) {
        q qVar = this.j;
        if (qVar.f31131x == z3) {
            return;
        }
        qVar.c();
        if (z3) {
            C3961e0 c3961e0 = new C3961e0(qVar.f31116g, null);
            qVar.f31132y = c3961e0;
            c3961e0.setId(com.formal.shortsky.R.id.textinput_helper_text);
            qVar.f31132y.setTextAlignment(5);
            Typeface typeface = qVar.f31109B;
            if (typeface != null) {
                qVar.f31132y.setTypeface(typeface);
            }
            qVar.f31132y.setVisibility(4);
            qVar.f31132y.setAccessibilityLiveRegion(1);
            int i7 = qVar.f31133z;
            qVar.f31133z = i7;
            C3961e0 c3961e02 = qVar.f31132y;
            if (c3961e02 != null) {
                c3961e02.setTextAppearance(i7);
            }
            ColorStateList colorStateList = qVar.f31108A;
            qVar.f31108A = colorStateList;
            C3961e0 c3961e03 = qVar.f31132y;
            if (c3961e03 != null && colorStateList != null) {
                c3961e03.setTextColor(colorStateList);
            }
            qVar.a(qVar.f31132y, 1);
            qVar.f31132y.setAccessibilityDelegate(new d6.p(qVar));
        } else {
            qVar.c();
            int i9 = qVar.f31121n;
            if (i9 == 2) {
                qVar.f31122o = 0;
            }
            qVar.i(i9, qVar.f31122o, qVar.h(qVar.f31132y, ""));
            qVar.g(qVar.f31132y, 1);
            qVar.f31132y = null;
            TextInputLayout textInputLayout = qVar.f31117h;
            textInputLayout.r();
            textInputLayout.x();
        }
        qVar.f31131x = z3;
    }

    public void setHelperTextTextAppearance(int i7) {
        q qVar = this.j;
        qVar.f31133z = i7;
        C3961e0 c3961e0 = qVar.f31132y;
        if (c3961e0 != null) {
            c3961e0.setTextAppearance(i7);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f20374C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z3) {
        this.f20438x0 = z3;
    }

    public void setHintEnabled(boolean z3) {
        if (z3 != this.f20374C) {
            this.f20374C = z3;
            if (z3) {
                CharSequence hint = this.f20400d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f20375D)) {
                        setHint(hint);
                    }
                    this.f20400d.setHint((CharSequence) null);
                }
                this.f20376E = true;
            } else {
                this.f20376E = false;
                if (!TextUtils.isEmpty(this.f20375D) && TextUtils.isEmpty(this.f20400d.getHint())) {
                    this.f20400d.setHint(this.f20375D);
                }
                setHintInternal(null);
            }
            if (this.f20400d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i7) {
        b bVar = this.f20434v0;
        TextInputLayout textInputLayout = bVar.f6989a;
        W5.d dVar = new W5.d(textInputLayout.getContext(), i7);
        ColorStateList colorStateList = dVar.j;
        if (colorStateList != null) {
            bVar.k = colorStateList;
        }
        float f5 = dVar.k;
        if (f5 != 0.0f) {
            bVar.f7003i = f5;
        }
        ColorStateList colorStateList2 = dVar.f8109a;
        if (colorStateList2 != null) {
            bVar.f6983U = colorStateList2;
        }
        bVar.f6981S = dVar.f8113e;
        bVar.f6982T = dVar.f8114f;
        bVar.f6980R = dVar.f8115g;
        bVar.f6984V = dVar.f8117i;
        W5.a aVar = bVar.f7017y;
        if (aVar != null) {
            aVar.f8102f = true;
        }
        V6.c cVar = new V6.c(bVar, 19);
        dVar.a();
        bVar.f7017y = new W5.a(cVar, dVar.f8120n);
        dVar.c(textInputLayout.getContext(), bVar.f7017y);
        bVar.h(false);
        this.f20412j0 = bVar.k;
        if (this.f20400d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f20412j0 != colorStateList) {
            if (this.f20411i0 == null) {
                b bVar = this.f20434v0;
                if (bVar.k != colorStateList) {
                    bVar.k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f20412j0 = colorStateList;
            if (this.f20400d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull z zVar) {
        this.f20417n = zVar;
    }

    public void setMaxEms(int i7) {
        this.f20406g = i7;
        EditText editText = this.f20400d;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxEms(i7);
    }

    public void setMaxWidth(int i7) {
        this.f20410i = i7;
        EditText editText = this.f20400d;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxWidth(i7);
    }

    public void setMaxWidthResource(int i7) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    public void setMinEms(int i7) {
        this.f20404f = i7;
        EditText editText = this.f20400d;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinEms(i7);
    }

    public void setMinWidth(int i7) {
        this.f20408h = i7;
        EditText editText = this.f20400d;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinWidth(i7);
    }

    public void setMinWidthResource(int i7) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i7) {
        m mVar = this.f20398c;
        mVar.f31084g.setContentDescription(i7 != 0 ? mVar.getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i7) {
        m mVar = this.f20398c;
        mVar.f31084g.setImageDrawable(i7 != 0 ? AbstractC4550a.o(mVar.getContext(), i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z3) {
        m mVar = this.f20398c;
        if (z3 && mVar.f31086i != 1) {
            mVar.g(1);
        } else if (z3) {
            mVar.getClass();
        } else {
            mVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        m mVar = this.f20398c;
        mVar.k = colorStateList;
        u0.c(mVar.f31078a, mVar.f31084g, colorStateList, mVar.f31087l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        m mVar = this.f20398c;
        mVar.f31087l = mode;
        u0.c(mVar.f31078a, mVar.f31084g, mVar.k, mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.f20429t == null) {
            C3961e0 c3961e0 = new C3961e0(getContext(), null);
            this.f20429t = c3961e0;
            c3961e0.setId(com.formal.shortsky.R.id.textinput_placeholder);
            this.f20429t.setImportantForAccessibility(2);
            C0803g c0803gD = d();
            this.f20435w = c0803gD;
            c0803gD.setStartDelay(67L);
            this.f20437x = d();
            setPlaceholderTextAppearance(this.f20433v);
            setPlaceholderTextColor(this.f20431u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f20427s) {
                setPlaceholderTextEnabled(true);
            }
            this.f20425r = charSequence;
        }
        EditText editText = this.f20400d;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i7) {
        this.f20433v = i7;
        C3961e0 c3961e0 = this.f20429t;
        if (c3961e0 != null) {
            c3961e0.setTextAppearance(i7);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.f20431u != colorStateList) {
            this.f20431u = colorStateList;
            C3961e0 c3961e0 = this.f20429t;
            if (c3961e0 == null || colorStateList == null) {
                return;
            }
            c3961e0.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        v vVar = this.f20396b;
        vVar.getClass();
        vVar.f31150c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        vVar.f31149b.setText(charSequence);
        vVar.e();
    }

    public void setPrefixTextAppearance(int i7) {
        this.f20396b.f31149b.setTextAppearance(i7);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f20396b.f31149b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull k kVar) {
        g gVar = this.f20377F;
        if (gVar == null || gVar.f8783a.f8768a == kVar) {
            return;
        }
        this.f20382L = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z3) {
        this.f20396b.f31151d.setCheckable(z3);
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f20396b.f31151d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i7) {
        setStartIconDrawable(i7 != 0 ? AbstractC4550a.o(getContext(), i7) : null);
    }

    public void setStartIconMinSize(int i7) {
        v vVar = this.f20396b;
        if (i7 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i7 != vVar.f31154g) {
            vVar.f31154g = i7;
            CheckableImageButton checkableImageButton = vVar.f31151d;
            checkableImageButton.setMinimumWidth(i7);
            checkableImageButton.setMinimumHeight(i7);
        }
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        v vVar = this.f20396b;
        View.OnLongClickListener onLongClickListener = vVar.f31156i;
        CheckableImageButton checkableImageButton = vVar.f31151d;
        checkableImageButton.setOnClickListener(onClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        v vVar = this.f20396b;
        vVar.f31156i = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f31151d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u0.G(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        v vVar = this.f20396b;
        vVar.f31155h = scaleType;
        vVar.f31151d.setScaleType(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        v vVar = this.f20396b;
        if (vVar.f31152e != colorStateList) {
            vVar.f31152e = colorStateList;
            u0.c(vVar.f31148a, vVar.f31151d, colorStateList, vVar.f31153f);
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        v vVar = this.f20396b;
        if (vVar.f31153f != mode) {
            vVar.f31153f = mode;
            u0.c(vVar.f31148a, vVar.f31151d, vVar.f31152e, mode);
        }
    }

    public void setStartIconVisible(boolean z3) {
        this.f20396b.c(z3);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        m mVar = this.f20398c;
        mVar.getClass();
        mVar.f31091p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        mVar.f31092q.setText(charSequence);
        mVar.n();
    }

    public void setSuffixTextAppearance(int i7) {
        this.f20398c.f31092q.setTextAppearance(i7);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f20398c.f31092q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable y yVar) {
        EditText editText = this.f20400d;
        if (editText != null) {
            AbstractC0561e0.p(editText, yVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f20397b0) {
            this.f20397b0 = typeface;
            this.f20434v0.m(typeface);
            q qVar = this.j;
            if (typeface != qVar.f31109B) {
                qVar.f31109B = typeface;
                C3961e0 c3961e0 = qVar.f31125r;
                if (c3961e0 != null) {
                    c3961e0.setTypeface(typeface);
                }
                C3961e0 c3961e02 = qVar.f31132y;
                if (c3961e02 != null) {
                    c3961e02.setTypeface(typeface);
                }
            }
            C3961e0 c3961e03 = this.f20419o;
            if (c3961e03 != null) {
                c3961e03.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f20385O != 1) {
            FrameLayout frameLayout = this.f20394a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z3, boolean z7) {
        ColorStateList colorStateList;
        C3961e0 c3961e0;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f20400d;
        boolean z10 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f20400d;
        boolean z11 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f20411i0;
        b bVar = this.f20434v0;
        if (colorStateList2 != null) {
            bVar.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f20411i0;
            bVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f20428s0) : this.f20428s0));
        } else if (m()) {
            C3961e0 c3961e02 = this.j.f31125r;
            bVar.i(c3961e02 != null ? c3961e02.getTextColors() : null);
        } else if (this.f20415m && (c3961e0 = this.f20419o) != null) {
            bVar.i(c3961e0.getTextColors());
        } else if (z11 && (colorStateList = this.f20412j0) != null && bVar.k != colorStateList) {
            bVar.k = colorStateList;
            bVar.h(false);
        }
        m mVar = this.f20398c;
        v vVar = this.f20396b;
        if (z10 || !this.f20436w0 || (isEnabled() && z11)) {
            if (z7 || this.f20432u0) {
                ValueAnimator valueAnimator = this.f20440y0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f20440y0.cancel();
                }
                if (z3 && this.f20438x0) {
                    a(1.0f);
                } else {
                    bVar.k(1.0f);
                }
                this.f20432u0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f20400d;
                v(editText3 != null ? editText3.getText() : null);
                vVar.j = false;
                vVar.e();
                mVar.f31093r = false;
                mVar.n();
                return;
            }
            return;
        }
        if (z7 || !this.f20432u0) {
            ValueAnimator valueAnimator2 = this.f20440y0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f20440y0.cancel();
            }
            if (z3 && this.f20438x0) {
                a(0.0f);
            } else {
                bVar.k(0.0f);
            }
            if (e() && !((C3322g) this.f20377F).f31060y.f31058q.isEmpty() && e()) {
                ((C3322g) this.f20377F).o(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f20432u0 = true;
            C3961e0 c3961e03 = this.f20429t;
            if (c3961e03 != null && this.f20427s) {
                c3961e03.setText((CharSequence) null);
                B.a(this.f20394a, this.f20437x);
                this.f20429t.setVisibility(4);
            }
            vVar.j = true;
            vVar.e();
            mVar.f31093r = true;
            mVar.n();
        }
    }

    public final void v(Editable editable) {
        ((l) this.f20417n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f20394a;
        if (length != 0 || this.f20432u0) {
            C3961e0 c3961e0 = this.f20429t;
            if (c3961e0 == null || !this.f20427s) {
                return;
            }
            c3961e0.setText((CharSequence) null);
            B.a(frameLayout, this.f20437x);
            this.f20429t.setVisibility(4);
            return;
        }
        if (this.f20429t == null || !this.f20427s || TextUtils.isEmpty(this.f20425r)) {
            return;
        }
        this.f20429t.setText(this.f20425r);
        B.a(frameLayout, this.f20435w);
        this.f20429t.setVisibility(0);
        this.f20429t.bringToFront();
        announceForAccessibility(this.f20425r);
    }

    public final void w(boolean z3, boolean z7) {
        int defaultColor = this.f20418n0.getDefaultColor();
        int colorForState = this.f20418n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f20418n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z3) {
            this.f20390T = colorForState2;
        } else if (z7) {
            this.f20390T = colorForState;
        } else {
            this.f20390T = defaultColor;
        }
    }

    public final void x() {
        C3961e0 c3961e0;
        EditText editText;
        EditText editText2;
        if (this.f20377F == null || this.f20385O == 0) {
            return;
        }
        boolean z3 = false;
        boolean z7 = isFocused() || ((editText2 = this.f20400d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f20400d) != null && editText.isHovered())) {
            z3 = true;
        }
        if (!isEnabled()) {
            this.f20390T = this.f20428s0;
        } else if (m()) {
            if (this.f20418n0 != null) {
                w(z7, z3);
            } else {
                this.f20390T = getErrorCurrentTextColors();
            }
        } else if (!this.f20415m || (c3961e0 = this.f20419o) == null) {
            if (z7) {
                this.f20390T = this.f20416m0;
            } else if (z3) {
                this.f20390T = this.l0;
            } else {
                this.f20390T = this.f20413k0;
            }
        } else if (this.f20418n0 != null) {
            w(z7, z3);
        } else {
            this.f20390T = c3961e0.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        m mVar = this.f20398c;
        mVar.l();
        CheckableImageButton checkableImageButton = mVar.f31080c;
        ColorStateList colorStateList = mVar.f31081d;
        TextInputLayout textInputLayout = mVar.f31078a;
        u0.E(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = mVar.k;
        CheckableImageButton checkableImageButton2 = mVar.f31084g;
        u0.E(textInputLayout, checkableImageButton2, colorStateList2);
        if (mVar.b() instanceof d6.i) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                u0.c(textInputLayout, checkableImageButton2, mVar.k, mVar.f31087l);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                F.a.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        v vVar = this.f20396b;
        u0.E(vVar.f31148a, vVar.f31151d, vVar.f31152e);
        if (this.f20385O == 2) {
            int i7 = this.f20387Q;
            if (z7 && isEnabled()) {
                this.f20387Q = this.f20389S;
            } else {
                this.f20387Q = this.f20388R;
            }
            if (this.f20387Q != i7 && e() && !this.f20432u0) {
                if (e()) {
                    ((C3322g) this.f20377F).o(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f20385O == 1) {
            if (!isEnabled()) {
                this.f20391U = this.f20422p0;
            } else if (z3 && !z7) {
                this.f20391U = this.f20426r0;
            } else if (z7) {
                this.f20391U = this.f20424q0;
            } else {
                this.f20391U = this.f20420o0;
            }
        }
        b();
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.f20396b.b(drawable);
    }

    public void setHint(int i7) {
        setHint(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setStartIconContentDescription(int i7) {
        setStartIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f20398c.f31084g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f20398c.f31084g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.f20398c.i(drawable);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f20398c.f31084g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        m mVar = this.f20398c;
        CheckableImageButton checkableImageButton = mVar.f31084g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = mVar.k;
            PorterDuff.Mode mode = mVar.f31087l;
            TextInputLayout textInputLayout = mVar.f31078a;
            u0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            u0.E(textInputLayout, checkableImageButton, mVar.k);
        }
    }
}
