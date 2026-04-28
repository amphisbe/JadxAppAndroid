package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class R2 extends Q2 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f10956y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f10957w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10958x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10956y = sparseIntArray;
        sparseIntArray.put(R.id.rv, 3);
        sparseIntArray.put(R.id.btn, 4);
        sparseIntArray.put(R.id.ad_icon, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public R2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f10956y);
        super(view, (ImageView) objArrF[5], (LinearLayout) objArrF[4], (RecyclerView) objArrF[3], (TextView) objArrF[2], (TextView) objArrF[1]);
        this.f10958x = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10957w = frameLayout;
        frameLayout.setTag(null);
        this.f10938u.setTag(null);
        this.f10939v.setTag(null);
        v(view);
        synchronized (this) {
            this.f10958x = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10958x;
            this.f10958x = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10938u, "check");
            com.bumptech.glide.e.I(this.f10939v, "check_reward");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10958x != 0;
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
