package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class V0 extends U0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11010u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f11011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11012t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11010u = sparseIntArray;
        sparseIntArray.put(R.id.banner, 1);
        sparseIntArray.put(R.id.close, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public V0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11010u);
        super(view, (ImageView) objArrF[2]);
        this.f11012t = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11011s = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f11012t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11012t = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11012t != 0;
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
