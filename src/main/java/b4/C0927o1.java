package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0927o1 extends N {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final SparseIntArray f11453u;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f11454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11456t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11453u = sparseIntArray;
        sparseIntArray.put(R.id.close, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0927o1(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 4, f11453u);
        this.f11456t = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11454r = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11455s = textView2;
        textView2.setTag(null);
        v(view);
        synchronized (this) {
            this.f11456t = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11456t;
            this.f11456t = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.H(this.f11454r);
            com.bumptech.glide.e.I(this.f11454r, "reward_desc");
            com.bumptech.glide.e.I(this.f11455s, "reward_content");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11456t != 0;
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
