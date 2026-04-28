package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeEditText;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class G2 extends F2 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final SparseIntArray f10739N;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextView f10740I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f10741J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f10742K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final R0.G f10743L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f10744M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10739N = sparseIntArray;
        sparseIntArray.put(R.id.titleBar, 11);
        sparseIntArray.put(R.id.back, 12);
        sparseIntArray.put(R.id.clear, 13);
        sparseIntArray.put(R.id.historyTitle, 14);
        sparseIntArray.put(R.id.clearHistory, 15);
        sparseIntArray.put(R.id.emptyLayout, 16);
        sparseIntArray.put(R.id.recommendedTitle, 17);
        sparseIntArray.put(R.id.page, 18);
        sparseIntArray.put(R.id.resultRv, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 20, f10739N);
        super(view, (ImageView) objArrF[12], (ImageView) objArrF[13], (ImageView) objArrF[15], (ShapeEditText) objArrF[1], (ShapeTextView) objArrF[7], (LinearLayout) objArrF[16], (RecyclerView) objArrF[5], (LinearLayout) objArrF[14], (PageRefreshLayout) objArrF[18], (RecyclerView) objArrF[9], (LinearLayout) objArrF[17], (TextView) objArrF[10], (RecyclerView) objArrF[19], (TextView) objArrF[2], (StateLayout) objArrF[3], (LinearLayout) objArrF[11]);
        this.f10743L = new R0.G(this, 7);
        this.f10744M = -1L;
        this.f10706u.setTag(null);
        this.f10707v.setTag(null);
        this.f10709x.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[4];
        this.f10740I = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[6];
        this.f10741J = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[8];
        this.f10742K = textView3;
        textView3.setTag(null);
        this.f10696A.setTag(null);
        this.f10698C.setTag(null);
        this.f10700E.setTag(null);
        this.f10701F.setTag(null);
        v(view);
        synchronized (this) {
            this.f10744M = 64L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.G2.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10744M != 0;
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
                this.f10744M |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10744M |= 2;
            }
            return true;
        }
        if (i7 == 2) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10744M |= 4;
            }
            return true;
        }
        if (i7 == 3) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f10744M |= 8;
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
            this.f10744M |= 16;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.H = (z4.k) obj;
        synchronized (this) {
            this.f10744M |= 32;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
