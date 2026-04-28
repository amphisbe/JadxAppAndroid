package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0936q2 extends AbstractC0932p2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f11500A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11502w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11503x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11504y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11505z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11500A = sparseIntArray;
        sparseIntArray.put(R.id.coins, 7);
        sparseIntArray.put(R.id.close, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0936q2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f11500A);
        super(view, (ImageView) objArrF[8], (TextView) objArrF[7], (ShapeTextView) objArrF[5], (ShapeTextView) objArrF[6]);
        this.f11505z = -1L;
        this.f11473r.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11501v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11502w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11503x = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11504y = textView4;
        textView4.setTag(null);
        this.f11476u.setTag(null);
        v(view);
        synchronized (this) {
            this.f11505z = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11505z;
            this.f11505z = 0L;
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.H(this.f11473r);
            com.bumptech.glide.e.I(this.f11473r, "ok");
            com.bumptech.glide.e.I(this.f11501v, "box_open");
            com.bumptech.glide.e.I(this.f11502w, "box_opened_get");
            com.facebook.appevents.i.x(this.f11503x, "coins");
            com.bumptech.glide.e.H(this.f11504y);
            com.bumptech.glide.e.I(this.f11504y, "box_luck_better");
            com.bumptech.glide.e.I(this.f11476u, "box_get_more_reward");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11505z != 0;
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
        if (2 != i7) {
            return false;
        }
        return true;
    }
}
