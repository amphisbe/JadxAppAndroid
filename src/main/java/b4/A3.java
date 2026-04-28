package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class A3 extends z3 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final SparseIntArray f10574L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f10575A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ImageView f10576B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f10577C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f10578D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f10579E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f10580F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f10581G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f10582I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f10583J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f10584K;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f10585z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10574L = sparseIntArray;
        sparseIntArray.put(R.id.record, 17);
        sparseIntArray.put(R.id.typeLl, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public A3(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 19, f10574L);
        super(view, (ImageView) objArrF[17], (RecyclerView) objArrF[8], (RecyclerView) objArrF[13], (StateLayout) objArrF[2], (TitleBar) objArrF[1], (LinearLayout) objArrF[18], (TextView) objArrF[14]);
        this.f10584K = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        ImageView imageView = (ImageView) objArrF[10];
        this.f10585z = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrF[11];
        this.f10575A = textView;
        textView.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[12];
        this.f10576B = imageView2;
        imageView2.setTag(null);
        TextView textView2 = (TextView) objArrF[15];
        this.f10577C = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[16];
        this.f10578D = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[3];
        this.f10579E = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[4];
        this.f10580F = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[5];
        this.f10581G = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[6];
        this.H = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArrF[7];
        this.f10582I = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArrF[9];
        this.f10583J = textView9;
        textView9.setTag(null);
        this.f11735s.setTag(null);
        this.f11736t.setTag(null);
        this.f11737u.setTag(null);
        this.f11738v.setTag(null);
        this.f11740x.setTag(null);
        v(view);
        synchronized (this) {
            this.f10584K = 512L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0125  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.A3.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10584K != 0;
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
                    this.f10584K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10584K |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11741y = (D4.l) obj;
        synchronized (this) {
            this.f10584K |= 256;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
