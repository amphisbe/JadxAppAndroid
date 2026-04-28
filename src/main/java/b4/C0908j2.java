package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.TodaySignNotifyData;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;
import p4.C4202C;

/* JADX INFO: renamed from: b4.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0908j2 extends AbstractC0904i2 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f11363B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f11364A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ShapeLinearLayout f11365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f11367z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11363B = sparseIntArray;
        sparseIntArray.put(R.id.vp2, 5);
        sparseIntArray.put(R.id.topBar, 6);
        sparseIntArray.put(R.id.search, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0908j2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11363B);
        super(view, (FrameLayout) objArrF[1], (PageRefreshLayout) objArrF[0], (ImageView) objArrF[7], (LinearLayout) objArrF[6], (ViewPager2) objArrF[5]);
        this.f11364A = -1L;
        this.f11318r.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[2];
        this.f11365x = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView = (TextView) objArrF[3];
        this.f11366y = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArrF[4];
        this.f11367z = imageView;
        imageView.setTag(null);
        this.f11319s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11364A = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean z3;
        String strRewardStr;
        boolean zIsSign;
        synchronized (this) {
            j = this.f11364A;
            this.f11364A = 0L;
        }
        C4202C c4202c = this.f11323w;
        long j9 = j & 7;
        String str = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = c4202c != null ? c4202c.f35975c : null;
            z(0, mutableLiveData);
            TodaySignNotifyData todaySignNotifyData = mutableLiveData != null ? (TodaySignNotifyData) mutableLiveData.getValue() : null;
            if (todaySignNotifyData != null) {
                zIsSign = todaySignNotifyData.isSign();
                strRewardStr = todaySignNotifyData.rewardStr();
            } else {
                strRewardStr = null;
                zIsSign = false;
            }
            z = todaySignNotifyData != null;
            z3 = zIsSign;
            str = strRewardStr;
        } else {
            z3 = false;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.z(this.f11318r, z);
            com.facebook.appevents.i.w(this.f11365x, z3);
            com.facebook.appevents.i.x(this.f11366y, str);
            com.facebook.appevents.i.z(this.f11367z, z3);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11364A != 0;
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
            this.f11364A |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11323w = (C4202C) obj;
        synchronized (this) {
            this.f11364A |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
