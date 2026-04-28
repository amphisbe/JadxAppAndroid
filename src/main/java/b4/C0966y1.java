package b4;

import android.util.SparseIntArray;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: b4.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0966y1 extends AbstractC0962x1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11697w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11698v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11697w = sparseIntArray;
        sparseIntArray.put(R.id.viewPager, 1);
        sparseIntArray.put(R.id.line, 2);
        sparseIntArray.put(R.id.bottomBar, 3);
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11698v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11698v != 0;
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
