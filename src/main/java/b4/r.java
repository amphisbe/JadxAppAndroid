package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC0933q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11508v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11510u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11508v = sparseIntArray;
        sparseIntArray.put(R.id.image, 1);
        sparseIntArray.put(R.id.close, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11508v);
        super(view, (ImageView) objArrF[2], (ImageView) objArrF[1]);
        this.f11510u = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11509t = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f11510u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11510u = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11510u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        return true;
    }
}
