package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0928o2 extends AbstractC0924n2 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final SparseIntArray f11457G;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11458B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11459C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11460D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f11461E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f11462F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11457G = sparseIntArray;
        sparseIntArray.put(R.id.state, 7);
        sparseIntArray.put(R.id.timeLayout, 8);
        sparseIntArray.put(R.id.hours, 9);
        sparseIntArray.put(R.id.minutes, 10);
        sparseIntArray.put(R.id.seconds, 11);
        sparseIntArray.put(R.id.rv, 12);
        sparseIntArray.put(R.id.rule2, 13);
        sparseIntArray.put(R.id.close, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0928o2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 15, f11457G);
        super(view, (ImageView) objArrF[14], (ShapeTextView) objArrF[9], (ShapeTextView) objArrF[10], (ShapeTextView) objArrF[3], (TextView) objArrF[13], (RecyclerView) objArrF[12], (ShapeTextView) objArrF[11], (StateLayout) objArrF[7], (ShapeLinearLayout) objArrF[8], (TextView) objArrF[2]);
        this.f11462F = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11458B = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[4];
        this.f11459C = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[5];
        this.f11460D = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[6];
        this.f11461E = textView4;
        textView4.setTag(null);
        this.f11442u.setTag(null);
        this.f11438A.setTag(null);
        v(view);
        synchronized (this) {
            this.f11462F = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11462F;
            this.f11462F = 0L;
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11458B, "box_open");
            com.bumptech.glide.e.H(this.f11459C);
            com.bumptech.glide.e.I(this.f11459C, "box_reset_countdown");
            com.bumptech.glide.e.I(this.f11460D, "box_acquisition_rules1");
            com.bumptech.glide.e.I(this.f11461E, "box_acquisition_rules3");
            com.bumptech.glide.e.I(this.f11442u, "box_open_coin");
            com.bumptech.glide.e.I(this.f11438A, "box_highest_coin");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11462F != 0;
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
