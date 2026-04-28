package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends S {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final SparseIntArray f10974t;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f10975s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10974t = sparseIntArray;
        sparseIntArray.put(R.id.icon, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.retry, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public T(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f10974t);
        super(view, (LinearLayout) objArrF[0]);
        this.f10975s = -1L;
        ((LinearLayout) this.f10959r).setTag(null);
        v(view);
        synchronized (this) {
            this.f10975s = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10975s = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10975s != 0;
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
