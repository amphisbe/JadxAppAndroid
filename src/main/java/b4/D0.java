package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.view.MutableLiveData;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends C0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10626w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10627v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10626w = sparseIntArray;
        sparseIntArray.put(R.id.titleBar, 2);
        sparseIntArray.put(R.id.flRoot, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f10626w);
        super(view, (FrameLayout) objArrF[3], (StateLayout) objArrF[1], (TitleBar) objArrF[2]);
        this.f10627v = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10616s.setTag(null);
        v(view);
        synchronized (this) {
            this.f10627v = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10627v;
            this.f10627v = 0L;
        }
        P3.e eVar = this.f10618u;
        long j9 = j & 7;
        P3.g gVar = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = eVar != null ? eVar.f6312b : null;
            z(0, mutableLiveData);
            if (mutableLiveData != null) {
                gVar = (P3.g) mutableLiveData.getValue();
            }
        }
        if (j9 != 0) {
            com.bumptech.glide.d.n(this.f10616s, gVar);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10627v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 != 0) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10627v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f10618u = (P3.e) obj;
        synchronized (this) {
            this.f10627v |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
