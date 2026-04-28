package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0852D extends AbstractC0851C {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10624w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10625v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10624w = sparseIntArray;
        sparseIntArray.put(R.id.titleBar, 1);
        sparseIntArray.put(R.id.tabRv, 2);
        sparseIntArray.put(R.id.page, 3);
        sparseIntArray.put(R.id.rv, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0852D(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10624w);
        super(view, (PageRefreshLayout) objArrF[3], (RecyclerView) objArrF[4], (RecyclerView) objArrF[2], (TitleBar) objArrF[1]);
        this.f10625v = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f10625v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10625v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10625v != 0;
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
