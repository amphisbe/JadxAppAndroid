package M;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f5571e;

    public v0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f5571e = windowInsetsAnimation;
    }

    @Override // M.w0
    public final long a() {
        return this.f5571e.getDurationMillis();
    }

    @Override // M.w0
    public final float b() {
        return this.f5571e.getInterpolatedFraction();
    }

    @Override // M.w0
    public final int c() {
        return this.f5571e.getTypeMask();
    }

    @Override // M.w0
    public final void d(float f5) {
        this.f5571e.setFraction(f5);
    }
}
