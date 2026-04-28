package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.ss.ttm.player.MediaFormat;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0950u1 extends AbstractC0946t1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11588u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11589t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11588u = sparseIntArray;
        sparseIntArray.put(R.id.rvList, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0950u1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11588u);
        super(view, (ShapeRecyclerView) objArrF[2], (TitleBar) objArrF[1]);
        this.f11589t = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11569s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11589t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11589t;
            this.f11589t = 0L;
        }
        if ((j & 1) != 0) {
            com.facebook.appevents.g.F(this.f11569s, MediaFormat.KEY_LANGUAGE);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11589t != 0;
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
