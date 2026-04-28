package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0899h1 extends AbstractC0894g1 {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final SparseIntArray f11274R;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final FrameLayout f11275B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11276C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11277D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f11278E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f11279F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ShapeLinearLayout f11280G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f11281I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ShapeTextView f11282J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final ShapeTextView f11283K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ShapeTextView f11284L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f11285M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final TextView f11286N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextView f11287O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final TextView f11288P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f11289Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11274R = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 19);
        sparseIntArray.put(R.id.state, 20);
        sparseIntArray.put(R.id.scrollView, 21);
        sparseIntArray.put(R.id.inviteBtn, 22);
        sparseIntArray.put(R.id.inviteCode, 23);
        sparseIntArray.put(R.id.inviteNum, 24);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0899h1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 25, f11274R);
        FrameLayout frameLayout = (FrameLayout) objArrF[22];
        TextView textView = (TextView) objArrF[23];
        LinearLayout linearLayout = (LinearLayout) objArrF[24];
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrF[17];
        RecyclerView recyclerView = (RecyclerView) objArrF[14];
        super(view, frameLayout, textView, linearLayout, shapeTextView, linearLayout2, recyclerView, (StateLayout) objArrF[20], (TextView) objArrF[1], (TitleBar) objArrF[19]);
        this.f11289Q = -1L;
        this.f11244u.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrF[0];
        this.f11275B = frameLayout2;
        frameLayout2.setTag(null);
        TextView textView2 = (TextView) objArrF[10];
        this.f11276C = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[11];
        this.f11277D = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[12];
        this.f11278E = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[13];
        this.f11279F = textView5;
        textView5.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[15];
        this.f11280G = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView6 = (TextView) objArrF[16];
        this.H = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[18];
        this.f11281I = textView7;
        textView7.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[2];
        this.f11282J = shapeTextView2;
        shapeTextView2.setTag(null);
        ShapeTextView shapeTextView3 = (ShapeTextView) objArrF[4];
        this.f11283K = shapeTextView3;
        shapeTextView3.setTag(null);
        ShapeTextView shapeTextView4 = (ShapeTextView) objArrF[5];
        this.f11284L = shapeTextView4;
        shapeTextView4.setTag(null);
        TextView textView8 = (TextView) objArrF[6];
        this.f11285M = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArrF[7];
        this.f11286N = textView9;
        textView9.setTag(null);
        TextView textView10 = (TextView) objArrF[8];
        this.f11287O = textView10;
        textView10.setTag(null);
        TextView textView11 = (TextView) objArrF[9];
        this.f11288P = textView11;
        textView11.setTag(null);
        this.f11245v.setTag(null);
        this.f11246w.setTag(null);
        this.f11248y.setTag(null);
        v(view);
        synchronized (this) {
            this.f11289Q = 32L;
        }
        i();
    }

    @Override // b4.AbstractC0894g1
    public final void B(q4.y yVar) {
        this.f11240A = yVar;
        synchronized (this) {
            this.f11289Q |= 16;
        }
        notifyPropertyChanged(1);
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0899h1.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11289Q != 0;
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
                this.f11289Q |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11289Q |= 2;
            }
            return true;
        }
        if (i7 == 2) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11289Q |= 4;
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
            this.f11289Q |= 8;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        B((q4.y) obj);
        return true;
    }
}
