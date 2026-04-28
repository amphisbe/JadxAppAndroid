package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class P1 extends O1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f10915A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FrameLayout f10916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f10917w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f10918x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f10919y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10920z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10915A = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 4);
        sparseIntArray.put(R.id.state, 5);
        sparseIntArray.put(R.id.totalCoin, 6);
        sparseIntArray.put(R.id.listState, 7);
        sparseIntArray.put(R.id.rv, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f10915A);
        StateLayout stateLayout = (StateLayout) objArrF[7];
        RecyclerView recyclerView = (RecyclerView) objArrF[8];
        super(view, stateLayout, recyclerView, (TitleBar) objArrF[4], (TextView) objArrF[6]);
        this.f10920z = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10916v = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10917w = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f10918x = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f10919y = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f10920z = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10920z;
            this.f10920z = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.H(this.f10917w);
            com.bumptech.glide.e.H(this.f10918x);
            com.bumptech.glide.e.H(this.f10919y);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10920z != 0;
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
