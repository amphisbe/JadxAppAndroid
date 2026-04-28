package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.CollectRecommendModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class s3 extends r3 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11554w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinearLayout f11555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11557v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11554w = sparseIntArray;
        sparseIntArray.put(R.id.recommendRv, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11554w);
        super((RecyclerView) objArrF[2], view);
        this.f11557v = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrF[0];
        this.f11555t = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11556u = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11557v = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11557v;
            this.f11557v = 0L;
        }
        CollectRecommendModel collectRecommendModel = this.f11533s;
        long j9 = 3 & j;
        boolean isShow = (j9 == 0 || collectRecommendModel == null) ? false : collectRecommendModel.getIsShow();
        if (j9 != 0) {
            com.facebook.appevents.i.z(this.f11555t, isShow);
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.H(this.f11556u);
            com.bumptech.glide.e.I(this.f11556u, "recommend");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11557v != 0;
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
            this.f11557v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        CollectRecommendModel collectRecommendModel = (CollectRecommendModel) obj;
        A(0, collectRecommendModel);
        this.f11533s = collectRecommendModel;
        synchronized (this) {
            this.f11557v |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
