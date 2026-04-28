package E5;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import z.AbstractC4735c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends AbstractC4735c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f2361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2362b = 0;

    public g() {
    }

    @Override // z.AbstractC4735c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        x(coordinatorLayout, view, i7);
        if (this.f2361a == null) {
            this.f2361a = new h(view);
        }
        h hVar = this.f2361a;
        View view2 = (View) hVar.f2366d;
        hVar.f2363a = view2.getTop();
        hVar.f2364b = view2.getLeft();
        this.f2361a.a();
        int i9 = this.f2362b;
        if (i9 == 0) {
            return true;
        }
        h hVar2 = this.f2361a;
        if (hVar2.f2365c != i9) {
            hVar2.f2365c = i9;
            hVar2.a();
        }
        this.f2362b = 0;
        return true;
    }

    public final int w() {
        h hVar = this.f2361a;
        if (hVar != null) {
            return hVar.f2365c;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i7) {
        coordinatorLayout.q(i7, view);
    }

    public g(int i7) {
    }
}
