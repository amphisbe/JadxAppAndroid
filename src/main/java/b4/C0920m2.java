package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0920m2 extends N {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final SparseIntArray f11418t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FrameLayout f11419r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11420s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11418t = sparseIntArray;
        sparseIntArray.put(R.id.img, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920m2(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 2, f11418t);
        this.f11420s = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11419r = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f11420s = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11420s = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11420s != 0;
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
