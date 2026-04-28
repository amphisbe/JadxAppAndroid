package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0968z extends AbstractC0964y {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f11706F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final FrameLayout f11707A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11708B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11709C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11710D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f11711E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11706F = sparseIntArray;
        sparseIntArray.put(R.id.state, 4);
        sparseIntArray.put(R.id.rv, 5);
        sparseIntArray.put(R.id.service, 6);
        sparseIntArray.put(R.id.privacy, 7);
        sparseIntArray.put(R.id.tips, 8);
        sparseIntArray.put(R.id.close, 9);
        sparseIntArray.put(R.id.hours, 10);
        sparseIntArray.put(R.id.minutes, 11);
        sparseIntArray.put(R.id.seconds, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0968z(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11706F);
        super(view, (ImageView) objArrF[9], (ShapeTextView) objArrF[10], (ShapeTextView) objArrF[11], (TextView) objArrF[7], (RecyclerView) objArrF[5], (ShapeTextView) objArrF[12], (TextView) objArrF[6], (StateLayout) objArrF[4], (TextView) objArrF[8]);
        this.f11711E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11707A = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11708B = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11709C = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11710D = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f11711E = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11711E;
            this.f11711E = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11708B, "vip_title");
            com.bumptech.glide.e.I(this.f11709C, "vip_privilege");
            com.bumptech.glide.e.I(this.f11710D, "vip_countdown");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11711E != 0;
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
