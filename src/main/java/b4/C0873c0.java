package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0873c0 extends AbstractC0868b0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f11160y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f11161x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11160y = sparseIntArray;
        sparseIntArray.put(R.id.title, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.icon, 3);
        sparseIntArray.put(R.id.edit, 4);
        sparseIntArray.put(R.id.btn, 5);
        sparseIntArray.put(R.id.close, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0873c0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 7, f11160y);
        super(view, (ShapeTextView) objArrF[5], (ImageView) objArrF[6], (TextView) objArrF[2], (ShapeEditText) objArrF[4], (ImageView) objArrF[3], (TextView) objArrF[1]);
        this.f11161x = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11161x = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11161x = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11161x != 0;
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
