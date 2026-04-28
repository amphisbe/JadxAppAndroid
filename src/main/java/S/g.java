package S;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import n.C3997w0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f7139r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f7141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f7142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1.p f7143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f7144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f7145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f7148i;
    public final float[] j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C3997w0 f7154q;

    public g(C3997w0 c3997w0) {
        a aVar = new a();
        aVar.f7134e = Long.MIN_VALUE;
        aVar.f7136g = -1L;
        aVar.f7135f = 0L;
        this.f7140a = aVar;
        this.f7141b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f7144e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f7145f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f7148i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr5;
        this.f7142c = c3997w0;
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((int) ((1575.0f * f5) + 0.5f)) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((int) ((f5 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f7146g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f7147h = f7139r;
        aVar.f7130a = 500;
        aVar.f7131b = 500;
        this.f7154q = c3997w0;
    }

    public static float b(float f5, float f10, float f11) {
        return f5 > f11 ? f11 : f5 < f10 ? f10 : f5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f7144e
            r0 = r0[r4]
            float[] r1 = r3.f7145f
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f7141b
            if (r6 >= 0) goto L25
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L2d
        L25:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L36
            float r5 = r0.getInterpolation(r5)
        L2d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L37
        L36:
            r5 = r2
        L37:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f7148i
            r0 = r0[r4]
            float[] r1 = r3.j
            r1 = r1[r4]
            float[] r2 = r3.k
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L51
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L51:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: S.g.a(int, float, float, float):float");
    }

    public final float c(float f5, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i7 = this.f7146g;
        if (i7 == 0 || i7 == 1) {
            if (f5 < f10) {
                if (f5 >= 0.0f) {
                    return 1.0f - (f5 / f10);
                }
                if (this.f7152o && i7 == 1) {
                    return 1.0f;
                }
            }
        } else if (i7 == 2 && f5 < 0.0f) {
            return f5 / (-f10);
        }
        return 0.0f;
    }

    public final void d() {
        int i7 = 0;
        if (this.f7150m) {
            this.f7152o = false;
            return;
        }
        a aVar = this.f7140a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i9 = (int) (jCurrentAnimationTimeMillis - aVar.f7134e);
        int i10 = aVar.f7131b;
        if (i9 > i10) {
            i7 = i10;
        } else if (i9 >= 0) {
            i7 = i9;
        }
        aVar.f7138i = i7;
        aVar.f7137h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f7136g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        C3997w0 c3997w0;
        int count;
        a aVar = this.f7140a;
        float f5 = aVar.f7133d;
        int iAbs = (int) (f5 / Math.abs(f5));
        Math.abs(aVar.f7132c);
        if (iAbs == 0 || (count = (c3997w0 = this.f7154q).getCount()) == 0) {
            return false;
        }
        int childCount = c3997w0.getChildCount();
        int firstVisiblePosition = c3997w0.getFirstVisiblePosition();
        int i7 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i7 >= count && c3997w0.getChildAt(childCount - 1).getBottom() <= c3997w0.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && c3997w0.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f7153p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r8 = 3
            if (r0 == r8) goto L16
            goto L7d
        L16:
            r7.d()
            goto L7d
        L1a:
            r7.f7151n = r2
            r7.f7149l = r1
        L1e:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.widget.ListView r4 = r7.f7142c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            S.a r9 = r7.f7140a
            r9.f7132c = r0
            r9.f7133d = r8
            boolean r8 = r7.f7152o
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            C1.p r8 = r7.f7143d
            if (r8 != 0) goto L61
            C1.p r8 = new C1.p
            r9 = 8
            r8.<init>(r7, r9)
            r7.f7143d = r8
        L61:
            r7.f7152o = r2
            r7.f7150m = r2
            boolean r8 = r7.f7149l
            if (r8 != 0) goto L76
            int r8 = r7.f7147h
            if (r8 <= 0) goto L76
            C1.p r9 = r7.f7143d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = M.AbstractC0561e0.f5514a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7b
        L76:
            C1.p r8 = r7.f7143d
            r8.run()
        L7b:
            r7.f7149l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: S.g.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
