package M;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class H0 extends F0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E.d f5473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public E.d f5474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public E.d f5475p;

    public H0(L0 l0, WindowInsets windowInsets) {
        super(l0, windowInsets);
        this.f5473n = null;
        this.f5474o = null;
        this.f5475p = null;
    }

    @Override // M.J0
    public E.d h() {
        if (this.f5474o == null) {
            this.f5474o = E.d.c(this.f5462c.getMandatorySystemGestureInsets());
        }
        return this.f5474o;
    }

    @Override // M.J0
    public E.d j() {
        if (this.f5473n == null) {
            this.f5473n = E.d.c(this.f5462c.getSystemGestureInsets());
        }
        return this.f5473n;
    }

    @Override // M.J0
    public E.d l() {
        if (this.f5475p == null) {
            this.f5475p = E.d.c(this.f5462c.getTappableElementInsets());
        }
        return this.f5475p;
    }

    @Override // M.D0, M.J0
    public L0 m(int i7, int i9, int i10, int i11) {
        return L0.h(null, this.f5462c.inset(i7, i9, i10, i11));
    }

    @Override // M.E0, M.J0
    public void t(E.d dVar) {
    }

    public H0(L0 l0, H0 h02) {
        super(l0, h02);
        this.f5473n = null;
        this.f5474o = null;
        this.f5475p = null;
    }
}
