package K8;

import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4757b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f4761f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4756a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4759d = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4758c = AnimationUtils.currentAnimationTimeMillis();

    public e(h hVar, float f5, int i7) {
        this.f4761f = hVar;
        this.f4760e = f5;
        this.f4757b = i7;
        hVar.f4851y0.postDelayed(this, 10);
        V6.c cVar = hVar.f4853z0;
        if (f5 > 0.0f) {
            cVar.G(M8.b.PullDownToRefresh);
        } else {
            cVar.G(M8.b.PullUpToLoad);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f4761f;
        if (hVar.f4790J0 != this || hVar.f4773A0.f5806f) {
            return;
        }
        int iAbs = Math.abs(hVar.f4807b);
        int i7 = this.f4757b;
        if (iAbs < Math.abs(i7)) {
            double d9 = this.f4760e;
            this.f4756a = this.f4756a + 1;
            this.f4760e = (float) (Math.pow(0.949999988079071d, r1 * 2) * d9);
        } else if (i7 != 0) {
            double d10 = this.f4760e;
            this.f4756a = this.f4756a + 1;
            this.f4760e = (float) (Math.pow(0.44999998807907104d, r1 * 2) * d10);
        } else {
            double d11 = this.f4760e;
            this.f4756a = this.f4756a + 1;
            this.f4760e = (float) (Math.pow(0.8500000238418579d, r1 * 2) * d11);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f5 = this.f4760e * (((jCurrentAnimationTimeMillis - this.f4758c) * 1.0f) / 1000.0f);
        if (Math.abs(f5) >= 1.0f) {
            this.f4758c = jCurrentAnimationTimeMillis;
            float f10 = this.f4759d + f5;
            this.f4759d = f10;
            hVar.u(f10);
            hVar.f4851y0.postDelayed(this, 10);
            return;
        }
        M8.b bVar = hVar.f4775B0;
        boolean z3 = bVar.f5804d;
        if (z3 && bVar.f5801a) {
            hVar.f4853z0.G(M8.b.PullDownCanceled);
        } else if (z3 && bVar.f5802b) {
            hVar.f4853z0.G(M8.b.PullUpCanceled);
        }
        hVar.f4790J0 = null;
        if (Math.abs(hVar.f4807b) >= Math.abs(i7)) {
            hVar.m(i7, 0, hVar.f4852z, Math.min(Math.max((int) (Math.abs(hVar.f4807b - i7) / Q8.b.f6751a), 30), 100) * 10);
        }
    }
}
