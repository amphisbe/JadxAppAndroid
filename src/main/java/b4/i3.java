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
public final class i3 extends h3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11324x;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11325w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11324x = sparseIntArray;
        sparseIntArray.put(R.id.title, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.content2, 3);
        sparseIntArray.put(R.id.retry, 4);
        sparseIntArray.put(R.id.close, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f11324x);
        super(view, (ImageView) objArrF[5], (TextView) objArrF[2], (TextView) objArrF[3], (ShapeTextView) objArrF[4], (TextView) objArrF[1]);
        this.f11325w = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11325w = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11325w = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11325w != 0;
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
