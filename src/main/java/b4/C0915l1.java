package b4;

import android.util.SparseIntArray;
import com.formal.shortsky.R;

/* JADX INFO: renamed from: b4.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0915l1 extends AbstractC0911k1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11396v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11397u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11396v = sparseIntArray;
        sparseIntArray.put(R.id.fragmentContainer, 1);
        sparseIntArray.put(R.id.rightLayout, 2);
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11397u = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11397u != 0;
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
