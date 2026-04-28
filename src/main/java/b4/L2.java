package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class L2 extends S {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10855w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f10856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f10858u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10859v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10855w = sparseIntArray;
        sparseIntArray.put(R.id.rv, 3);
        sparseIntArray.put(R.id.btn, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10855w);
        FrameLayout frameLayout = (FrameLayout) objArrF[4];
        super(view, frameLayout);
        this.f10859v = -1L;
        FrameLayout frameLayout2 = (FrameLayout) objArrF[0];
        this.f10856s = frameLayout2;
        frameLayout2.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10857t = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f10858u = textView2;
        textView2.setTag(null);
        v(view);
        synchronized (this) {
            this.f10859v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10859v;
            this.f10859v = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f10857t, "check_reward");
            com.bumptech.glide.e.I(this.f10858u, "check_reward");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10859v != 0;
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
