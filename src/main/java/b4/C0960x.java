package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0960x extends AbstractC0956w {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final SparseIntArray f11662G;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11663A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11664B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11665C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ShapeTextView f11666D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f11667E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f11668F;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final FrameLayout f11669z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11662G = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 11);
        sparseIntArray.put(R.id.state, 12);
        sparseIntArray.put(R.id.rv, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0960x(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 14, f11662G);
        super(view, (ShapeTextView) objArrF[6], (TextView) objArrF[9], (RecyclerView) objArrF[13], (TextView) objArrF[8], (StateLayout) objArrF[12], (TitleBar) objArrF[11], (TextView) objArrF[10], (TextView) objArrF[1]);
        this.f11668F = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11669z = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f11663A = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f11664B = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11665C = textView3;
        textView3.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[5];
        this.f11666D = shapeTextView;
        shapeTextView.setTag(null);
        TextView textView4 = (TextView) objArrF[7];
        this.f11667E = textView4;
        textView4.setTag(null);
        this.f11630r.setTag(null);
        this.f11631s.setTag(null);
        this.f11633u.setTag(null);
        this.f11636x.setTag(null);
        this.f11637y.setTag(null);
        v(view);
        synchronized (this) {
            this.f11668F = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11668F;
            this.f11668F = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11663A, "vip_title");
            com.bumptech.glide.e.H(this.f11664B);
            com.bumptech.glide.e.I(this.f11664B, "vip_privilege_rule1");
            com.bumptech.glide.e.H(this.f11665C);
            com.bumptech.glide.e.I(this.f11665C, "vip_privilege_rule2");
            com.bumptech.glide.e.I(this.f11666D, "vip_option");
            com.bumptech.glide.e.I(this.f11667E, "android_subscriber_vip_brief");
            com.bumptech.glide.e.I(this.f11630r, "vip_subscribe");
            com.bumptech.glide.e.I(this.f11631s, "set_privacy");
            com.bumptech.glide.e.I(this.f11633u, "set_service");
            com.bumptech.glide.e.I(this.f11636x, "vip_restore");
            com.bumptech.glide.e.I(this.f11637y, "vip_restore");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11668F != 0;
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
