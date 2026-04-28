package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0918m0 extends AbstractC0914l0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11411v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11412u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11411v = sparseIntArray;
        sparseIntArray.put(R.id.page, 2);
        sparseIntArray.put(R.id.rv, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0918m0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f11411v);
        super(view, (PageRefreshLayout) objArrF[2], (ShapeRecyclerView) objArrF[3], (TitleBar) objArrF[1]);
        this.f11412u = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11395t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11412u = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11412u;
            this.f11412u = 0L;
        }
        if ((j & 1) != 0) {
            com.facebook.appevents.g.F(this.f11395t, "feedback_records");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11412u != 0;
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
