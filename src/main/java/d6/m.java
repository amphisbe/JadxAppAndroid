package d6;

import M.AbstractC0561e0;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import m.AbstractC3879d;
import n.C3961e0;
import w2.AbstractC4550a;
import y6.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f31078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f31079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f31080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f31081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f31082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f31083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f31084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0.x f31085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f31086i;
    public final LinkedHashSet j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f31087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f31088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f31089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f31090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f31091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C3961e0 f31092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f31093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f31094s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f31095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.ss.ttvideoengine.strategy.f f31096u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f31097v;

    public m(TextInputLayout textInputLayout, a2.f fVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        int i7 = 0;
        this.f31086i = 0;
        this.j = new LinkedHashSet();
        this.f31097v = new j(this);
        k kVar = new k(this);
        this.f31095t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f31078a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f31079b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f31080c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f31084g = checkableImageButtonA2;
        A0.x xVar = new A0.x();
        xVar.f76c = new SparseArray();
        xVar.f77d = this;
        TypedArray typedArray = (TypedArray) fVar.f9077c;
        xVar.f74a = typedArray.getResourceId(28, 0);
        xVar.f75b = typedArray.getResourceId(52, 0);
        this.f31085h = xVar;
        C3961e0 c3961e0 = new C3961e0(getContext(), null);
        this.f31092q = c3961e0;
        TypedArray typedArray2 = (TypedArray) fVar.f9077c;
        if (typedArray2.hasValue(38)) {
            this.f31081d = AbstractC4550a.k(getContext(), fVar, 38);
        }
        if (typedArray2.hasValue(39)) {
            this.f31082e = R5.k.h(typedArray2.getInt(39, -1), null);
        }
        if (typedArray2.hasValue(37)) {
            i(fVar.s(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(32)) {
                this.k = AbstractC4550a.k(getContext(), fVar, 32);
            }
            if (typedArray2.hasValue(33)) {
                this.f31087l = R5.k.h(typedArray2.getInt(33, -1), null);
            }
        }
        if (typedArray2.hasValue(30)) {
            g(typedArray2.getInt(30, 0));
            if (typedArray2.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray2.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray2.getBoolean(26, true));
        } else if (typedArray2.hasValue(53)) {
            if (typedArray2.hasValue(54)) {
                this.k = AbstractC4550a.k(getContext(), fVar, 54);
            }
            if (typedArray2.hasValue(55)) {
                this.f31087l = R5.k.h(typedArray2.getInt(55, -1), null);
            }
            g(typedArray2.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray2.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f31088m) {
            this.f31088m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(31)) {
            ImageView.ScaleType scaleTypeF = u0.f(typedArray2.getInt(31, -1));
            this.f31089n = scaleTypeF;
            checkableImageButtonA2.setScaleType(scaleTypeF);
            checkableImageButtonA.setScaleType(scaleTypeF);
        }
        c3961e0.setVisibility(8);
        c3961e0.setId(R.id.textinput_suffix_text);
        c3961e0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c3961e0.setAccessibilityLiveRegion(1);
        c3961e0.setTextAppearance(typedArray2.getResourceId(72, 0));
        if (typedArray2.hasValue(73)) {
            c3961e0.setTextColor(fVar.r(73));
        }
        CharSequence text3 = typedArray2.getText(71);
        this.f31091p = TextUtils.isEmpty(text3) ? null : text3;
        c3961e0.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(c3961e0);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f20403e0.add(kVar);
        if (textInputLayout.f20400d != null) {
            kVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new l(this, i7));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i7) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i7);
        if (AbstractC4550a.w(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final n b() {
        n c3320e;
        int i7 = this.f31086i;
        A0.x xVar = this.f31085h;
        SparseArray sparseArray = (SparseArray) xVar.f76c;
        n uVar = (n) sparseArray.get(i7);
        if (uVar == null) {
            m mVar = (m) xVar.f77d;
            if (i7 == -1) {
                c3320e = new C3320e(mVar, 0);
            } else if (i7 == 0) {
                c3320e = new C3320e(mVar, 1);
            } else if (i7 == 1) {
                uVar = new u(mVar, xVar.f75b);
                sparseArray.append(i7, uVar);
            } else if (i7 == 2) {
                c3320e = new C3319d(mVar);
            } else {
                if (i7 != 3) {
                    throw new IllegalArgumentException(AbstractC3879d.k(i7, "Invalid end icon mode: "));
                }
                c3320e = new i(mVar);
            }
            uVar = c3320e;
            sparseArray.append(i7, uVar);
        }
        return uVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f31084g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return this.f31092q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f31079b.getVisibility() == 0 && this.f31084g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f31080c.getVisibility() == 0;
    }

    public final void f(boolean z3) {
        boolean z7;
        boolean zIsActivated;
        boolean z10;
        n nVarB = b();
        boolean zK = nVarB.k();
        CheckableImageButton checkableImageButton = this.f31084g;
        boolean z11 = true;
        if (!zK || (z10 = checkableImageButton.f20279d) == nVarB.l()) {
            z7 = false;
        } else {
            checkableImageButton.setChecked(!z10);
            z7 = true;
        }
        if (!(nVarB instanceof i) || (zIsActivated = checkableImageButton.isActivated()) == nVarB.j()) {
            z11 = z7;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z3 || z11) {
            u0.E(this.f31078a, checkableImageButton, this.k);
        }
    }

    public final void g(int i7) {
        if (this.f31086i == i7) {
            return;
        }
        n nVarB = b();
        com.ss.ttvideoengine.strategy.f fVar = this.f31096u;
        AccessibilityManager accessibilityManager = this.f31095t;
        if (fVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new N.b(fVar));
        }
        this.f31096u = null;
        nVarB.s();
        this.f31086i = i7;
        Iterator it = this.j.iterator();
        if (it.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it);
        }
        h(i7 != 0);
        n nVarB2 = b();
        int iD = this.f31085h.f74a;
        if (iD == 0) {
            iD = nVarB2.d();
        }
        Drawable drawableO = iD != 0 ? AbstractC4550a.o(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f31084g;
        checkableImageButton.setImageDrawable(drawableO);
        TextInputLayout textInputLayout = this.f31078a;
        if (drawableO != null) {
            u0.c(textInputLayout, checkableImageButton, this.k, this.f31087l);
            u0.E(textInputLayout, checkableImageButton, this.k);
        }
        int iC = nVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(nVarB2.k());
        if (!nVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i7);
        }
        nVarB2.r();
        com.ss.ttvideoengine.strategy.f fVarH = nVarB2.h();
        this.f31096u = fVarH;
        if (fVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new N.b(this.f31096u));
            }
        }
        View.OnClickListener onClickListenerF = nVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f31090o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        u0.G(checkableImageButton, onLongClickListener);
        EditText editText = this.f31094s;
        if (editText != null) {
            nVarB2.m(editText);
            j(nVarB2);
        }
        u0.c(textInputLayout, checkableImageButton, this.k, this.f31087l);
        f(true);
    }

    public final void h(boolean z3) {
        if (d() != z3) {
            this.f31084g.setVisibility(z3 ? 0 : 8);
            k();
            m();
            this.f31078a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f31080c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        u0.c(this.f31078a, checkableImageButton, this.f31081d, this.f31082e);
    }

    public final void j(n nVar) {
        if (this.f31094s == null) {
            return;
        }
        if (nVar.e() != null) {
            this.f31094s.setOnFocusChangeListener(nVar.e());
        }
        if (nVar.g() != null) {
            this.f31084g.setOnFocusChangeListener(nVar.g());
        }
    }

    public final void k() {
        this.f31079b.setVisibility((this.f31084g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f31091p == null || this.f31093r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f31080c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f31078a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.j.f31124q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.f31086i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f31078a;
        if (textInputLayout.f20400d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.f20400d;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f20400d.getPaddingTop();
        int paddingBottom = textInputLayout.f20400d.getPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0561e0.f5514a;
        this.f31092q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        C3961e0 c3961e0 = this.f31092q;
        int visibility = c3961e0.getVisibility();
        int i7 = (this.f31091p == null || this.f31093r) ? 8 : 0;
        if (visibility != i7) {
            b().p(i7 == 0);
        }
        k();
        c3961e0.setVisibility(i7);
        this.f31078a.q();
    }
}
