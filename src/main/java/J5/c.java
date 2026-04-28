package J5;

import M.AbstractC0561e0;
import Z5.f;
import Z5.g;
import Z5.k;
import Z5.v;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.formal.shortsky.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f4397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f4398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f4405i;
    public ColorStateList j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f4407m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4411q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f4413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4414t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4408n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4409o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4410p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4412r = true;

    public c(MaterialButton materialButton, k kVar) {
        this.f4397a = materialButton;
        this.f4398b = kVar;
    }

    public final v a() {
        RippleDrawable rippleDrawable = this.f4413s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4413s.getNumberOfLayers() > 2 ? (v) this.f4413s.getDrawable(2) : (v) this.f4413s.getDrawable(1);
    }

    public final g b(boolean z3) {
        RippleDrawable rippleDrawable = this.f4413s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f4413s.getDrawable(0)).getDrawable()).getDrawable(!z3 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f4398b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i7, int i9) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        MaterialButton materialButton = this.f4397a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i10 = this.f4401e;
        int i11 = this.f4402f;
        this.f4402f = i9;
        this.f4401e = i7;
        if (!this.f4409o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i7) - i10, paddingEnd, (paddingBottom + i9) - i11);
    }

    public final void e() {
        g gVar = new g(this.f4398b);
        MaterialButton materialButton = this.f4397a;
        gVar.i(materialButton.getContext());
        F.a.h(gVar, this.j);
        PorterDuff.Mode mode = this.f4405i;
        if (mode != null) {
            F.a.i(gVar, mode);
        }
        float f5 = this.f4404h;
        ColorStateList colorStateList = this.k;
        gVar.f8783a.j = f5;
        gVar.invalidateSelf();
        f fVar = gVar.f8783a;
        if (fVar.f8771d != colorStateList) {
            fVar.f8771d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f4398b);
        gVar2.setTint(0);
        float f10 = this.f4404h;
        int iP = this.f4408n ? com.facebook.appevents.g.p(R.attr.colorSurface, materialButton) : 0;
        gVar2.f8783a.j = f10;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iP);
        f fVar2 = gVar2.f8783a;
        if (fVar2.f8771d != colorStateListValueOf) {
            fVar2.f8771d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f4398b);
        this.f4407m = gVar3;
        F.a.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(X5.a.b(this.f4406l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f4399c, this.f4401e, this.f4400d, this.f4402f), this.f4407m);
        this.f4413s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.j(this.f4414t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f5 = this.f4404h;
            ColorStateList colorStateList = this.k;
            gVarB.f8783a.j = f5;
            gVarB.invalidateSelf();
            f fVar = gVarB.f8783a;
            if (fVar.f8771d != colorStateList) {
                fVar.f8771d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f10 = this.f4404h;
                int iP = this.f4408n ? com.facebook.appevents.g.p(R.attr.colorSurface, this.f4397a) : 0;
                gVarB2.f8783a.j = f10;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iP);
                f fVar2 = gVarB2.f8783a;
                if (fVar2.f8771d != colorStateListValueOf) {
                    fVar2.f8771d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
