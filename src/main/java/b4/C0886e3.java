package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0886e3 extends AbstractC0881d3 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11212w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11213v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11212w = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
        sparseIntArray.put(R.id.cancel, 2);
        sparseIntArray.put(R.id.confirm, 3);
        sparseIntArray.put(R.id.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0886e3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f11212w);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[2];
        super(view, (ImageView) objArrF[4], (TextView) objArrF[1], shapeTextView, (ShapeTextView) objArrF[3]);
        this.f11213v = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11213v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11213v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11213v != 0;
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
