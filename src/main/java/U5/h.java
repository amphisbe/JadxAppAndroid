package U5;

import android.animation.ObjectAnimator;
import java.util.ArrayList;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends I2.b {
    public static final int[] k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f7795l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f7796m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f7797n = new g("animationFraction", 0, Float.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final g f7798o = new g("completeEndFraction", 1, Float.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObjectAnimator f7799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f7800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4480a f7801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f7802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7805i;
    public c j;

    public h(i iVar) {
        ArrayList arrayList = new ArrayList();
        this.f3897b = arrayList;
        arrayList.add(new n());
        this.f7803g = 0;
        this.j = null;
        this.f7802f = iVar;
        this.f7801e = new C4480a(1);
    }

    public final void n() {
        int i7 = 0;
        if (this.f7799c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f7797n, 0.0f, 1.0f);
            this.f7799c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f7799c.setInterpolator(null);
            this.f7799c.setRepeatCount(-1);
            this.f7799c.addListener(new f(this, i7));
        }
        if (this.f7800d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f7798o, 0.0f, 1.0f);
            this.f7800d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f7800d.setInterpolator(this.f7801e);
            this.f7800d.addListener(new f(this, 1));
        }
        this.f7803g = 0;
        ((n) ((ArrayList) this.f3897b).get(0)).f7834c = this.f7802f.f7808c[0];
        this.f7805i = 0.0f;
        this.f7799c.start();
    }
}
