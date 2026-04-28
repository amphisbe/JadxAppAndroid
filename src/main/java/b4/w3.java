package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class w3 extends v3 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f11652F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11653A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11654B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11655C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11656D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f11657E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f11658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11659x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11660y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11661z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11652F = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 8);
        sparseIntArray.put(R.id.vipName, 9);
        sparseIntArray.put(R.id.time, 10);
        sparseIntArray.put(R.id.renewType, 11);
        sparseIntArray.put(R.id.vipDescription, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11652F);
        super(view, (LinearLayout) objArrF[11], (TextView) objArrF[10], (TitleBar) objArrF[8], (LinearLayout) objArrF[12], (TextView) objArrF[9]);
        this.f11657E = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11658w = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11659x = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11660y = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11661z = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11653A = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[5];
        this.f11654B = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[6];
        this.f11655C = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[7];
        this.f11656D = textView7;
        textView7.setTag(null);
        v(view);
        synchronized (this) {
            this.f11657E = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11657E;
            this.f11657E = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11659x, "vip_title");
            com.bumptech.glide.e.I(this.f11660y, "vip_subscribe_desc");
            com.bumptech.glide.e.I(this.f11661z, "vip_subscribe_type");
            com.bumptech.glide.e.H(this.f11653A);
            com.bumptech.glide.e.I(this.f11653A, "vip_expire");
            com.bumptech.glide.e.H(this.f11654B);
            com.bumptech.glide.e.I(this.f11654B, "renew_type");
            com.bumptech.glide.e.I(this.f11655C, "renew_auto");
            com.bumptech.glide.e.H(this.f11656D);
            com.bumptech.glide.e.I(this.f11656D, "vip_description");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11657E != 0;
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
