package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.example.shortsky.model.RightFloatItemModel;
import com.example.shortsky.model.ShapeViewModel;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class W0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f11037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RightFloatItemModel f11038s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f11039t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ShapeTextView f11040u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11041v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(View view) {
        super(view, 1, null);
        Object[] objArrF = AbstractC3574m.f(view, 3, null);
        ImageView imageView = (ImageView) objArrF[1];
        this.f11037r = imageView;
        this.f11041v = -1L;
        this.f11037r.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11039t = frameLayout;
        frameLayout.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[2];
        this.f11040u = shapeTextView;
        shapeTextView.setTag(null);
        v(view);
        synchronized (this) {
            this.f11041v = 2L;
        }
        i();
    }

    public final void B(RightFloatItemModel rightFloatItemModel) {
        A(0, rightFloatItemModel);
        this.f11038s = rightFloatItemModel;
        synchronized (this) {
            this.f11041v |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        ShapeViewModel shapeViewModel;
        Object obj;
        String str;
        int iJ;
        Object icon;
        ShapeViewModel textShapeModel;
        String text;
        synchronized (this) {
            j = this.f11041v;
            this.f11041v = 0L;
        }
        RightFloatItemModel rightFloatItemModel = this.f11038s;
        long j9 = j & 3;
        Integer textColor = null;
        if (j9 != 0) {
            if (rightFloatItemModel != null) {
                textShapeModel = rightFloatItemModel.getTextShapeModel();
                icon = rightFloatItemModel.getIcon();
            } else {
                icon = null;
                textShapeModel = null;
            }
            z = textShapeModel != null;
            if (textShapeModel != null) {
                text = textShapeModel.getText();
                textColor = textShapeModel.getTextColor();
            } else {
                text = null;
            }
            iJ = AbstractC3574m.j(textColor);
            str = text;
            obj = icon;
            shapeViewModel = textShapeModel;
        } else {
            shapeViewModel = null;
            obj = null;
            str = null;
            iJ = 0;
        }
        if (j9 != 0) {
            AbstractC0702b.w(this.f11037r, obj, null, null, 0, false, false, 0, 0, 0, 0);
            com.bumptech.glide.c.x(this.f11040u, shapeViewModel);
            com.facebook.appevents.i.z(this.f11040u, z);
            com.facebook.appevents.i.x(this.f11040u, str);
            this.f11040u.setTextColor(iJ);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11041v != 0;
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
            this.f11041v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((RightFloatItemModel) obj);
        return true;
    }
}
