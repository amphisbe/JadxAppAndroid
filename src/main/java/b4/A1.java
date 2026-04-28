package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class A1 extends AbstractC0970z1 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final SparseIntArray f10561Q;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final FrameLayout f10562G;
    public final CircleImageView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ShapeFrameLayout f10563I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f10564J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f10565K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final LinearLayout f10566L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f10567M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ImageView f10568N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextView f10569O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f10570P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10561Q = sparseIntArray;
        sparseIntArray.put(R.id.root, 12);
        sparseIntArray.put(R.id.userInfo, 13);
        sparseIntArray.put(R.id.login_reward, 14);
        sparseIntArray.put(R.id.login_reward_tv, 15);
        sparseIntArray.put(R.id.vipLayout, 16);
        sparseIntArray.put(R.id.sll_coin, 17);
        sparseIntArray.put(R.id.tv_coin, 18);
        sparseIntArray.put(R.id.tv_coin_str, 19);
        sparseIntArray.put(R.id.fl_withdrawal, 20);
        sparseIntArray.put(R.id.ll_test, 21);
        sparseIntArray.put(R.id.rightLayout, 22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public A1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 23, f10561Q);
        super(view, (FrameLayout) objArrF[20], (LinearLayout) objArrF[21], (LinearLayout) objArrF[14], (TextView) objArrF[15], (TextView) objArrF[2], (LinearLayout) objArrF[22], (LinearLayout) objArrF[12], (RecyclerView) objArrF[11], (ShapeLinearLayout) objArrF[17], (TextView) objArrF[18], (TextView) objArrF[19], (LinearLayout) objArrF[13], (LinearLayout) objArrF[16], (TextView) objArrF[6]);
        this.f10570P = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10562G = frameLayout;
        frameLayout.setTag(null);
        CircleImageView circleImageView = (CircleImageView) objArrF[1];
        this.H = circleImageView;
        circleImageView.setTag(null);
        ShapeFrameLayout shapeFrameLayout = (ShapeFrameLayout) objArrF[10];
        this.f10563I = shapeFrameLayout;
        shapeFrameLayout.setTag(null);
        TextView textView = (TextView) objArrF[3];
        this.f10564J = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[4];
        this.f10565K = textView2;
        textView2.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrF[5];
        this.f10566L = linearLayout;
        linearLayout.setTag(null);
        TextView textView3 = (TextView) objArrF[7];
        this.f10567M = textView3;
        textView3.setTag(null);
        ImageView imageView = (ImageView) objArrF[8];
        this.f10568N = imageView;
        imageView.setTag(null);
        TextView textView4 = (TextView) objArrF[9];
        this.f10569O = textView4;
        textView4.setTag(null);
        this.f11725v.setTag(null);
        this.f11728y.setTag(null);
        this.f11719E.setTag(null);
        v(view);
        synchronized (this) {
            this.f10570P = 64L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[PHI: r2
  0x004b: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:9:0x0020, B:23:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.A1.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10570P != 0;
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
                this.f10570P |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10570P |= 2;
            }
            return true;
        }
        if (i7 == 2) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10570P |= 4;
            }
            return true;
        }
        if (i7 == 3) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10570P |= 8;
            }
            return true;
        }
        if (i7 != 4) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10570P |= 16;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11720F = (v4.m) obj;
        synchronized (this) {
            this.f10570P |= 32;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
