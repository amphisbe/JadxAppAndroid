package d6;

import M.AbstractC0561e0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import n.C3961e0;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f31108A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f31109B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f31113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f31114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f31115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f31116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f31117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f31118i;
    public int j;
    public FrameLayout k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f31119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f31120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f31121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f31122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f31123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f31124q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C3961e0 f31125r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f31126s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f31127t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f31128u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f31129v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f31130w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f31131x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C3961e0 f31132y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f31133z;

    public q(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f31116g = context;
        this.f31117h = textInputLayout;
        this.f31120m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f31110a = AbstractC3777b.x(context, R.attr.motionDurationShort4, 217);
        this.f31111b = AbstractC3777b.x(context, R.attr.motionDurationMedium4, 167);
        this.f31112c = AbstractC3777b.x(context, R.attr.motionDurationShort4, 167);
        this.f31113d = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, D5.a.f1468d);
        LinearInterpolator linearInterpolator = D5.a.f1465a;
        this.f31114e = AbstractC3777b.y(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f31115f = AbstractC3777b.y(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(C3961e0 c3961e0, int i7) {
        if (this.f31118i == null && this.k == null) {
            Context context = this.f31116g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f31118i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f31118i;
            TextInputLayout textInputLayout = this.f31117h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.k = new FrameLayout(context);
            this.f31118i.addView(this.k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i7 == 0 || i7 == 1) {
            this.k.setVisibility(0);
            this.k.addView(c3961e0);
        } else {
            this.f31118i.addView(c3961e0, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f31118i.setVisibility(0);
        this.j++;
    }

    public final void b() {
        if (this.f31118i != null) {
            TextInputLayout textInputLayout = this.f31117h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f31116g;
                boolean zW = AbstractC4550a.w(context);
                LinearLayout linearLayout = this.f31118i;
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                int paddingStart = editText.getPaddingStart();
                if (zW) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zW) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zW) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f31119l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z3, C3961e0 c3961e0, int i7, int i9, int i10) {
        if (c3961e0 == null || !z3) {
            return;
        }
        if (i7 == i10 || i7 == i9) {
            boolean z7 = i10 == i7;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c3961e0, (Property<C3961e0, Float>) View.ALPHA, z7 ? 1.0f : 0.0f);
            int i11 = this.f31112c;
            objectAnimatorOfFloat.setDuration(z7 ? this.f31111b : i11);
            objectAnimatorOfFloat.setInterpolator(z7 ? this.f31114e : this.f31115f);
            if (i7 == i10 && i9 != 0) {
                objectAnimatorOfFloat.setStartDelay(i11);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i10 != i7 || i9 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c3961e0, (Property<C3961e0, Float>) View.TRANSLATION_Y, -this.f31120m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f31110a);
            objectAnimatorOfFloat2.setInterpolator(this.f31113d);
            objectAnimatorOfFloat2.setStartDelay(i11);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i7) {
        if (i7 == 1) {
            return this.f31125r;
        }
        if (i7 != 2) {
            return null;
        }
        return this.f31132y;
    }

    public final void f() {
        this.f31123p = null;
        c();
        if (this.f31121n == 1) {
            if (!this.f31131x || TextUtils.isEmpty(this.f31130w)) {
                this.f31122o = 0;
            } else {
                this.f31122o = 2;
            }
        }
        i(this.f31121n, this.f31122o, h(this.f31125r, ""));
    }

    public final void g(C3961e0 c3961e0, int i7) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f31118i;
        if (linearLayout == null) {
            return;
        }
        if ((i7 == 0 || i7 == 1) && (frameLayout = this.k) != null) {
            frameLayout.removeView(c3961e0);
        } else {
            linearLayout.removeView(c3961e0);
        }
        int i9 = this.j - 1;
        this.j = i9;
        LinearLayout linearLayout2 = this.f31118i;
        if (i9 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(C3961e0 c3961e0, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        TextInputLayout textInputLayout = this.f31117h;
        return textInputLayout.isLaidOut() && textInputLayout.isEnabled() && !(this.f31122o == this.f31121n && c3961e0 != null && TextUtils.equals(c3961e0.getText(), charSequence));
    }

    public final void i(int i7, int i9, boolean z3) {
        TextView textViewE;
        TextView textViewE2;
        if (i7 == i9) {
            return;
        }
        if (z3) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f31119l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f31131x, this.f31132y, 2, i7, i9);
            d(arrayList, this.f31124q, this.f31125r, 1, i7, i9);
            int size = arrayList.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Animator animator = (Animator) arrayList.get(i10);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            animatorSet.addListener(new o(this, i9, e(i7), i7, e(i9)));
            animatorSet.start();
        } else if (i7 != i9) {
            if (i9 != 0 && (textViewE2 = e(i9)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i7 != 0 && (textViewE = e(i7)) != null) {
                textViewE.setVisibility(4);
                if (i7 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f31121n = i9;
        }
        TextInputLayout textInputLayout = this.f31117h;
        textInputLayout.r();
        textInputLayout.u(z3, false);
        textInputLayout.x();
    }
}
