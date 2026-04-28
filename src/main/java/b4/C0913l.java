package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0913l extends AbstractC0909k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f11388A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ShapeTextView f11389w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11390x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ShapeTextView f11391y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11392z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11388A = sparseIntArray;
        sparseIntArray.put(R.id.vip, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.close, 6);
        sparseIntArray.put(R.id.sectionRv, 7);
        sparseIntArray.put(R.id.rv, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0913l(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f11388A);
        super(view, (ImageView) objArrF[6], (RecyclerView) objArrF[8], (RecyclerView) objArrF[7], (TextView) objArrF[5], (LinearLayout) objArrF[4]);
        this.f11392z = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[1];
        this.f11389w = shapeTextView;
        shapeTextView.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f11390x = textView;
        textView.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[3];
        this.f11391y = shapeTextView2;
        shapeTextView2.setTag(null);
        v(view);
        synchronized (this) {
            this.f11392z = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11392z;
            this.f11392z = 0L;
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11389w, "vip_title");
            com.bumptech.glide.e.I(this.f11390x, "play_page_no_ads");
            com.bumptech.glide.e.H(this.f11391y);
            com.bumptech.glide.e.I(this.f11391y, "play_page_activate_now");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11392z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 != 0) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f11392z |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        return true;
    }
}
