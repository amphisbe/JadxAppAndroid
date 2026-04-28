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
public final class Z1 extends Y1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11088w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11090v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11088w = sparseIntArray;
        sparseIntArray.put(R.id.point, 3);
        sparseIntArray.put(R.id.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Z1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f11088w);
        super(view, (ImageView) objArrF[4], (TextView) objArrF[3], (ShapeTextView) objArrF[2]);
        this.f11090v = -1L;
        this.f11076s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11089u = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11090v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11090v;
            this.f11090v = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11076s, "ok");
            com.bumptech.glide.e.I(this.f11089u, "receiving_title");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11090v != 0;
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
