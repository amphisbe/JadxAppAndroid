package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0882e extends AbstractC0877d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11189x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11190v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11191w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11189x = sparseIntArray;
        sparseIntArray.put(R.id.fbLogin, 3);
        sparseIntArray.put(R.id.facebookState, 4);
        sparseIntArray.put(R.id.googleLogin, 5);
        sparseIntArray.put(R.id.googleState, 6);
        sparseIntArray.put(R.id.accountCancel, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0882e(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f11189x);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[7];
        TextView textView = (TextView) objArrF[4];
        super(view, shapeLinearLayout, textView, (TextView) objArrF[6], (TitleBar) objArrF[1]);
        this.f11191w = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11190v = textView2;
        textView2.setTag(null);
        this.f11172u.setTag(null);
        v(view);
        synchronized (this) {
            this.f11191w = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11191w;
            this.f11191w = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11190v, "account_cancel");
            com.facebook.appevents.g.F(this.f11172u, "setting_account");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11191w != 0;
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
        return true;
    }
}
