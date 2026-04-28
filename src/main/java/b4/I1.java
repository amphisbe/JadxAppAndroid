package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class I1 extends H1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10792w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final FrameLayout f10793u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10794v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10792w = sparseIntArray;
        sparseIntArray.put(R.id.title, 1);
        sparseIntArray.put(R.id.close, 2);
        sparseIntArray.put(R.id.rv, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f10792w);
        super(view, (ImageView) objArrF[2], (RecyclerView) objArrF[3], (TextView) objArrF[1]);
        this.f10794v = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10793u = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f10794v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10794v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10794v != 0;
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
