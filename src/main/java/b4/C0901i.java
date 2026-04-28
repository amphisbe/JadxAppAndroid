package b4;

import a5.AbstractC0702b;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.view.LiveData;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.ali.VideoSubtitleView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0901i extends AbstractC0897h {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f11300B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f11301A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final FrameLayout f11302z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11300B = sparseIntArray;
        sparseIntArray.put(R.id.state, 2);
        sparseIntArray.put(R.id.textureView, 3);
        sparseIntArray.put(R.id.subtitleView, 4);
        sparseIntArray.put(R.id.loadingView, 5);
        sparseIntArray.put(R.id.playIc, 6);
        sparseIntArray.put(R.id.overlays, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0901i(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11300B);
        super(view, (ImageView) objArrF[1], (PSPlayLoadingView) objArrF[5], (FrameLayout) objArrF[7], (ImageView) objArrF[6], (StateLayout) objArrF[2], (VideoSubtitleView) objArrF[4], (TextureView) objArrF[3]);
        this.f11301A = -1L;
        this.f11259r.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11302z = frameLayout;
        frameLayout.setTag(null);
        v(view);
        synchronized (this) {
            this.f11301A = 8L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11301A;
            this.f11301A = 0L;
        }
        g4.r rVar = this.f11266y;
        long j9 = j & 15;
        String cover = null;
        if (j9 != 0) {
            LiveData liveData = rVar != null ? rVar.f32307c : null;
            z(0, liveData);
            VideoModel videoModel = liveData != null ? (VideoModel) liveData.getValue() : null;
            A(1, videoModel);
            if (videoModel != null) {
                cover = videoModel.getCover();
            }
        }
        String str = cover;
        if (j9 != 0) {
            AbstractC0702b.w(this.f11259r, str, null, null, 0, false, false, 0, 0, 0, 0);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11301A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 == 0) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11301A |= 1;
            }
            return true;
        }
        if (i7 != 1) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f11301A |= 2;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11266y = (g4.r) obj;
        synchronized (this) {
            this.f11301A |= 4;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
