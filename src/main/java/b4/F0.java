package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.view.MutableLiveData;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class F0 extends E0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f10681A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10682z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10681A = sparseIntArray;
        sparseIntArray.put(R.id.titleBar, 2);
        sparseIntArray.put(R.id.img_back, 3);
        sparseIntArray.put(R.id.img_refresh, 4);
        sparseIntArray.put(R.id.tvTitle, 5);
        sparseIntArray.put(R.id.img_close, 6);
        sparseIntArray.put(R.id.web, 7);
        sparseIntArray.put(R.id.pbar, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public F0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f10681A);
        ImageView imageView = (ImageView) objArrF[3];
        ImageView imageView2 = (ImageView) objArrF[6];
        ImageView imageView3 = (ImageView) objArrF[4];
        ProgressBar progressBar = (ProgressBar) objArrF[8];
        StateLayout stateLayout = (StateLayout) objArrF[1];
        LinearLayout linearLayout = (LinearLayout) objArrF[2];
        super(view, imageView, imageView2, imageView3, progressBar, stateLayout, linearLayout, (WebView) objArrF[7]);
        this.f10682z = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10645v.setTag(null);
        v(view);
        synchronized (this) {
            this.f10682z = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10682z;
            this.f10682z = 0L;
        }
        P3.e eVar = this.f10648y;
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
            com.bumptech.glide.d.n(this.f10645v, gVar);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10682z != 0;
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
            this.f10682z |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f10648y = (P3.e) obj;
        synchronized (this) {
            this.f10682z |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
