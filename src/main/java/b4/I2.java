package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import com.ss.ttm.player.MediaFormat;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class I2 extends H2 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final SparseIntArray f10795J;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f10796C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f10797D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f10798E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f10799F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f10800G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f10801I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10795J = sparseIntArray;
        sparseIntArray.put(R.id.accountManage, 9);
        sparseIntArray.put(R.id.selectLanguage, 10);
        sparseIntArray.put(R.id.currentLanguage, 11);
        sparseIntArray.put(R.id.privacy, 12);
        sparseIntArray.put(R.id.service, 13);
        sparseIntArray.put(R.id.cacheLl, 14);
        sparseIntArray.put(R.id.cacheText, 15);
        sparseIntArray.put(R.id.versionLl, 16);
        sparseIntArray.put(R.id.version, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 18, f10795J);
        super(view, (LinearLayout) objArrF[9], (LinearLayout) objArrF[14], (TextView) objArrF[15], (TextView) objArrF[11], (ShapeTextView) objArrF[8], (LinearLayout) objArrF[12], (LinearLayout) objArrF[10], (LinearLayout) objArrF[13], (TitleBar) objArrF[1], (TextView) objArrF[17], (LinearLayout) objArrF[16]);
        this.f10801I = -1L;
        this.f10778v.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10796C = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f10797D = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f10798E = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[5];
        this.f10799F = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[6];
        this.f10800G = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[7];
        this.H = textView6;
        textView6.setTag(null);
        this.f10782z.setTag(null);
        v(view);
        synchronized (this) {
            this.f10801I = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10801I;
            this.f10801I = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10778v, "log_out");
            com.bumptech.glide.e.I(this.f10796C, "setting_account");
            com.bumptech.glide.e.I(this.f10797D, MediaFormat.KEY_LANGUAGE);
            com.bumptech.glide.e.I(this.f10798E, "set_privacy");
            com.bumptech.glide.e.I(this.f10799F, "set_service");
            com.bumptech.glide.e.I(this.f10800G, "cache_clear");
            com.bumptech.glide.e.I(this.H, "version");
            com.facebook.appevents.g.F(this.f10782z, "setting");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10801I != 0;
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
