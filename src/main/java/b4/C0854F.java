package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0854F extends AbstractC0853E {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10679w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10680v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10679w = sparseIntArray;
        sparseIntArray.put(R.id.rv, 1);
        sparseIntArray.put(R.id.reset, 2);
        sparseIntArray.put(R.id.submit, 3);
        sparseIntArray.put(R.id.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0854F(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10679w);
        super(view, (ImageView) objArrF[4], (ShapeTextView) objArrF[2], (RecyclerView) objArrF[1], (ShapeTextView) objArrF[3]);
        this.f10680v = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f10680v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10680v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10680v != 0;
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
