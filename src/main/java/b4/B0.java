package b4;

import android.util.SparseIntArray;
import android.widget.ImageView;
import com.example.shortsky.model.MyItemModel;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends AbstractC0961x0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10595w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10596v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10595w = sparseIntArray;
        sparseIntArray.put(R.id.img_icon, 3);
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String title;
        boolean redDot;
        synchronized (this) {
            j = this.f10596v;
            this.f10596v = 0L;
        }
        MyItemModel myItemModel = (MyItemModel) this.f11673u;
        long j9 = j & 3;
        String str = null;
        if (j9 != 0) {
            if (myItemModel != null) {
                redDot = myItemModel.getRedDot();
                title = myItemModel.getTitle();
            } else {
                title = null;
                redDot = false;
            }
            if (j9 != 0) {
                j |= redDot ? 8L : 4L;
            }
            i = redDot ? 0 : 8;
            str = title;
        }
        if ((j & 3) != 0) {
            ((ImageView) this.f11670r).setVisibility(i);
            com.facebook.appevents.i.x(this.f11672t, str);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10596v != 0;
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
            this.f10596v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        MyItemModel myItemModel = (MyItemModel) obj;
        A(0, myItemModel);
        this.f11673u = myItemModel;
        synchronized (this) {
            this.f10596v |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
