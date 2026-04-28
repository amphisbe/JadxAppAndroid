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
import com.hjq.shape.view.ShapeView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends I0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final SparseIntArray f10804z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f10805x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10806y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10804z = sparseIntArray;
        sparseIntArray.put(R.id.recordIcon, 3);
        sparseIntArray.put(R.id.newState, 4);
        sparseIntArray.put(R.id.state, 5);
        sparseIntArray.put(R.id.rv, 6);
        sparseIntArray.put(R.id.feedback, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f10804z);
        super(view, (ShapeLinearLayout) objArrF[7], (ShapeView) objArrF[4], (FrameLayout) objArrF[3], (RecyclerView) objArrF[6], (StateLayout) objArrF[5], (TitleBar) objArrF[1]);
        this.f10806y = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10805x = textView;
        textView.setTag(null);
        this.f10791w.setTag(null);
        v(view);
        synchronized (this) {
            this.f10806y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10806y;
            this.f10806y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10805x, "help_contact");
            com.facebook.appevents.g.F(this.f10791w, "profile_help");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10806y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        return true;
    }
}
