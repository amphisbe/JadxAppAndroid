package b4;

import android.util.SparseIntArray;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes2.dex */
public final class W2 extends V2 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11046w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11047v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11046w = sparseIntArray;
        sparseIntArray.put(R.id.icon, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.retry, 3);
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11047v = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11047v != 0;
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
