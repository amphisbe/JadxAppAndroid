package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.maggie.stroketextviewlibrary.StrokeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class D1 extends C1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f10628u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f10629s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f10630t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10628u = sparseIntArray;
        sparseIntArray.put(R.id.desc, 3);
        sparseIntArray.put(R.id.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10628u);
        super(view, (StrokeTextView) objArrF[2]);
        this.f10630t = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[1];
        this.f10629s = shapeTextView;
        shapeTextView.setTag(null);
        this.f10619r.setTag(null);
        v(view);
        synchronized (this) {
            this.f10630t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10630t;
            this.f10630t = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10629s, "gift_new");
            com.bumptech.glide.e.I(this.f10619r, "recevice_bottom");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10630t != 0;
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
