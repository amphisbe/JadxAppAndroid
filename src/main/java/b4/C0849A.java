package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.VipItemModel;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0849A extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeTextView f10548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f10549s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public VipItemModel f10550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final FrameLayout f10551u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10552v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f10553w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f10554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ShapeTextView f10555y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10556z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0849A(View view) {
        super(view, 1, null);
        Object[] objArrF = AbstractC3574m.f(view, 7, null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[4];
        LinearLayout linearLayout = (LinearLayout) objArrF[1];
        this.f10548r = shapeTextView;
        this.f10549s = linearLayout;
        this.f10556z = -1L;
        this.f10548r.setTag(null);
        this.f10549s.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10551u = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10552v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f10553w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[5];
        this.f10554x = textView3;
        textView3.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[6];
        this.f10555y = shapeTextView2;
        shapeTextView2.setTag(null);
        v(view);
        synchronized (this) {
            this.f10556z = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean isSelected;
        String price;
        String typeStr;
        String title;
        String desc;
        String flag;
        boolean zIsShowFlag;
        boolean zIsShowType;
        synchronized (this) {
            j = this.f10556z;
            this.f10556z = 0L;
        }
        VipItemModel vipItemModel = this.f10550t;
        long j9 = j & 3;
        if (j9 == 0 || vipItemModel == null) {
            isSelected = false;
            price = null;
            typeStr = null;
            title = null;
            desc = null;
            flag = null;
            zIsShowFlag = false;
            zIsShowType = false;
        } else {
            price = vipItemModel.getPrice();
            typeStr = vipItemModel.getTypeStr();
            title = vipItemModel.getTitle();
            desc = vipItemModel.getDesc();
            flag = vipItemModel.getFlag();
            isSelected = vipItemModel.getIsSelected();
            zIsShowType = vipItemModel.isShowType();
            zIsShowFlag = vipItemModel.isShowFlag();
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f10548r, price);
            com.facebook.appevents.i.l(this.f10549s, isSelected);
            com.facebook.appevents.i.x(this.f10552v, title);
            com.facebook.appevents.i.x(this.f10553w, desc);
            com.facebook.appevents.i.z(this.f10554x, zIsShowType);
            com.facebook.appevents.i.x(this.f10554x, typeStr);
            com.facebook.appevents.i.x(this.f10555y, flag);
            com.facebook.appevents.i.z(this.f10555y, zIsShowFlag);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10556z != 0;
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
            this.f10556z |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        VipItemModel vipItemModel = (VipItemModel) obj;
        A(0, vipItemModel);
        this.f10550t = vipItemModel;
        synchronized (this) {
            this.f10556z |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
