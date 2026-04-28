package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0880d2 extends AbstractC0875c2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11182v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11183t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11184u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11182v = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 1);
        sparseIntArray.put(R.id.rv, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0880d2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11182v);
        super(view, (ShapeRecyclerView) objArrF[2], (TitleBar) objArrF[1]);
        this.f11184u = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11183t = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f11184u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11184u = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11184u != 0;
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
