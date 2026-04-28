package b4;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0905j extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ViewPager2 f11326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11327s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0905j(View view) {
        super(view, 0, null);
        ViewPager2 viewPager2 = (ViewPager2) AbstractC3574m.f(view, 1, null)[0];
        this.f11326r = viewPager2;
        this.f11327s = -1L;
        this.f11326r.setTag(null);
        v(view);
        synchronized (this) {
            this.f11327s = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11327s = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11327s != 0;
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
