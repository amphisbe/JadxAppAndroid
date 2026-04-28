package d6;

import M.AbstractC0561e0;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.formal.shortsky.R;
import com.google.android.material.textfield.TextInputLayout;
import com.kwai.network.a.B;
import com.kwai.network.a.C;
import com.kwai.network.a.H;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f31064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f31065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B4.e f31066i;
    public final ViewOnFocusChangeListenerC3316a j;
    public final com.ss.ttvideoengine.strategy.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f31067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f31069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f31070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f31071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f31072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f31073r;

    public i(m mVar) {
        super(mVar);
        this.f31066i = new B4.e(this, 7);
        this.j = new ViewOnFocusChangeListenerC3316a(this, 1);
        this.k = new com.ss.ttvideoengine.strategy.f(this, 5);
        this.f31070o = Long.MAX_VALUE;
        this.f31063f = AbstractC3777b.x(mVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f31062e = AbstractC3777b.x(mVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f31064g = AbstractC3777b.y(mVar.getContext(), R.attr.motionEasingLinearInterpolator, D5.a.f1465a);
    }

    @Override // d6.n
    public final void a() {
        if (this.f31071p.isTouchExplorationEnabled() && AbstractC4550a.v(this.f31065h) && !this.f31101d.hasFocus()) {
            this.f31065h.dismissDropDown();
        }
        this.f31065h.post(new B(this, 29));
    }

    @Override // d6.n
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // d6.n
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // d6.n
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // d6.n
    public final View.OnClickListener f() {
        return this.f31066i;
    }

    @Override // d6.n
    public final com.ss.ttvideoengine.strategy.f h() {
        return this.k;
    }

    @Override // d6.n
    public final boolean i(int i7) {
        return i7 != 0;
    }

    @Override // d6.n
    public final boolean j() {
        return this.f31067l;
    }

    @Override // d6.n
    public final boolean l() {
        return this.f31069n;
    }

    @Override // d6.n
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f31065h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new C(this, 3));
        this.f31065h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: d6.h
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                i iVar = this.f31061a;
                iVar.f31068m = true;
                iVar.f31070o = System.currentTimeMillis();
                iVar.t(false);
            }
        });
        this.f31065h.setThreshold(0);
        TextInputLayout textInputLayout = this.f31098a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!AbstractC4550a.v(editText) && this.f31071p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f31101d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // d6.n
    public final void n(N.i iVar) {
        if (!AbstractC4550a.v(this.f31065h)) {
            iVar.h(Spinner.class.getName());
        }
        if (iVar.f5843a.isShowingHintText()) {
            iVar.f5843a.setHintText(null);
        }
    }

    @Override // d6.n
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.f31071p.isEnabled() || AbstractC4550a.v(this.f31065h)) {
            return;
        }
        boolean z3 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f31069n && !this.f31065h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z3) {
            u();
            this.f31068m = true;
            this.f31070o = System.currentTimeMillis();
        }
    }

    @Override // d6.n
    public final void r() {
        int i7 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f31064g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f31063f);
        valueAnimatorOfFloat.addUpdateListener(new H(this, i7));
        this.f31073r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f31062e);
        valueAnimatorOfFloat2.addUpdateListener(new H(this, i7));
        this.f31072q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new G5.a(this, 9));
        this.f31071p = (AccessibilityManager) this.f31100c.getSystemService("accessibility");
    }

    @Override // d6.n
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f31065h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f31065h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z3) {
        if (this.f31069n != z3) {
            this.f31069n = z3;
            this.f31073r.cancel();
            this.f31072q.start();
        }
    }

    public final void u() {
        if (this.f31065h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f31070o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f31068m = false;
        }
        if (this.f31068m) {
            this.f31068m = false;
            return;
        }
        t(!this.f31069n);
        if (!this.f31069n) {
            this.f31065h.dismissDropDown();
        } else {
            this.f31065h.requestFocus();
            this.f31065h.showDropDown();
        }
    }
}
