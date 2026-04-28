package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.example.shortsky.data.TodaySignNotifyData;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes2.dex */
public final class G1 extends F1 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final SparseIntArray f10732L;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final FrameLayout f10733E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final LinearLayout f10734F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ShapeLinearLayout f10735G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ImageView f10736I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final LinearLayout f10737J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f10738K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10732L = sparseIntArray;
        sparseIntArray.put(R.id.top, 11);
        sparseIntArray.put(R.id.back, 12);
        sparseIntArray.put(R.id.topIndicator, 13);
        sparseIntArray.put(R.id.search, 14);
        sparseIntArray.put(R.id.vp2, 15);
        sparseIntArray.put(R.id.count, 16);
        sparseIntArray.put(R.id.rightLayout, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 18, f10732L);
        super(view, (ImageView) objArrF[12], (TextView) objArrF[8], (TextView) objArrF[9], (ShapeTextView) objArrF[16], (LinearLayout) objArrF[10], (ImageView) objArrF[6], (FrameLayout) objArrF[2], (LinearLayout) objArrF[17], (ImageView) objArrF[14], (FrameLayout) objArrF[11], (MagicIndicator) objArrF[13], (ViewPager2) objArrF[15]);
        this.f10738K = -1L;
        this.f10688s.setTag(null);
        this.f10689t.setTag(null);
        this.f10691v.setTag(null);
        this.f10692w.setTag(null);
        this.f10693x.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10733E = frameLayout;
        frameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrF[1];
        this.f10734F = linearLayout;
        linearLayout.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[3];
        this.f10735G = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView = (TextView) objArrF[4];
        this.H = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArrF[5];
        this.f10736I = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrF[7];
        this.f10737J = linearLayout2;
        linearLayout2.setTag(null);
        v(view);
        synchronized (this) {
            this.f10738K = 16L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean z3;
        boolean z7;
        boolean z10;
        boolean zR;
        boolean zR2;
        boolean zIsSign;
        synchronized (this) {
            j = this.f10738K;
            this.f10738K = 0L;
        }
        v4.p pVar = this.f10686D;
        String strRewardStr = null;
        if ((31 & j) != 0) {
            if ((j & 25) != 0) {
                MutableLiveData mutableLiveData = pVar != null ? pVar.f38158c : null;
                z(0, mutableLiveData);
                zR2 = AbstractC3574m.r(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
            } else {
                zR2 = false;
            }
            if ((j & 26) != 0) {
                MutableLiveData mutableLiveData2 = pVar != null ? pVar.f38159d : null;
                z(1, mutableLiveData2);
                zR = AbstractC3574m.r(mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null);
            } else {
                zR = false;
            }
            if ((j & 28) != 0) {
                MutableLiveData mutableLiveData3 = pVar != null ? pVar.f38162g : null;
                z(2, mutableLiveData3);
                TodaySignNotifyData todaySignNotifyData = mutableLiveData3 != null ? (TodaySignNotifyData) mutableLiveData3.getValue() : null;
                if (todaySignNotifyData != null) {
                    zIsSign = todaySignNotifyData.isSign();
                    strRewardStr = todaySignNotifyData.rewardStr();
                } else {
                    zIsSign = false;
                }
                z3 = todaySignNotifyData != null;
                boolean z11 = zIsSign;
                z10 = zR2;
                z7 = z11;
            } else {
                z10 = zR2;
                z3 = false;
                z7 = false;
            }
        } else {
            z3 = false;
            z7 = false;
            z10 = false;
            zR = false;
        }
        if ((j & 16) != 0) {
            com.bumptech.glide.e.I(this.f10688s, "cancle");
            com.bumptech.glide.e.I(this.f10689t, "choose_all");
        }
        if ((j & 25) != 0) {
            com.facebook.appevents.i.z(this.f10691v, z10);
            com.facebook.appevents.i.w(this.f10734F, z10);
            com.facebook.appevents.i.z(this.f10737J, z10);
        }
        if ((j & 26) != 0) {
            com.facebook.appevents.i.z(this.f10692w, zR);
        }
        if ((j & 28) != 0) {
            com.facebook.appevents.i.z(this.f10693x, z3);
            com.facebook.appevents.i.w(this.f10735G, z7);
            com.facebook.appevents.i.x(this.H, strRewardStr);
            com.facebook.appevents.i.z(this.f10736I, z7);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10738K != 0;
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
                this.f10738K |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10738K |= 2;
            }
            return true;
        }
        if (i7 != 2) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10738K |= 4;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f10686D = (v4.p) obj;
        synchronized (this) {
            this.f10738K |= 8;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
