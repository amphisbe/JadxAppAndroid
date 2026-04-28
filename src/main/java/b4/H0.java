package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends G0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f10766B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f10767A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f10768z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10766B = sparseIntArray;
        sparseIntArray.put(R.id.pbar, 5);
        sparseIntArray.put(R.id.ptv, 6);
        sparseIntArray.put(R.id.tvCoin, 7);
        sparseIntArray.put(R.id.tvBack, 8);
        sparseIntArray.put(R.id.close, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public H0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 10, f10766B);
        super(view, (ImageView) objArrF[9], (ShapeTextView) objArrF[4], (TextView) objArrF[2], (ProgressBar) objArrF[5], (TextView) objArrF[6], (TextView) objArrF[1], (TextView) objArrF[8], (TextView) objArrF[7]);
        this.f10767A = -1L;
        this.f10725s.setTag(null);
        this.f10726t.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[3];
        this.f10768z = textView;
        textView.setTag(null);
        this.f10729w.setTag(null);
        v(view);
        synchronized (this) {
            this.f10767A = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10767A;
            this.f10767A = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10725s, "task_interact_continue");
            com.bumptech.glide.e.I(this.f10726t, "interactive_tips");
            com.bumptech.glide.e.I(this.f10768z, "interactive_task_progress");
            com.bumptech.glide.e.I(this.f10729w, "interactive_title");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10767A != 0;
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
