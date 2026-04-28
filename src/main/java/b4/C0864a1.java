package b4;

import a.AbstractC0687a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0864a1 extends Z0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11105w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11107v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11105w = sparseIntArray;
        sparseIntArray.put(R.id.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0864a1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f11105w);
        super(view, (ImageView) objArrF[4], (ShapeEditText) objArrF[2], (ShapeTextView) objArrF[3]);
        this.f11107v = -1L;
        this.f11086s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11106u = textView;
        textView.setTag(null);
        this.f11087t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11107v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11107v;
            this.f11107v = 0L;
        }
        if ((j & 1) != 0) {
            AbstractC0687a.u(this.f11086s, "enter_code_tips");
            com.bumptech.glide.e.I(this.f11106u, "invite_enter_code");
            com.bumptech.glide.e.I(this.f11087t, "confirm");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11107v != 0;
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
