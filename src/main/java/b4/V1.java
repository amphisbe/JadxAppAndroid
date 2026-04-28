package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class V1 extends U1 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final SparseIntArray f11013J;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final FrameLayout f11014B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11015C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11016D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f11017E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ShapeTextView f11018F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ShapeTextView f11019G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f11020I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11013J = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 11);
        sparseIntArray.put(R.id.myPoints, 12);
        sparseIntArray.put(R.id.pointsGetRule, 13);
        sparseIntArray.put(R.id.rewardsRecord, 14);
        sparseIntArray.put(R.id.rankState, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public V1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 16, f11013J);
        super(view, (LinearLayout) objArrF[12], (ImageView) objArrF[13], (StateLayout) objArrF[15], (LinearLayout) objArrF[14], (TextView) objArrF[1], (RecyclerView) objArrF[10], (StateLayout) objArrF[2], (RecyclerView) objArrF[6], (TitleBar) objArrF[11]);
        this.f11020I = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11014B = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[3];
        this.f11015C = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[4];
        this.f11016D = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[5];
        this.f11017E = textView3;
        textView3.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[7];
        this.f11018F = shapeTextView;
        shapeTextView.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[8];
        this.f11019G = shapeTextView2;
        shapeTextView2.setTag(null);
        TextView textView4 = (TextView) objArrF[9];
        this.H = textView4;
        textView4.setTag(null);
        this.f10998v.setTag(null);
        this.f10999w.setTag(null);
        this.f11000x.setTag(null);
        this.f11001y.setTag(null);
        v(view);
        synchronized (this) {
            this.f11020I = 1024L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0122  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.V1.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11020I != 0;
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
                    this.f11020I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11020I |= 256;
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
        this.f10993A = (w4.l) obj;
        synchronized (this) {
            this.f11020I |= 512;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
