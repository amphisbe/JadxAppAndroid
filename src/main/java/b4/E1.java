package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.maggie.stroketextviewlibrary.StrokeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class E1 extends C1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f10649v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ShapeTextView f10650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10652u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10649v = sparseIntArray;
        sparseIntArray.put(R.id.desc, 4);
        sparseIntArray.put(R.id.close, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f10649v);
        super(view, (StrokeTextView) objArrF[3]);
        this.f10652u = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[1];
        this.f10650s = shapeTextView;
        shapeTextView.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10651t = textView;
        textView.setTag(null);
        this.f10619r.setTag(null);
        v(view);
        synchronized (this) {
            this.f10652u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10652u;
            this.f10652u = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10650s, "recevice_title");
            com.bumptech.glide.e.I(this.f10651t, "recevice_desc2");
            com.bumptech.glide.e.I(this.f10619r, "buttom_withdram_now");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10652u != 0;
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
