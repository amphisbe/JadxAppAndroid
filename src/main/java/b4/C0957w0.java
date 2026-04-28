package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0957w0 extends AbstractC0953v0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f11638z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11639y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11638z = sparseIntArray;
        sparseIntArray.put(R.id.content, 5);
        sparseIntArray.put(R.id.tv_emial, 6);
        sparseIntArray.put(R.id.close, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0957w0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11638z);
        super(view, (TextView) objArrF[4], (ImageView) objArrF[7], (ShapeTextView) objArrF[3], (TextView) objArrF[5], (ShapeTextView) objArrF[2], (TextView) objArrF[1], (TextView) objArrF[6]);
        this.f11639y = -1L;
        this.f11596r.setTag(null);
        this.f11598t.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        this.f11600v.setTag(null);
        this.f11601w.setTag(null);
        v(view);
        synchronized (this) {
            this.f11639y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11639y;
            this.f11639y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11596r, "card_email_tips");
            com.bumptech.glide.e.I(this.f11598t, "comfirm");
            com.bumptech.glide.e.I(this.f11600v, "refill");
            com.bumptech.glide.e.I(this.f11601w, "task_email_desc");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11639y != 0;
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
