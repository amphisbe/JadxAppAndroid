package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0892g extends AbstractC0887f {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f11236z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11237y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11236z = sparseIntArray;
        sparseIntArray.put(R.id.title, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.btn, 3);
        sparseIntArray.put(R.id.ad_icon, 4);
        sparseIntArray.put(R.id.btn_text, 5);
        sparseIntArray.put(R.id.bottom_text, 6);
        sparseIntArray.put(R.id.close, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0892g(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11236z);
        super(view, (ImageView) objArrF[4], (TextView) objArrF[6], (ShapeLinearLayout) objArrF[3], (TextView) objArrF[5], (ImageView) objArrF[7], (TextView) objArrF[2], (TextView) objArrF[1]);
        this.f11237y = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11237y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11237y = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11237y != 0;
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
