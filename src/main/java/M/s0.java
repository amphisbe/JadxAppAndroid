package M;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.n f5557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L0 f5558b;

    public s0(View view, I5.n nVar) {
        L0 l0B;
        this.f5557a = nVar;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        L0 l0A = T.a(view);
        if (l0A != null) {
            int i7 = Build.VERSION.SDK_INT;
            l0B = (i7 >= 30 ? new B0(l0A) : i7 >= 29 ? new A0(l0A) : new z0(l0A)).b();
        } else {
            l0B = null;
        }
        this.f5558b = l0B;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        J0 j02;
        if (!view.isLaidOut()) {
            this.f5558b = L0.h(view, windowInsets);
            return t0.i(view, windowInsets);
        }
        L0 l0H = L0.h(view, windowInsets);
        if (this.f5558b == null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f5558b = T.a(view);
        }
        if (this.f5558b == null) {
            this.f5558b = l0H;
            return t0.i(view, windowInsets);
        }
        I5.n nVarJ = t0.j(view);
        if (nVarJ != null && Objects.equals((WindowInsets) nVarJ.f4070c, windowInsets)) {
            return t0.i(view, windowInsets);
        }
        L0 l0 = this.f5558b;
        int i7 = 1;
        int i9 = 0;
        while (true) {
            j02 = l0H.f5489a;
            if (i7 > 256) {
                break;
            }
            if (!j02.g(i7).equals(l0.f5489a.g(i7))) {
                i9 |= i7;
            }
            i7 <<= 1;
        }
        if (i9 == 0) {
            return t0.i(view, windowInsets);
        }
        L0 l02 = this.f5558b;
        x0 x0Var = new x0(i9, (i9 & 8) != 0 ? j02.g(8).f2033d > l02.f5489a.g(8).f2033d ? t0.f5559e : t0.f5560f : t0.f5561g, 160L);
        x0Var.f5576a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(x0Var.f5576a.a());
        E.d dVarG = j02.g(i9);
        E.d dVarG2 = l02.f5489a.g(i9);
        int iMin = Math.min(dVarG.f2030a, dVarG2.f2030a);
        int i10 = dVarG.f2031b;
        int i11 = dVarG2.f2031b;
        int iMin2 = Math.min(i10, i11);
        int i12 = dVarG.f2032c;
        int i13 = dVarG2.f2032c;
        int iMin3 = Math.min(i12, i13);
        int i14 = dVarG.f2033d;
        int i15 = i9;
        int i16 = dVarG2.f2033d;
        qc.c cVar = new qc.c(16, E.d.b(iMin, iMin2, iMin3, Math.min(i14, i16)), E.d.b(Math.max(dVarG.f2030a, dVarG2.f2030a), Math.max(i10, i11), Math.max(i12, i13), Math.max(i14, i16)));
        t0.f(view, windowInsets, false);
        duration.addUpdateListener(new r0(x0Var, l0H, l02, i15, view));
        duration.addListener(new C0579n0(view, 1, x0Var));
        C.a(view, new C6.c(view, x0Var, cVar, duration));
        this.f5558b = l0H;
        return t0.i(view, windowInsets);
    }
}
