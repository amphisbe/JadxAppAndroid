package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.google.android.material.button.MaterialButton;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0876c3 extends AbstractC0871b3 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final SparseIntArray f11167L;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f11168K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11167L = sparseIntArray;
        sparseIntArray.put(R.id.ssDebugTv, 1);
        sparseIntArray.put(R.id.ssDebug, 2);
        sparseIntArray.put(R.id.lan, 3);
        sparseIntArray.put(R.id.max, 4);
        sparseIntArray.put(R.id.admob, 5);
        sparseIntArray.put(R.id.test, 6);
        sparseIntArray.put(R.id.test_ad, 7);
        sparseIntArray.put(R.id.test_ad2, 8);
        sparseIntArray.put(R.id.fl_ad, 9);
        sparseIntArray.put(R.id.invite, 10);
        sparseIntArray.put(R.id.url, 11);
        sparseIntArray.put(R.id.updateCategory, 12);
        sparseIntArray.put(R.id.updateVideo, 13);
        sparseIntArray.put(R.id.cancel, 14);
        sparseIntArray.put(R.id.clear, 15);
        sparseIntArray.put(R.id.time, 16);
        sparseIntArray.put(R.id.errorTips, 17);
        sparseIntArray.put(R.id.progressBar, 18);
        sparseIntArray.put(R.id.rv, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0876c3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 20, f11167L);
        super(view, (MaterialButton) objArrF[5], (MaterialButton) objArrF[14], (MaterialButton) objArrF[15], (TextView) objArrF[17], (FrameLayout) objArrF[9], (MaterialButton) objArrF[10], (MaterialButton) objArrF[3], (MaterialButton) objArrF[4], (ProgressBar) objArrF[18], (RecyclerView) objArrF[19], (MaterialButton) objArrF[2], (TextView) objArrF[1], (MaterialButton) objArrF[6], (MaterialButton) objArrF[7], (MaterialButton) objArrF[8], (TextView) objArrF[16], (MaterialButton) objArrF[12], (MaterialButton) objArrF[13], (TextView) objArrF[11]);
        this.f11168K = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f11168K = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11168K = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11168K != 0;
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
