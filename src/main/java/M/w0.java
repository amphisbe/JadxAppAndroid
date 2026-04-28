package M;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f5574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5575d;

    public w0(int i7, Interpolator interpolator, long j) {
        this.f5572a = i7;
        this.f5574c = interpolator;
        this.f5575d = j;
    }

    public long a() {
        return this.f5575d;
    }

    public float b() {
        Interpolator interpolator = this.f5574c;
        return interpolator != null ? interpolator.getInterpolation(this.f5573b) : this.f5573b;
    }

    public int c() {
        return this.f5572a;
    }

    public void d(float f5) {
        this.f5573b = f5;
    }
}
