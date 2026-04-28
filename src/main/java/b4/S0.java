package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.formal.shortsky.R;
import com.google.android.material.appbar.AppBarLayout;
import com.hjq.shape.view.ShapeTextView;
import com.zhpan.bannerview.BannerViewPager;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends R0 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final SparseIntArray f10960K;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final FrameLayout f10961F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ShapeTextView f10962G;
    public final ImageView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f10963I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f10964J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10960K = sparseIntArray;
        sparseIntArray.put(R.id.dynamicBackground, 8);
        sparseIntArray.put(R.id.titleBar, 9);
        sparseIntArray.put(R.id.search, 10);
        sparseIntArray.put(R.id.appBar, 11);
        sparseIntArray.put(R.id.banner, 12);
        sparseIntArray.put(R.id.rv, 13);
        sparseIntArray.put(R.id.lastView, 14);
        sparseIntArray.put(R.id.closeLast, 15);
        sparseIntArray.put(R.id.rightLayout, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public S0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 17, f10960K);
        super(view, (AppBarLayout) objArrF[11], (BannerViewPager) objArrF[12], (ImageView) objArrF[15], (ImageView) objArrF[6], (ImageView) objArrF[8], (FrameLayout) objArrF[1], (FrameLayout) objArrF[14], (FrameLayout) objArrF[5], (PageRefreshLayout) objArrF[4], (LinearLayout) objArrF[16], (RecyclerView) objArrF[13], (ImageView) objArrF[10], (LinearLayout) objArrF[9]);
        this.f10964J = -1L;
        this.f10948u.setTag(null);
        this.f10950w.setTag(null);
        this.f10952y.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10961F = frameLayout;
        frameLayout.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[2];
        this.f10962G = shapeTextView;
        shapeTextView.setTag(null);
        ImageView imageView = (ImageView) objArrF[3];
        this.H = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrF[7];
        this.f10963I = textView;
        textView.setTag(null);
        this.f10953z.setTag(null);
        v(view);
        synchronized (this) {
            this.f10964J = 32L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a4  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.S0.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10964J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 == 0) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10964J |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10964J |= 2;
            }
            return true;
        }
        if (i7 == 2) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10964J |= 4;
            }
            return true;
        }
        if (i7 != 3) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10964J |= 8;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f10944E = (p4.q) obj;
        synchronized (this) {
            this.f10964J |= 16;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
