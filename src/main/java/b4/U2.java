package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class U2 extends T2 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11003u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11004t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11003u = sparseIntArray;
        sparseIntArray.put(R.id.icon, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f11003u);
        TextView textView = (TextView) objArrF[1];
        super(view, textView, (ShapeTextView) objArrF[2]);
        this.f11004t = -1L;
        this.f10984r.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10985s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11004t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11004t;
            this.f11004t = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10984r, "default_network");
            com.bumptech.glide.e.I(this.f10985s, "default_refresh");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11004t != 0;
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
