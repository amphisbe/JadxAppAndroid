package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import c4.C1037B;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0942s1 extends AbstractC0938r1 {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final SparseIntArray f11541F;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11542A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11543B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11544C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11545D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f11546E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11547v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11548w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11549x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11550y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ProgressBar f11551z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11541F = sparseIntArray;
        sparseIntArray.put(R.id.title, 11);
        sparseIntArray.put(R.id.close, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0942s1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11541F);
        super(view, (ImageView) objArrF[12], (TextView) objArrF[11], (ShapeTextView) objArrF[10]);
        this.f11546E = -1L;
        this.f11517s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11547v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11548w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11549x = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11550y = textView4;
        textView4.setTag(null);
        ProgressBar progressBar = (ProgressBar) objArrF[5];
        this.f11551z = progressBar;
        progressBar.setTag(null);
        TextView textView5 = (TextView) objArrF[6];
        this.f11542A = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[7];
        this.f11543B = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[8];
        this.f11544C = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArrF[9];
        this.f11545D = textView8;
        textView8.setTag(null);
        v(view);
        synchronized (this) {
            this.f11546E = 32L;
        }
        i();
    }

    @Override // b4.AbstractC0938r1
    public final void B(C1037B c1037b) {
        this.f11519u = c1037b;
        synchronized (this) {
            this.f11546E |= 16;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0942s1.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11546E != 0;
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
                this.f11546E |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11546E |= 2;
            }
            return true;
        }
        if (i7 == 2) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11546E |= 4;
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
            this.f11546E |= 8;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((C1037B) obj);
        return true;
    }
}
