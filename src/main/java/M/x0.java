package M;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w0 f5576a;

    public x0(int i7, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5576a = new v0(A0.q.j(i7, interpolator, j));
        } else {
            this.f5576a = new t0(i7, interpolator, j);
        }
    }
}
