package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class V extends U {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f11005B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f11006A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11007x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11008y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11009z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11005B = sparseIntArray;
        sparseIntArray.put(R.id.jinbi, 4);
        sparseIntArray.put(R.id.add, 5);
        sparseIntArray.put(R.id.diamond, 6);
        sparseIntArray.put(R.id.desc, 7);
        sparseIntArray.put(R.id.downloads, 8);
        sparseIntArray.put(R.id.close, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public V(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 10, f11005B);
        super(view, (ImageView) objArrF[5], (ImageView) objArrF[9], (TextView) objArrF[7], (TextView) objArrF[6], (ShapeLinearLayout) objArrF[8], (TextView) objArrF[4]);
        this.f11006A = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11007x = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11008y = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11009z = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f11006A = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11006A;
            this.f11006A = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11007x, "pop_downloads_title");
            com.bumptech.glide.e.I(this.f11008y, "pop_downloads_button");
            com.bumptech.glide.e.H(this.f11009z);
            com.bumptech.glide.e.I(this.f11009z, "pop_downloads_tip");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11006A != 0;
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
