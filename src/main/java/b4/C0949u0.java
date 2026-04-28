package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0949u0 extends AbstractC0945t0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final SparseIntArray f11581E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11582A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ImageView f11583B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11584C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f11585D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11586y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f11587z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11581E = sparseIntArray;
        sparseIntArray.put(R.id.fl_web, 11);
        sparseIntArray.put(R.id.ll_video, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0949u0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 13, f11581E);
        FrameLayout frameLayout = (FrameLayout) objArrF[11];
        super(view, frameLayout, (StateLayout) objArrF[2], (ShapeTextView) objArrF[9], (TitleBar) objArrF[1], (TextView) objArrF[4], (TextView) objArrF[5]);
        this.f11585D = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[10];
        this.f11586y = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArrF[3];
        this.f11587z = imageView;
        imageView.setTag(null);
        TextView textView2 = (TextView) objArrF[6];
        this.f11582A = textView2;
        textView2.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[7];
        this.f11583B = imageView2;
        imageView2.setTag(null);
        TextView textView3 = (TextView) objArrF[8];
        this.f11584C = textView3;
        textView3.setTag(null);
        this.f11562s.setTag(null);
        this.f11563t.setTag(null);
        this.f11564u.setTag(null);
        this.f11565v.setTag(null);
        this.f11566w.setTag(null);
        v(view);
        synchronized (this) {
            this.f11585D = 8L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0949u0.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11585D != 0;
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
                this.f11585D |= 1;
            }
            return true;
        }
        if (i7 != 1) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f11585D |= 2;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11567x = (k4.w) obj;
        synchronized (this) {
            this.f11585D |= 4;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
