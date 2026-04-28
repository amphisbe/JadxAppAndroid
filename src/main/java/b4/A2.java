package b4;

import a5.AbstractC0702b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.shortsky.model.SignModel;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class A2 extends AbstractC0971z2 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f10571x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f10572v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10573w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10571x = sparseIntArray;
        sparseIntArray.put(R.id.sll_top, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public A2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f10571x);
        ImageView imageView = (ImageView) objArrF[2];
        super(view, imageView, (TextView) objArrF[4], (TextView) objArrF[1]);
        this.f10573w = -1L;
        this.f11730r.setTag(null);
        ((ConstraintLayout) objArrF[0]).setTag(null);
        ImageView imageView2 = (ImageView) objArrF[3];
        this.f10572v = imageView2;
        imageView2.setTag(null);
        this.f11731s.setTag(null);
        this.f11732t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10573w = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String strRewardStr;
        int i7;
        int i9;
        String strDayStr;
        int iRewardColor;
        int iCoinsIcon;
        boolean day7signed;
        synchronized (this) {
            j = this.f10573w;
            this.f10573w = 0L;
        }
        SignModel signModel = this.f11733u;
        long j9 = j & 3;
        String str = null;
        if (j9 != 0) {
            if (signModel != null) {
                iCoinsIcon = signModel.coinsIcon();
                strRewardStr = signModel.rewardStr();
                day7signed = signModel.getDay7signed();
                strDayStr = signModel.dayStr();
                iRewardColor = signModel.rewardColor();
            } else {
                strRewardStr = null;
                strDayStr = null;
                iRewardColor = 0;
                iCoinsIcon = 0;
                day7signed = false;
            }
            if (j9 != 0) {
                j |= day7signed ? 8L : 4L;
            }
            i9 = iRewardColor;
            i7 = day7signed ? 0 : 8;
            i = iCoinsIcon;
            str = strDayStr;
        } else {
            strRewardStr = null;
            i7 = 0;
            i9 = 0;
        }
        if ((j & 3) != 0) {
            AbstractC0702b.B(this.f11730r, i);
            this.f10572v.setVisibility(i7);
            com.facebook.appevents.i.x(this.f11731s, str);
            com.facebook.appevents.i.x(this.f11732t, strRewardStr);
            this.f11732t.setTextColor(i9);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10573w != 0;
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
        this.f11733u = (SignModel) obj;
        synchronized (this) {
            this.f10573w |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
