package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.MutableLiveData;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.common.view.MarqueeTextView;
import com.example.shortsky.modules.drama.custom.CustomCoinsRewardsView;
import com.example.shortsky.modules.drama.custom.CustomFrameLayout;
import com.formal.shortsky.R;
import f4.C3444J;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends W {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f11048F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final FrameLayout f11049D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f11050E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11048F = sparseIntArray;
        sparseIntArray.put(R.id.fragmentContainer, 3);
        sparseIntArray.put(R.id.ctrlFl, 4);
        sparseIntArray.put(R.id.topBar, 5);
        sparseIntArray.put(R.id.back, 6);
        sparseIntArray.put(R.id.indexText, 7);
        sparseIntArray.put(R.id.playIcFl, 8);
        sparseIntArray.put(R.id.pauseIc, 9);
        sparseIntArray.put(R.id.playIc, 10);
        sparseIntArray.put(R.id.rewardsView, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 12, f11048F);
        super(view, (ImageView) objArrF[6], (FrameLayout) objArrF[4], (CustomFrameLayout) objArrF[3], (TextView) objArrF[7], (ImageView) objArrF[9], (ImageView) objArrF[10], (FrameLayout) objArrF[8], (CustomCoinsRewardsView) objArrF[11], (StateLayout) objArrF[1], (MarqueeTextView) objArrF[2], (LinearLayout) objArrF[5]);
        this.f11050E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11049D = frameLayout;
        frameLayout.setTag(null);
        this.f11036z.setTag(null);
        this.f11025A.setTag(null);
        v(view);
        synchronized (this) {
            this.f11050E = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11050E;
            this.f11050E = 0L;
        }
        C3444J c3444j = this.f11027C;
        long j9 = 7 & j;
        P3.g gVar = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = c3444j != null ? c3444j.f6312b : null;
            z(0, mutableLiveData);
            if (mutableLiveData != null) {
                gVar = (P3.g) mutableLiveData.getValue();
            }
        }
        if (j9 != 0) {
            com.bumptech.glide.d.n(this.f11036z, gVar);
        }
        if ((j & 4) != 0) {
            com.bumptech.glide.e.H(this.f11025A);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11050E != 0;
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
            this.f11050E |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11027C = (C3444J) obj;
        synchronized (this) {
            this.f11050E |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
