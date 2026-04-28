package b4;

import a5.AbstractC0702b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.GiftCardModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class B1 extends AbstractC0961x0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f10597z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f10599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f10600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10601y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10597z = sparseIntArray;
        sparseIntArray.put(R.id.sfl_logo_bg, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public B1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 7, f10597z);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[0];
        super(view, shapeLinearLayout, (TextView) objArrF[1], (TextView) objArrF[2]);
        this.f10601y = -1L;
        TextView textView = (TextView) objArrF[3];
        this.f10598v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[4];
        this.f10599w = textView2;
        textView2.setTag(null);
        ImageView imageView = (ImageView) objArrF[5];
        this.f10600x = imageView;
        imageView.setTag(null);
        ((ShapeLinearLayout) this.f11670r).setTag(null);
        this.f11672t.setTag(null);
        ((TextView) this.f11671s).setTag(null);
        v(view);
        synchronized (this) {
            this.f10601y = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String strPriceStr;
        boolean zShowDiamond;
        String diamond;
        String reward;
        String name;
        String str;
        synchronized (this) {
            j = this.f10601y;
            this.f10601y = 0L;
        }
        GiftCardModel giftCardModel = (GiftCardModel) this.f11673u;
        long j9 = j & 3;
        if (j9 == 0 || giftCardModel == null) {
            strPriceStr = null;
            zShowDiamond = false;
            diamond = null;
            reward = null;
            name = null;
            str = null;
        } else {
            strPriceStr = giftCardModel.priceStr();
            diamond = giftCardModel.getDiamond();
            reward = giftCardModel.getReward();
            name = giftCardModel.getName();
            String logoSmall = giftCardModel.getLogoSmall();
            zShowDiamond = giftCardModel.showDiamond();
            str = logoSmall;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f10598v, reward);
            com.facebook.appevents.i.x(this.f10599w, diamond);
            com.facebook.appevents.i.z(this.f10599w, zShowDiamond);
            AbstractC0702b.w(this.f10600x, str, null, null, 0, false, false, 0, 0, 0, 0);
            com.facebook.appevents.i.x(this.f11672t, name);
            com.facebook.appevents.i.x((TextView) this.f11671s, strPriceStr);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10601y != 0;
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
        this.f11673u = (GiftCardModel) obj;
        synchronized (this) {
            this.f10601y |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
