package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends j3 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11386v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11387u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11386v = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
        sparseIntArray.put(R.id.stv, 2);
        sparseIntArray.put(R.id.close, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f11386v);
        super(view, (ImageView) objArrF[3], (TextView) objArrF[1], (ShapeTextView) objArrF[2]);
        this.f11387u = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11387u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11387u = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11387u != 0;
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
