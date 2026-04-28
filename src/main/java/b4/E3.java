package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.WithdrawModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class E3 extends B3 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final SparseIntArray f10656U;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ShapeLinearLayout f10657A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ShapeEditText f10658B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final LinearLayout f10659C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f10660D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f10661E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ImageView f10662F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final View f10663G;
    public final ShapeLinearLayout H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ImageView f10664I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ShapeEditText f10665J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final ShapeLinearLayout f10666K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ShapeEditText f10667L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ShapeLinearLayout f10668M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ShapeEditText f10669N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final C3 f10670O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final D3 f10671P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final V6.c f10672Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final C3 f10673R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final D3 f10674S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f10675T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f10676x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ShapeLinearLayout f10677y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ShapeEditText f10678z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10656U = sparseIntArray;
        sparseIntArray.put(R.id.type, 21);
        sparseIntArray.put(R.id.close, 22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 23, f10656U);
        super(view, (ImageView) objArrF[22], (ShapeTextView) objArrF[20], (TextView) objArrF[2], (RecyclerView) objArrF[19], (LinearLayout) objArrF[21]);
        this.f10670O = new C3(this, 0);
        this.f10671P = new D3(this, 0);
        this.f10672Q = new V6.c(this, 24);
        this.f10673R = new C3(this, 1);
        this.f10674S = new D3(this, 1);
        this.f10675T = -1L;
        this.f10606s.setTag(null);
        this.f10607t.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10676x = textView;
        textView.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[10];
        this.f10677y = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        ShapeEditText shapeEditText = (ShapeEditText) objArrF[11];
        this.f10678z = shapeEditText;
        shapeEditText.setTag(null);
        ShapeLinearLayout shapeLinearLayout2 = (ShapeLinearLayout) objArrF[12];
        this.f10657A = shapeLinearLayout2;
        shapeLinearLayout2.setTag(null);
        ShapeEditText shapeEditText2 = (ShapeEditText) objArrF[13];
        this.f10658B = shapeEditText2;
        shapeEditText2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrF[14];
        this.f10659C = linearLayout;
        linearLayout.setTag(null);
        TextView textView2 = (TextView) objArrF[15];
        this.f10660D = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[16];
        this.f10661E = textView3;
        textView3.setTag(null);
        ImageView imageView = (ImageView) objArrF[17];
        this.f10662F = imageView;
        imageView.setTag(null);
        View view2 = (View) objArrF[18];
        this.f10663G = view2;
        view2.setTag(null);
        ShapeLinearLayout shapeLinearLayout3 = (ShapeLinearLayout) objArrF[3];
        this.H = shapeLinearLayout3;
        shapeLinearLayout3.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[4];
        this.f10664I = imageView2;
        imageView2.setTag(null);
        ShapeEditText shapeEditText3 = (ShapeEditText) objArrF[5];
        this.f10665J = shapeEditText3;
        shapeEditText3.setTag(null);
        ShapeLinearLayout shapeLinearLayout4 = (ShapeLinearLayout) objArrF[6];
        this.f10666K = shapeLinearLayout4;
        shapeLinearLayout4.setTag(null);
        ShapeEditText shapeEditText4 = (ShapeEditText) objArrF[7];
        this.f10667L = shapeEditText4;
        shapeEditText4.setTag(null);
        ShapeLinearLayout shapeLinearLayout5 = (ShapeLinearLayout) objArrF[8];
        this.f10668M = shapeLinearLayout5;
        shapeLinearLayout5.setTag(null);
        ShapeEditText shapeEditText5 = (ShapeEditText) objArrF[9];
        this.f10669N = shapeEditText5;
        shapeEditText5.setTag(null);
        this.f10608u.setTag(null);
        v(view);
        synchronized (this) {
            this.f10675T = 512L;
        }
        i();
    }

    @Override // b4.B3
    public final void B(WithdrawModel withdrawModel) {
        this.f10610w = withdrawModel;
        synchronized (this) {
            this.f10675T |= 256;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0153  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.E3.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10675T != 0;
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
                    this.f10675T |= 1;
                    break;
                }
                return true;
            case 1:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 2;
                    break;
                }
                return true;
            case 2:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 4;
                    break;
                }
                return true;
            case 3:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 8;
                    break;
                }
                return true;
            case 4:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 16;
                    break;
                }
                return true;
            case 5:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 32;
                    break;
                }
                return true;
            case 6:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 64;
                    break;
                }
                return true;
            case 7:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10675T |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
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
