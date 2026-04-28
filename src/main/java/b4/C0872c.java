package b4;

import a.AbstractC0687a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinEventTypes;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0872c extends AbstractC0867b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f11157x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11158v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f11159w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11157x = sparseIntArray;
        sparseIntArray.put(R.id.close, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0872c(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, f11157x);
        super(view, (ImageView) objArrF[5], (ShapeTextView) objArrF[4], (ShapeEditText) objArrF[3], (ShapeEditText) objArrF[2]);
        this.f11159w = -1L;
        this.f11115s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11158v = textView;
        textView.setTag(null);
        this.f11116t.setTag(null);
        this.f11117u.setTag(null);
        v(view);
        synchronized (this) {
            this.f11159w = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11159w;
            this.f11159w = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11115s, AppLovinEventTypes.USER_LOGGED_IN);
            com.bumptech.glide.e.I(this.f11158v, "login_account");
            AbstractC0687a.u(this.f11116t, "password_enter");
            AbstractC0687a.u(this.f11117u, "username_enter");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11159w != 0;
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
