package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0923n1 extends N {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11432w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f11433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11435t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11436u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11437v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11432w = sparseIntArray;
        sparseIntArray.put(R.id.desc2, 5);
        sparseIntArray.put(R.id.close, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0923n1(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 7, f11432w);
        this.f11437v = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11433r = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11434s = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11435t = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11436u = textView4;
        textView4.setTag(null);
        v(view);
        synchronized (this) {
            this.f11437v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11437v;
            this.f11437v = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11433r, "quality_des");
            com.bumptech.glide.e.I(this.f11434s, "quality_des_1");
            com.bumptech.glide.e.I(this.f11435t, "quality_des_3");
            com.bumptech.glide.e.I(this.f11436u, "quality_des_4");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11437v != 0;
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
