package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.SignModel;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class N2 extends M2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f10889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f10890w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10891x;

    /* JADX WARN: Illegal instructions before constructor call */
    public N2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, null);
        super(view, (ShapeLinearLayout) objArrF[0], (TextView) objArrF[1], (TextView) objArrF[4]);
        this.f10891x = -1L;
        ImageView imageView = (ImageView) objArrF[2];
        this.f10889v = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[3];
        this.f10890w = imageView2;
        imageView2.setTag(null);
        this.f10880r.setTag(null);
        this.f10881s.setTag(null);
        this.f10882t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10891x = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String strRewardStr;
        int i7;
        int i9;
        int iDayColor;
        String strDayStr;
        int iRewardColor1;
        int iCoinsIcon1;
        boolean zIsSign;
        synchronized (this) {
            j = this.f10891x;
            this.f10891x = 0L;
        }
        SignModel signModel = this.f10883u;
        long j9 = j & 3;
        String str = null;
        if (j9 != 0) {
            if (signModel != null) {
                iCoinsIcon1 = signModel.coinsIcon1();
                strRewardStr = signModel.rewardStr();
                iDayColor = signModel.dayColor();
                zIsSign = signModel.isSign();
                strDayStr = signModel.dayStr();
                iRewardColor1 = signModel.rewardColor1();
            } else {
                strRewardStr = null;
                strDayStr = null;
                iRewardColor1 = 0;
                iCoinsIcon1 = 0;
                iDayColor = 0;
                zIsSign = false;
            }
            if (j9 != 0) {
                j |= zIsSign ? 8L : 4L;
            }
            i9 = iRewardColor1;
            i7 = zIsSign ? 0 : 8;
            i = iCoinsIcon1;
            str = strDayStr;
        } else {
            strRewardStr = null;
            i7 = 0;
            i9 = 0;
            iDayColor = 0;
        }
        if ((j & 3) != 0) {
            AbstractC0702b.B(this.f10889v, i);
            this.f10890w.setVisibility(i7);
            com.facebook.appevents.i.x(this.f10881s, str);
            this.f10881s.setTextColor(iDayColor);
            com.facebook.appevents.i.x(this.f10882t, strRewardStr);
            this.f10882t.setTextColor(i9);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10891x != 0;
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
        this.f10883u = (SignModel) obj;
        synchronized (this) {
            this.f10891x |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
