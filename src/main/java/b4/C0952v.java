package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.BottomTabModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0952v extends AbstractC0948u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f11594w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11595v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11594w = sparseIntArray;
        sparseIntArray.put(R.id.icon, 2);
        sparseIntArray.put(R.id.title, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0952v(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, f11594w);
        super(view, (ImageView) objArrF[2], (ShapeView) objArrF[1], (TextView) objArrF[3]);
        this.f11595v = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f11578s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11595v = 2L;
        }
        i();
    }

    @Override // b4.AbstractC0948u
    public final void B(BottomTabModel bottomTabModel) {
        A(0, bottomTabModel);
        this.f11580u = bottomTabModel;
        synchronized (this) {
            this.f11595v |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11595v;
            this.f11595v = 0L;
        }
        BottomTabModel bottomTabModel = this.f11580u;
        long j9 = j & 3;
        boolean showRedDot = (j9 == 0 || bottomTabModel == null) ? false : bottomTabModel.getShowRedDot();
        if (j9 != 0) {
            com.facebook.appevents.i.z(this.f11578s, showRedDot);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11595v != 0;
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
            this.f11595v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((BottomTabModel) obj);
        return true;
    }
}
