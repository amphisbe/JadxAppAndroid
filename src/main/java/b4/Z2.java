package b4;

import a5.AbstractC0702b;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.example.shortsky.model.FeedbackImageModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class Z2 extends S {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11091v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f11092s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f11093t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11094u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11091v = sparseIntArray;
        sparseIntArray.put(R.id.delIcon, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z2(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 3, f11091v);
        this.f11094u = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11092s = frameLayout;
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArrF[1];
        this.f11093t = imageView;
        imageView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11094u = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11094u;
            this.f11094u = 0L;
        }
        FeedbackImageModel feedbackImageModel = (FeedbackImageModel) this.f10959r;
        long j9 = j & 3;
        Uri uri = (j9 == 0 || feedbackImageModel == null) ? null : feedbackImageModel.getUri();
        if (j9 != 0) {
            AbstractC0702b.w(this.f11093t, uri, null, null, 10, false, false, 0, 0, 0, 0);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11094u != 0;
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
        if (2 != i7) {
            return false;
        }
        this.f10959r = (FeedbackImageModel) obj;
        synchronized (this) {
            this.f11094u |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
