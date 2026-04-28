package b4;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0859K extends AbstractC0858J {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f10824u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f10825t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10824u = sparseIntArray;
        sparseIntArray.put(R.id.rv, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0859K(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 2, f10824u);
        super(view, (PageRefreshLayout) objArrF[0], (RecyclerView) objArrF[1]);
        this.f10825t = -1L;
        this.f10802r.setTag(null);
        v(view);
        synchronized (this) {
            this.f10825t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10825t = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10825t != 0;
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
