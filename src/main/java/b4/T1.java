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
public final class T1 extends S1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f10982y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10983x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10982y = sparseIntArray;
        sparseIntArray.put(R.id.point, 2);
        sparseIntArray.put(R.id.tips, 3);
        sparseIntArray.put(R.id.magnification, 4);
        sparseIntArray.put(R.id.time, 5);
        sparseIntArray.put(R.id.close, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public T1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 7, f10982y);
        super(view, (ImageView) objArrF[6], (ShapeTextView) objArrF[1], (TextView) objArrF[4], (TextView) objArrF[2], (TextView) objArrF[5], (TextView) objArrF[3]);
        this.f10983x = -1L;
        this.f10966s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f10983x = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10983x;
            this.f10983x = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10966s, "ok");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10983x != 0;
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
