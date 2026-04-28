package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0883e0 extends AbstractC0878d0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f11192z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final FrameLayout f11193u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11194v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11195w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11196x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11197y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11192z = sparseIntArray;
        sparseIntArray.put(R.id.close, 5);
        sparseIntArray.put(R.id.rv, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0883e0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 7, f11192z);
        super(view, (ImageView) objArrF[5], (RecyclerView) objArrF[6], (ShapeTextView) objArrF[3]);
        this.f11197y = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11193u = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11194v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11195w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11196x = textView3;
        textView3.setTag(null);
        this.f11175t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11197y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11197y;
            this.f11197y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11194v, "rate_us");
            com.bumptech.glide.e.I(this.f11195w, "tab_stars");
            com.bumptech.glide.e.I(this.f11196x, "support_us");
            com.bumptech.glide.e.I(this.f11175t, "button_rate");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11197y != 0;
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
