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
public final class R1 extends Q1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f10954v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10955u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10954v = sparseIntArray;
        sparseIntArray.put(R.id.point, 2);
        sparseIntArray.put(R.id.close, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public R1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f10954v);
        super(view, (ImageView) objArrF[3], (TextView) objArrF[2], (ShapeTextView) objArrF[1]);
        this.f10955u = -1L;
        this.f10933s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f10955u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10955u;
            this.f10955u = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10933s, "ok");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10955u != 0;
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
