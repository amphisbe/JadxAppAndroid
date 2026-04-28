package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0944t extends AbstractC0940s {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11558x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11559v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11560w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11558x = sparseIntArray;
        sparseIntArray.put(R.id.version, 4);
        sparseIntArray.put(R.id.content, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0944t(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f11558x);
        super(view, (TextView) objArrF[5], (ShapeTextView) objArrF[3], (ShapeTextView) objArrF[2], (TextView) objArrF[4]);
        this.f11560w = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11559v = textView;
        textView.setTag(null);
        this.f11535s.setTag(null);
        this.f11536t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11560w = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11560w;
            this.f11560w = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11559v, "update_title");
            com.bumptech.glide.e.I(this.f11535s, "button_update_later");
            com.bumptech.glide.e.I(this.f11536t, "button_update_now");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11560w != 0;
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
