package M;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class A0 extends C0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f5453c;

    public A0() {
        this.f5453c = E.b.e();
    }

    @Override // M.C0
    public L0 b() {
        a();
        L0 l0H = L0.h(null, this.f5453c.build());
        l0H.f5489a.q(this.f5458b);
        return l0H;
    }

    @Override // M.C0
    public void d(E.d dVar) {
        this.f5453c.setMandatorySystemGestureInsets(dVar.d());
    }

    @Override // M.C0
    public void e(E.d dVar) {
        this.f5453c.setStableInsets(dVar.d());
    }

    @Override // M.C0
    public void f(E.d dVar) {
        this.f5453c.setSystemGestureInsets(dVar.d());
    }

    @Override // M.C0
    public void g(E.d dVar) {
        this.f5453c.setSystemWindowInsets(dVar.d());
    }

    @Override // M.C0
    public void h(E.d dVar) {
        this.f5453c.setTappableElementInsets(dVar.d());
    }

    public A0(L0 l0) {
        WindowInsets.Builder builderE;
        super(l0);
        WindowInsets windowInsetsG = l0.g();
        if (windowInsetsG != null) {
            builderE = E.b.f(windowInsetsG);
        } else {
            builderE = E.b.e();
        }
        this.f5453c = builderE;
    }
}
