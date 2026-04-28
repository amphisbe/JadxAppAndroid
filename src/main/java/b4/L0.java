package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.ss.ttm.player.MediaFormat;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends K0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f10849u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f10850t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10849u = sparseIntArray;
        sparseIntArray.put(R.id.webFl, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f10849u);
        super(view, (FrameLayout) objArrF[2], (TitleBar) objArrF[1]);
        this.f10850t = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10826r.setTag(null);
        v(view);
        synchronized (this) {
            this.f10850t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10850t;
            this.f10850t = 0L;
        }
        if ((j & 1) != 0) {
            com.facebook.appevents.g.F(this.f10826r, MediaFormat.KEY_LANGUAGE);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10850t != 0;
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
