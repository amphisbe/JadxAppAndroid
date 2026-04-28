package b4;

import android.util.SparseIntArray;
import androidx.view.MutableLiveData;
import com.formal.shortsky.R;
import e4.C3368p;

/* JADX INFO: renamed from: b4.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0893g0 extends AbstractC0888f0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11238v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11239u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11238v = sparseIntArray;
        sparseIntArray.put(R.id.rv, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11239u;
            this.f11239u = 0L;
        }
        C3368p c3368p = this.f11223t;
        long j9 = j & 7;
        P3.g gVar = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = c3368p != null ? c3368p.f6312b : null;
            z(0, mutableLiveData);
            if (mutableLiveData != null) {
                gVar = (P3.g) mutableLiveData.getValue();
            }
        }
        if (j9 != 0) {
            S3.b.h(this.f11221r, gVar);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11239u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 != 0) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f11239u |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11223t = (C3368p) obj;
        synchronized (this) {
            this.f11239u |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
