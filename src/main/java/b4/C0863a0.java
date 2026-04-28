package b4;

import android.view.View;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0863a0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PSPlayLoadingView f11103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11104s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0863a0(View view) {
        super(view, 0, null);
        PSPlayLoadingView pSPlayLoadingView = (PSPlayLoadingView) AbstractC3574m.f(view, 1, null)[0];
        this.f11103r = pSPlayLoadingView;
        this.f11104s = -1L;
        this.f11103r.setTag(null);
        v(view);
        synchronized (this) {
            this.f11104s = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11104s = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11104s != 0;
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
