package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0943s2 extends AbstractC0939r2 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SparseIntArray f11552E;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f11553D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11552E = sparseIntArray;
        sparseIntArray.put(R.id.title, 1);
        sparseIntArray.put(R.id.content, 2);
        sparseIntArray.put(R.id.coin, 3);
        sparseIntArray.put(R.id.vipLayout, 4);
        sparseIntArray.put(R.id.vipTv, 5);
        sparseIntArray.put(R.id.coinLayout, 6);
        sparseIntArray.put(R.id.coin2, 7);
        sparseIntArray.put(R.id.btn, 8);
        sparseIntArray.put(R.id.ad_icon, 9);
        sparseIntArray.put(R.id.btn_text, 10);
        sparseIntArray.put(R.id.bottom_text, 11);
        sparseIntArray.put(R.id.close, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0943s2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11552E);
        super(view, (ImageView) objArrF[9], (TextView) objArrF[11], (ShapeLinearLayout) objArrF[8], (TextView) objArrF[10], (ImageView) objArrF[12], (TextView) objArrF[3], (TextView) objArrF[7], (LinearLayout) objArrF[6], (TextView) objArrF[2], (TextView) objArrF[1], (LinearLayout) objArrF[4], (TextView) objArrF[5]);
        this.f11553D = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11553D = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11553D = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11553D != 0;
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
