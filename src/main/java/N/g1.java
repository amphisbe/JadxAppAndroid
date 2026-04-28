package n;

import androidx.appcompat.widget.Toolbar;
import m.C3890o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f34718b;

    public /* synthetic */ g1(Toolbar toolbar, int i7) {
        this.f34717a = i7;
        this.f34718b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34717a) {
            case 0:
                i1 i1Var = this.f34718b.f9380M;
                C3890o c3890o = i1Var == null ? null : i1Var.f34742b;
                if (c3890o != null) {
                    c3890o.collapseActionView();
                }
                break;
            default:
                this.f34718b.o();
                break;
        }
    }
}
