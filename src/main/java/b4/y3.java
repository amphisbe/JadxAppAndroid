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

/* JADX INFO: loaded from: classes2.dex */
public final class y3 extends x3 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f11701z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11703w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11705y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11701z = sparseIntArray;
        sparseIntArray.put(R.id.page, 5);
        sparseIntArray.put(R.id.rv, 6);
        sparseIntArray.put(R.id.close, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11701z);
        super(view, (ImageView) objArrF[7], (ShapeTextView) objArrF[4], (PageRefreshLayout) objArrF[5], (RecyclerView) objArrF[6]);
        this.f11705y = -1L;
        this.f11683s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11702v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11703w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11704x = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f11705y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11705y;
            this.f11705y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11683s, "comfirm");
            com.bumptech.glide.e.I(this.f11702v, "turntable_record");
            com.bumptech.glide.e.I(this.f11703w, "receive_rewards");
            com.bumptech.glide.e.I(this.f11704x, "turntable_record_time");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11705y != 0;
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
