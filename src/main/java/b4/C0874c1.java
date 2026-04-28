package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0874c1 extends AbstractC0869b1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f11162A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11163y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11164z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11162A = sparseIntArray;
        sparseIntArray.put(R.id.activated, 2);
        sparseIntArray.put(R.id.unactivated, 3);
        sparseIntArray.put(R.id.page1, 4);
        sparseIntArray.put(R.id.rv1, 5);
        sparseIntArray.put(R.id.page2, 6);
        sparseIntArray.put(R.id.rv2, 7);
        sparseIntArray.put(R.id.close, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0874c1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f11162A);
        super(view, (ShapeTextView) objArrF[2], (ImageView) objArrF[8], (PageRefreshLayout) objArrF[4], (PageRefreshLayout) objArrF[6], (RecyclerView) objArrF[5], (RecyclerView) objArrF[7], (ShapeTextView) objArrF[3]);
        this.f11164z = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11163y = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11164z = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11164z;
            this.f11164z = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11163y, "invite_records");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11164z != 0;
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
