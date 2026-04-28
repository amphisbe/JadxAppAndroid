package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.WDReward;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0951u2 extends AbstractC0947t2 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11590x;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11591w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11590x = sparseIntArray;
        sparseIntArray.put(R.id.img_finger, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0951u2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f11590x);
        super(view, (ImageView) objArrF[3], (FrameLayout) objArrF[0], (ShapeTextView) objArrF[2], (TextView) objArrF[1]);
        this.f11591w = -1L;
        this.f11571s.setTag(null);
        this.f11572t.setTag(null);
        this.f11573u.setTag(null);
        v(view);
        synchronized (this) {
            this.f11591w = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11591w;
            this.f11591w = 0L;
        }
        WDReward wDReward = this.f11574v;
        long j9 = 3 & j;
        String coin = (j9 == 0 || wDReward == null) ? null : wDReward.getCoin();
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11572t, "reward_receive");
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f11573u, coin);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11591w != 0;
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
        if (2 != i7) {
            return false;
        }
        this.f11574v = (WDReward) obj;
        synchronized (this) {
            this.f11591w |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
