package b4;

import android.util.SparseIntArray;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes2.dex */
public final class q3 extends p3 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11506u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11507t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11506u = sparseIntArray;
        sparseIntArray.put(R.id.rv, 1);
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11507t = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11507t != 0;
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
