package M;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class E0 extends D0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E.d f5467m;

    public E0(L0 l0, WindowInsets windowInsets) {
        super(l0, windowInsets);
        this.f5467m = null;
    }

    @Override // M.J0
    public L0 b() {
        return L0.h(null, this.f5462c.consumeStableInsets());
    }

    @Override // M.J0
    public L0 c() {
        return L0.h(null, this.f5462c.consumeSystemWindowInsets());
    }

    @Override // M.J0
    public final E.d i() {
        if (this.f5467m == null) {
            WindowInsets windowInsets = this.f5462c;
            this.f5467m = E.d.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f5467m;
    }

    @Override // M.J0
    public boolean n() {
        return this.f5462c.isConsumed();
    }

    @Override // M.J0
    public void t(E.d dVar) {
        this.f5467m = dVar;
    }

    public E0(L0 l0, E0 e02) {
        super(l0, e02);
        this.f5467m = null;
        this.f5467m = e02.f5467m;
    }
}
