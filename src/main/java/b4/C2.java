package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.RewardTaskTypeModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class C2 extends B2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final SparseIntArray f10620v;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10621u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10620v = sparseIntArray;
        sparseIntArray.put(R.id.rv, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 3, f10620v);
        super(view, (RecyclerView) objArrF[2], (TextView) objArrF[1]);
        this.f10621u = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10603s.setTag(null);
        v(view);
        synchronized (this) {
            this.f10621u = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10621u;
            this.f10621u = 0L;
        }
        RewardTaskTypeModel rewardTaskTypeModel = this.f10604t;
        long j9 = j & 3;
        String title = (j9 == 0 || rewardTaskTypeModel == null) ? null : rewardTaskTypeModel.getTitle();
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f10603s, title);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10621u != 0;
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
        this.f10604t = (RewardTaskTypeModel) obj;
        synchronized (this) {
            this.f10621u |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
