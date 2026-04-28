package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.MyItemModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends AbstractC0969z0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f10557x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ShapeLinearLayout f10558u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10559v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10560w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10557x = sparseIntArray;
        sparseIntArray.put(R.id.img_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public A0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10557x);
        super(view, (LinearLayout) objArrF[0], (TextView) objArrF[3]);
        this.f10560w = -1L;
        this.f11712r.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[1];
        this.f10558u = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10559v = textView;
        textView.setTag(null);
        this.f11713s.setTag(null);
        v(view);
        synchronized (this) {
            this.f10560w = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String title;
        boolean zShowCoin;
        synchronized (this) {
            j = this.f10560w;
            this.f10560w = 0L;
        }
        MyItemModel myItemModel = this.f11714t;
        long j9 = j & 3;
        String coin = null;
        int i7 = 0;
        if (j9 != 0) {
            if (myItemModel != null) {
                coin = myItemModel.getCoin();
                title = myItemModel.getTitle();
                zShowCoin = myItemModel.showCoin();
            } else {
                title = null;
                zShowCoin = false;
            }
            if (j9 != 0) {
                j |= zShowCoin ? 8L : 4L;
            }
            if (!zShowCoin) {
                i7 = 8;
            }
        } else {
            title = null;
        }
        if ((j & 3) != 0) {
            this.f10558u.setVisibility(i7);
            com.facebook.appevents.i.x(this.f10559v, coin);
            com.facebook.appevents.i.x(this.f11713s, title);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10560w != 0;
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
            this.f10560w |= 1;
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
        this.f11714t = myItemModel;
        synchronized (this) {
            this.f10560w |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
