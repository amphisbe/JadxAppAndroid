package d6;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.formal.shortsky.R;
import com.google.android.material.internal.CheckableImageButton;
import com.kwai.network.a.B;
import k6.AbstractC3777b;

/* JADX INFO: renamed from: d6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3319d extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f31052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f31053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f31054i;
    public final B4.e j;
    public final ViewOnFocusChangeListenerC3316a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f31055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f31056m;

    public C3319d(m mVar) {
        super(mVar);
        this.j = new B4.e(this, 6);
        this.k = new ViewOnFocusChangeListenerC3316a(this, 0);
        this.f31050e = AbstractC3777b.x(mVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f31051f = AbstractC3777b.x(mVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f31052g = AbstractC3777b.y(mVar.getContext(), R.attr.motionEasingLinearInterpolator, D5.a.f1465a);
        this.f31053h = AbstractC3777b.y(mVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, D5.a.f1468d);
    }

    @Override // d6.n
    public final void a() {
        if (this.f31099b.f31091p != null) {
            return;
        }
        t(u());
    }

    @Override // d6.n
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // d6.n
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // d6.n
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // d6.n
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // d6.n
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // d6.n
    public final void m(EditText editText) {
        this.f31054i = editText;
        this.f31098a.setEndIconVisible(u());
    }

    @Override // d6.n
    public final void p(boolean z3) {
        if (this.f31099b.f31091p == null) {
            return;
        }
        t(z3);
    }

    @Override // d6.n
    public final void r() {
        final int i7 = 1;
        final int i9 = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f31053h);
        valueAnimatorOfFloat.setDuration(this.f31051f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d6.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3319d f31047b;

            {
                this.f31047b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        C3319d c3319d = this.f31047b;
                        c3319d.getClass();
                        c3319d.f31101d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C3319d c3319d2 = this.f31047b;
                        c3319d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c3319d2.f31101d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f31052g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f31050e;
        valueAnimatorOfFloat2.setDuration(i10);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d6.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3319d f31047b;

            {
                this.f31047b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        C3319d c3319d = this.f31047b;
                        c3319d.getClass();
                        c3319d.f31101d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C3319d c3319d2 = this.f31047b;
                        c3319d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c3319d2.f31101d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f31055l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f31055l.addListener(new C3318c(this, i9));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d6.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3319d f31047b;

            {
                this.f31047b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        C3319d c3319d = this.f31047b;
                        c3319d.getClass();
                        c3319d.f31101d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C3319d c3319d2 = this.f31047b;
                        c3319d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c3319d2.f31101d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f31056m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C3318c(this, i7));
    }

    @Override // d6.n
    public final void s() {
        EditText editText = this.f31054i;
        if (editText != null) {
            editText.post(new B(this, 28));
        }
    }

    public final void t(boolean z3) {
        boolean z7 = this.f31099b.d() == z3;
        if (z3 && !this.f31055l.isRunning()) {
            this.f31056m.cancel();
            this.f31055l.start();
            if (z7) {
                this.f31055l.end();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f31055l.cancel();
        this.f31056m.start();
        if (z7) {
            this.f31056m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f31054i;
        return editText != null && (editText.hasFocus() || this.f31101d.hasFocus()) && this.f31054i.getText().length() > 0;
    }
}
