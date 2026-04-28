package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class K2 extends J2 {
    public static final SparseIntArray H;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f10840D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f10841E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f10842F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f10843G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.inviteTipsLayout, 5);
        sparseIntArray.put(R.id.content, 6);
        sparseIntArray.put(R.id.url, 7);
        sparseIntArray.put(R.id.copy, 8);
        sparseIntArray.put(R.id.switchText, 9);
        sparseIntArray.put(R.id.twitter, 10);
        sparseIntArray.put(R.id.facebook, 11);
        sparseIntArray.put(R.id.whatsapp, 12);
        sparseIntArray.put(R.id.telegram, 13);
        sparseIntArray.put(R.id.others, 14);
        sparseIntArray.put(R.id.close, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public K2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 16, H);
        super(view, (ImageView) objArrF[15], (TextView) objArrF[6], (ShapeLinearLayout) objArrF[8], (ImageView) objArrF[11], (TextView) objArrF[2], (LinearLayout) objArrF[5], (ImageView) objArrF[14], (ShapeLinearLayout) objArrF[9], (ImageView) objArrF[13], (ImageView) objArrF[10], (TextView) objArrF[7], (ImageView) objArrF[12]);
        this.f10843G = -1L;
        this.f10819v.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10840D = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f10841E = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f10842F = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f10843G = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10843G;
            this.f10843G = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.H(this.f10819v);
            com.bumptech.glide.e.I(this.f10840D, "profile_invite");
            com.bumptech.glide.e.I(this.f10841E, "copy");
            com.bumptech.glide.e.I(this.f10842F, "share_replacement");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10843G != 0;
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
