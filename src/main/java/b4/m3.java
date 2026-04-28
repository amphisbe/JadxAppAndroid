package b4;

import android.util.SparseIntArray;
import android.view.View;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class m3 extends N {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final SparseIntArray f11421s;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f11422r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11421s = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
        sparseIntArray.put(R.id.progressBar, 2);
        sparseIntArray.put(R.id.cancel, 3);
        sparseIntArray.put(R.id.confirm, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 5, f11421s);
        this.f11422r = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11422r = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11422r = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11422r != 0;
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
