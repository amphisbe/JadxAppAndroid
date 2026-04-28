package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0916l2 extends AbstractC0912k2 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11398u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11399t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11398u = sparseIntArray;
        sparseIntArray.put(R.id.fl, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0916l2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11398u);
        super(view, (FrameLayout) objArrF[2], (TitleBar) objArrF[1]);
        this.f11399t = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11385s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11399t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11399t;
            this.f11399t = 0L;
        }
        if ((j & 1) != 0) {
            com.facebook.appevents.g.F(this.f11385s, "reward");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11399t != 0;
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
