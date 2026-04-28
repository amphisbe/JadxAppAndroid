package M;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends H0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final L0 f5479q = L0.h(null, WindowInsets.CONSUMED);

    public I0(L0 l0, WindowInsets windowInsets) {
        super(l0, windowInsets);
    }

    @Override // M.D0, M.J0
    public final void d(View view) {
    }

    @Override // M.D0, M.J0
    public E.d g(int i7) {
        return E.d.c(this.f5462c.getInsets(K0.a(i7)));
    }

    @Override // M.D0, M.J0
    public boolean p(int i7) {
        return this.f5462c.isVisible(K0.a(i7));
    }

    public I0(L0 l0, I0 i02) {
        super(l0, i02);
    }
}
