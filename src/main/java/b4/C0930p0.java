package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.view.MutableLiveData;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0930p0 extends AbstractC0926o0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11468v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11469u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11468v = sparseIntArray;
        sparseIntArray.put(R.id.web, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0930p0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11468v);
        super(view, (StateLayout) objArrF[1], (WebView) objArrF[2]);
        this.f11469u = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11450r.setTag(null);
        v(view);
        synchronized (this) {
            this.f11469u = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11469u;
            this.f11469u = 0L;
        }
        P3.e eVar = this.f11452t;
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
            com.bumptech.glide.d.n(this.f11450r, gVar);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11469u != 0;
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
            this.f11469u |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11452t = (P3.e) obj;
        synchronized (this) {
            this.f11469u |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
