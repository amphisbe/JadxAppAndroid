package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0958w1 extends AbstractC0954v1 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SparseIntArray f11640E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11641A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11642B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11643C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f11644D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout f11645y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11646z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11640E = sparseIntArray;
        sparseIntArray.put(R.id.googleBtn, 5);
        sparseIntArray.put(R.id.facebookBtn, 6);
        sparseIntArray.put(R.id.login_reward, 7);
        sparseIntArray.put(R.id.login_reward_tv, 8);
        sparseIntArray.put(R.id.accountLogin, 9);
        sparseIntArray.put(R.id.tips, 10);
        sparseIntArray.put(R.id.close, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0958w1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 12, f11640E);
        super(view, (ShapeLinearLayout) objArrF[9], (ImageView) objArrF[11], (ShapeLinearLayout) objArrF[6], (ShapeLinearLayout) objArrF[5], (LinearLayout) objArrF[7], (TextView) objArrF[8], (TextView) objArrF[10]);
        this.f11644D = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11645y = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11646z = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11641A = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11642B = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11643C = textView4;
        textView4.setTag(null);
        v(view);
        synchronized (this) {
            this.f11644D = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11644D;
            this.f11644D = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11646z, "login_title");
            com.bumptech.glide.e.I(this.f11641A, "login_google");
            com.bumptech.glide.e.I(this.f11642B, "login_facebook");
            com.bumptech.glide.e.I(this.f11643C, "login_account");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11644D != 0;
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
