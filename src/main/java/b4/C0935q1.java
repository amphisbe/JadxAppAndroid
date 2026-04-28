package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c4.C1036A;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0935q1 extends AbstractC0931p1 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f11488F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11489A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11490B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11491C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11492D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f11493E;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11496w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11497x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11499z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11488F = sparseIntArray;
        sparseIntArray.put(R.id.close, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0935q1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11488F);
        super(view, (ImageView) objArrF[12], (ShapeTextView) objArrF[10]);
        this.f11493E = -1L;
        this.f11471s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11494u = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[11];
        this.f11495v = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[2];
        this.f11496w = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[3];
        this.f11497x = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[4];
        this.f11498y = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[5];
        this.f11499z = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[6];
        this.f11489A = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArrF[7];
        this.f11490B = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArrF[8];
        this.f11491C = textView9;
        textView9.setTag(null);
        TextView textView10 = (TextView) objArrF[9];
        this.f11492D = textView10;
        textView10.setTag(null);
        v(view);
        synchronized (this) {
            this.f11493E = 2L;
        }
        i();
    }

    @Override // b4.AbstractC0931p1
    public final void B(C1036A c1036a) {
        this.f11472t = c1036a;
        synchronized (this) {
            this.f11493E |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String totalSubsidy;
        String totalExtracted;
        String title;
        String totalWithdrawn;
        synchronized (this) {
            j = this.f11493E;
            this.f11493E = 0L;
        }
        C1036A c1036a = this.f11472t;
        long j9 = 3 & j;
        if (j9 == 0 || c1036a == null) {
            totalSubsidy = null;
            totalExtracted = null;
            title = null;
            totalWithdrawn = null;
        } else {
            totalSubsidy = c1036a.getTotalSubsidy();
            title = c1036a.getTitle();
            totalWithdrawn = c1036a.getTotalWithdrawn();
            totalExtracted = c1036a.getTotalExtracted();
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11471s, "kol_total_withdraw_all");
            com.bumptech.glide.e.I(this.f11495v, "kol_total_active_friends");
            com.bumptech.glide.e.H(this.f11496w);
            com.bumptech.glide.e.I(this.f11496w, "reward_task_invite_activate");
            com.bumptech.glide.e.I(this.f11497x, "kol_total_subsidy");
            com.bumptech.glide.e.I(this.f11499z, "kol_total_withdrawn");
            com.bumptech.glide.e.I(this.f11490B, "kol_total_extracted");
            com.bumptech.glide.e.I(this.f11492D, "kol_total_coins");
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f11494u, title);
            com.facebook.appevents.i.x(this.f11498y, totalSubsidy);
            com.facebook.appevents.i.x(this.f11489A, totalWithdrawn);
            com.facebook.appevents.i.x(this.f11491C, totalExtracted);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11493E != 0;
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
        if (2 != i7) {
            return false;
        }
        B((C1036A) obj);
        return true;
    }
}
