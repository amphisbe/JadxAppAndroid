package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends N {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final SparseIntArray f10892s;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10893r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10892s = sparseIntArray;
        sparseIntArray.put(R.id.custom_dialog_loading_tv_msg, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 2, f10892s);
        this.f10893r = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        v(view);
        synchronized (this) {
            this.f10893r = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f10893r = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10893r != 0;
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
