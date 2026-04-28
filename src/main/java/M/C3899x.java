package m;

import M.AbstractC0561e0;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.formal.shortsky.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3899x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MenuC3888m f34433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f34436e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC3900y f34439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AbstractC3896u f34440i;
    public C3897v j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34437f = 8388611;
    public final C3897v k = new C3897v(this);

    public C3899x(int i7, Context context, View view, MenuC3888m menuC3888m, boolean z3) {
        this.f34432a = context;
        this.f34433b = menuC3888m;
        this.f34436e = view;
        this.f34434c = z3;
        this.f34435d = i7;
    }

    public final AbstractC3896u a() {
        AbstractC3896u viewOnKeyListenerC3874E;
        if (this.f34440i == null) {
            Context context = this.f34432a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            AbstractC3898w.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC3874E = new ViewOnKeyListenerC3882g(context, this.f34436e, this.f34435d, this.f34434c);
            } else {
                View view = this.f34436e;
                Context context2 = this.f34432a;
                boolean z3 = this.f34434c;
                viewOnKeyListenerC3874E = new ViewOnKeyListenerC3874E(this.f34435d, context2, view, this.f34433b, z3);
            }
            viewOnKeyListenerC3874E.j(this.f34433b);
            viewOnKeyListenerC3874E.q(this.k);
            viewOnKeyListenerC3874E.l(this.f34436e);
            viewOnKeyListenerC3874E.d(this.f34439h);
            viewOnKeyListenerC3874E.n(this.f34438g);
            viewOnKeyListenerC3874E.o(this.f34437f);
            this.f34440i = viewOnKeyListenerC3874E;
        }
        return this.f34440i;
    }

    public final boolean b() {
        AbstractC3896u abstractC3896u = this.f34440i;
        return abstractC3896u != null && abstractC3896u.b();
    }

    public void c() {
        this.f34440i = null;
        C3897v c3897v = this.j;
        if (c3897v != null) {
            c3897v.onDismiss();
        }
    }

    public final void d(int i7, int i9, boolean z3, boolean z7) {
        AbstractC3896u abstractC3896uA = a();
        abstractC3896uA.r(z7);
        if (z3) {
            int i10 = this.f34437f;
            View view = this.f34436e;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if ((Gravity.getAbsoluteGravity(i10, view.getLayoutDirection()) & 7) == 5) {
                i7 -= this.f34436e.getWidth();
            }
            abstractC3896uA.p(i7);
            abstractC3896uA.s(i9);
            int i11 = (int) ((this.f34432a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC3896uA.f34430a = new Rect(i7 - i11, i9 - i11, i7 + i11, i9 + i11);
        }
        abstractC3896uA.show();
    }
}
