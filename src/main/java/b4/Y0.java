package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.HomeStyle1Model;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class Y0 extends X0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f11072v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11074u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11072v = sparseIntArray;
        sparseIntArray.put(R.id.rv1, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Y0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f11072v);
        super((RecyclerView) objArrF[2], view);
        this.f11074u = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11073t = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11074u = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11074u;
            this.f11074u = 0L;
        }
        HomeStyle1Model homeStyle1Model = this.f11052s;
        long j9 = j & 3;
        String title = (j9 == 0 || homeStyle1Model == null) ? null : homeStyle1Model.getTitle();
        if (j9 != 0) {
            com.bumptech.glide.e.I(this.f11073t, title);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11074u != 0;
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
        this.f11052s = (HomeStyle1Model) obj;
        synchronized (this) {
            this.f11074u |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
