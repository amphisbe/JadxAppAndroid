package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0861M extends AbstractC0860L {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f10860y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f10861w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10862x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10860y = sparseIntArray;
        sparseIntArray.put(R.id.coinsTv, 2);
        sparseIntArray.put(R.id.yueTv, 3);
        sparseIntArray.put(R.id.unlock, 4);
        sparseIntArray.put(R.id.openVip, 5);
        sparseIntArray.put(R.id.close, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0861M(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 7, f10860y);
        super(view, (ImageView) objArrF[6], (TextView) objArrF[2], (TextView) objArrF[3], (ShapeTextView) objArrF[5], (ShapeTextView) objArrF[4]);
        this.f10862x = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10861w = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f10862x = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10862x;
            this.f10862x = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10861w, "coins");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10862x != 0;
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
