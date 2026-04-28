package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends Y {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11083x;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11084w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11083x = sparseIntArray;
        sparseIntArray.put(R.id.fragmentContainer, 1);
        sparseIntArray.put(R.id.playIcFl, 2);
        sparseIntArray.put(R.id.playIc, 3);
        sparseIntArray.put(R.id.rewardsView, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Z(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f11083x);
        super(view, (FrameLayout) objArrF[1], (ImageView) objArrF[3], (FrameLayout) objArrF[2], (CustomCoinsRewardsView) objArrF[4], (StateLayout) objArrF[0]);
        this.f11084w = -1L;
        this.f11071v.setTag(null);
        v(view);
        synchronized (this) {
            this.f11084w = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11084w = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11084w != 0;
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
