package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0907j1 extends AbstractC0903i1 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f11330m0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final FrameLayout f11331E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f11332F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f11333G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f11334I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ShapeLinearLayout f11335J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f11336K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final TextView f11337L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f11338M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ProgressBar f11339N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextView f11340O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final TextView f11341P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final TextView f11342Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final TextView f11343R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final TextView f11344S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final TextView f11345T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final TextView f11346U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final TextView f11347V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ShapeLinearLayout f11348W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final TextView f11349X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ShapeTextView f11350Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final TextView f11351Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f11352a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final TextView f11353b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ImageView f11354c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final TextView f11355d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final TextView f11356e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final TextView f11357f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ShapeTextView f11358g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ShapeTextView f11359h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final TextView f11360i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final TextView f11361j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final TextView f11362k0;
    public long l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11330m0 = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 41);
        sparseIntArray.put(R.id.inviteBtn, 42);
        sparseIntArray.put(R.id.inviteCode, 43);
        sparseIntArray.put(R.id.inviteNum, 44);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0907j1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 45, f11330m0);
        super(view, (ShapeLinearLayout) objArrF[31], (ShapeLinearLayout) objArrF[34], (FrameLayout) objArrF[42], (TextView) objArrF[43], (LinearLayout) objArrF[44], (ShapeTextView) objArrF[4], (LinearLayout) objArrF[39], (RecyclerView) objArrF[38], (RecyclerView) objArrF[16], (StateLayout) objArrF[1], (TextView) objArrF[2], (TitleBar) objArrF[41]);
        this.l0 = -1L;
        this.f11309r.setTag(null);
        this.f11310s.setTag(null);
        this.f11314w.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11331E = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[10];
        this.f11332F = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[11];
        this.f11333G = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[12];
        this.H = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[13];
        this.f11334I = textView4;
        textView4.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[14];
        this.f11335J = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView5 = (TextView) objArrF[15];
        this.f11336K = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrF[17];
        this.f11337L = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrF[18];
        this.f11338M = textView7;
        textView7.setTag(null);
        ProgressBar progressBar = (ProgressBar) objArrF[19];
        this.f11339N = progressBar;
        progressBar.setTag(null);
        TextView textView8 = (TextView) objArrF[20];
        this.f11340O = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArrF[21];
        this.f11341P = textView9;
        textView9.setTag(null);
        TextView textView10 = (TextView) objArrF[22];
        this.f11342Q = textView10;
        textView10.setTag(null);
        TextView textView11 = (TextView) objArrF[23];
        this.f11343R = textView11;
        textView11.setTag(null);
        TextView textView12 = (TextView) objArrF[24];
        this.f11344S = textView12;
        textView12.setTag(null);
        TextView textView13 = (TextView) objArrF[25];
        this.f11345T = textView13;
        textView13.setTag(null);
        TextView textView14 = (TextView) objArrF[26];
        this.f11346U = textView14;
        textView14.setTag(null);
        TextView textView15 = (TextView) objArrF[27];
        this.f11347V = textView15;
        textView15.setTag(null);
        ShapeLinearLayout shapeLinearLayout2 = (ShapeLinearLayout) objArrF[28];
        this.f11348W = shapeLinearLayout2;
        shapeLinearLayout2.setTag(null);
        TextView textView16 = (TextView) objArrF[29];
        this.f11349X = textView16;
        textView16.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[3];
        this.f11350Y = shapeTextView;
        shapeTextView.setTag(null);
        TextView textView17 = (TextView) objArrF[30];
        this.f11351Z = textView17;
        textView17.setTag(null);
        ImageView imageView = (ImageView) objArrF[32];
        this.f11352a0 = imageView;
        imageView.setTag(null);
        TextView textView18 = (TextView) objArrF[33];
        this.f11353b0 = textView18;
        textView18.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[35];
        this.f11354c0 = imageView2;
        imageView2.setTag(null);
        TextView textView19 = (TextView) objArrF[36];
        this.f11355d0 = textView19;
        textView19.setTag(null);
        TextView textView20 = (TextView) objArrF[37];
        this.f11356e0 = textView20;
        textView20.setTag(null);
        TextView textView21 = (TextView) objArrF[40];
        this.f11357f0 = textView21;
        textView21.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[5];
        this.f11358g0 = shapeTextView2;
        shapeTextView2.setTag(null);
        ShapeTextView shapeTextView3 = (ShapeTextView) objArrF[6];
        this.f11359h0 = shapeTextView3;
        shapeTextView3.setTag(null);
        TextView textView22 = (TextView) objArrF[7];
        this.f11360i0 = textView22;
        textView22.setTag(null);
        TextView textView23 = (TextView) objArrF[8];
        this.f11361j0 = textView23;
        textView23.setTag(null);
        TextView textView24 = (TextView) objArrF[9];
        this.f11362k0 = textView24;
        textView24.setTag(null);
        this.f11315x.setTag(null);
        this.f11316y.setTag(null);
        this.f11317z.setTag(null);
        this.f11305A.setTag(null);
        this.f11306B.setTag(null);
        v(view);
        synchronized (this) {
            this.l0 = 524288L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0155  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 1580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0907j1.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.l0 != 0;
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
                    this.l0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 1024;
                    break;
                }
                return true;
            case 11:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.l0 |= 131072;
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
        this.f11308D = (q4.u) obj;
        synchronized (this) {
            this.l0 |= 262144;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
