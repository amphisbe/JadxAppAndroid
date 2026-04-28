package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.WithdrawModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class G3 extends F3 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final SparseIntArray f10745J;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f10746A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f10747B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ImageView f10748C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f10749D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final LinearLayout f10750E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f10751F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final LinearLayout f10752G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f10753I;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10754v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f10755w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f10756x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f10757y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f10758z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10745J = sparseIntArray;
        sparseIntArray.put(R.id.close, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 17, f10745J);
        super(view, (ImageView) objArrF[16], (ShapeTextView) objArrF[14], (ShapeTextView) objArrF[13]);
        this.f10753I = -1L;
        this.f10713s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10754v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[10];
        this.f10755w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[11];
        this.f10756x = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[12];
        this.f10757y = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[15];
        this.f10758z = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[2];
        this.f10746A = textView6;
        textView6.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrF[3];
        this.f10747B = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrF[4];
        this.f10748C = imageView;
        imageView.setTag(null);
        TextView textView7 = (TextView) objArrF[5];
        this.f10749D = textView7;
        textView7.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrF[6];
        this.f10750E = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView8 = (TextView) objArrF[7];
        this.f10751F = textView8;
        textView8.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrF[8];
        this.f10752G = linearLayout3;
        linearLayout3.setTag(null);
        TextView textView9 = (TextView) objArrF[9];
        this.H = textView9;
        textView9.setTag(null);
        this.f10714t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10753I = 16L;
        }
        i();
    }

    @Override // b4.F3
    public final void B(WithdrawModel withdrawModel) {
        this.f10715u = withdrawModel;
        synchronized (this) {
            this.f10753I |= 8;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.G3.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10753I != 0;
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
                this.f10753I |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10753I |= 2;
            }
            return true;
        }
        if (i7 != 2) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10753I |= 4;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((WithdrawModel) obj);
        return true;
    }
}
