package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0902i0 extends AbstractC0898h0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f11303z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11304y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11303z = sparseIntArray;
        sparseIntArray.put(R.id.tips, 4);
        sparseIntArray.put(R.id.page, 5);
        sparseIntArray.put(R.id.rv, 6);
        sparseIntArray.put(R.id.bottomLl, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0902i0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11303z);
        super(view, (LinearLayout) objArrF[7], (TextView) objArrF[2], (PageRefreshLayout) objArrF[5], (ShapeTextView) objArrF[3], (ShapeRecyclerView) objArrF[6], (ShapeTextView) objArrF[4], (TitleBar) objArrF[1]);
        this.f11304y = -1L;
        this.f11268s.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11270u.setTag(null);
        this.f11273x.setTag(null);
        v(view);
        synchronized (this) {
            this.f11304y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11304y;
            this.f11304y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11268s, "feedback_close");
            com.bumptech.glide.e.I(this.f11270u, "feedback_reply");
            com.facebook.appevents.g.F(this.f11273x, "feedback_details");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11304y != 0;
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
