package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.common.view.SignView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.zhpan.bannerview.BannerViewPager;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0959w2 extends AbstractC0955v2 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final SparseIntArray f11647L;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final FrameLayout f11648G;
    public final ImageView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f11649I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ImageView f11650J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f11651K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11647L = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 13);
        sparseIntArray.put(R.id.scrollView, 14);
        sparseIntArray.put(R.id.ll_top, 15);
        sparseIntArray.put(R.id.sign_ll, 16);
        sparseIntArray.put(R.id.sign_view, 17);
        sparseIntArray.put(R.id.sign_close, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0959w2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 19, f11647L);
        BannerViewPager bannerViewPager = (BannerViewPager) objArrF[11];
        super(view, bannerViewPager, (LinearLayout) objArrF[15], (RecyclerView) objArrF[7], (RecyclerView) objArrF[12], (NestedScrollView) objArrF[14], (ShapeLinearLayout) objArrF[8], (ImageView) objArrF[18], (LinearLayout) objArrF[16], (SignView) objArrF[17], (ShapeLinearLayout) objArrF[5], (StateLayout) objArrF[2], (TextView) objArrF[3], (TextView) objArrF[4], (TextView) objArrF[6]);
        this.f11651K = -1L;
        this.f11616r.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11648G = frameLayout;
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArrF[1];
        this.H = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrF[10];
        this.f11649I = textView;
        textView.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[9];
        this.f11650J = imageView2;
        imageView2.setTag(null);
        this.f11618t.setTag(null);
        this.f11619u.setTag(null);
        this.f11621w.setTag(null);
        this.f11610A.setTag(null);
        this.f11611B.setTag(null);
        this.f11612C.setTag(null);
        this.f11613D.setTag(null);
        this.f11614E.setTag(null);
        v(view);
        synchronized (this) {
            this.f11651K = 4096L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[PHI: r2
  0x0083: PHI (r2v3 long) = (r2v0 long), (r2v12 long) binds: [B:27:0x0058, B:41:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce A[PHI: r2
  0x00ce: PHI (r2v5 long) = (r2v4 long), (r2v10 long) binds: [B:55:0x00a1, B:69:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0959w2.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11651K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (i7) {
            case 0:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11651K |= 1024;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (3 == i7) {
            return true;
        }
        if (1 != i7) {
            return false;
        }
        this.f11615F = (y4.B) obj;
        synchronized (this) {
            this.f11651K |= 2048;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
