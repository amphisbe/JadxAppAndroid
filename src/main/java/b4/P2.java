package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.SignModel;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class P2 extends O2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f10921v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10922w;

    /* JADX WARN: Illegal instructions before constructor call */
    public P2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 4, null);
        super(view, (ShapeLinearLayout) objArrF[0], (TextView) objArrF[1], (TextView) objArrF[2]);
        this.f10922w = -1L;
        ImageView imageView = (ImageView) objArrF[3];
        this.f10921v = imageView;
        imageView.setTag(null);
        this.f10901r.setTag(null);
        this.f10902s.setTag(null);
        this.f10903t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10922w = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String strRewardStr;
        int iDay7Icon;
        int iDayColor;
        int iRewardColor1;
        String strDayStr;
        synchronized (this) {
            j = this.f10922w;
            this.f10922w = 0L;
        }
        SignModel signModel = this.f10904u;
        long j9 = j & 3;
        if (j9 == 0 || signModel == null) {
            strRewardStr = null;
            iDay7Icon = 0;
            iDayColor = 0;
            iRewardColor1 = 0;
            strDayStr = null;
        } else {
            iDay7Icon = signModel.day7Icon();
            strRewardStr = signModel.rewardStr();
            iDayColor = signModel.dayColor();
            strDayStr = signModel.dayStr();
            iRewardColor1 = signModel.rewardColor1();
        }
        if (j9 != 0) {
            AbstractC0702b.B(this.f10921v, iDay7Icon);
            com.facebook.appevents.i.x(this.f10902s, strDayStr);
            this.f10902s.setTextColor(iDayColor);
            com.facebook.appevents.i.x(this.f10903t, strRewardStr);
            this.f10903t.setTextColor(iRewardColor1);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10922w != 0;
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
        this.f10904u = (SignModel) obj;
        synchronized (this) {
            this.f10922w |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
