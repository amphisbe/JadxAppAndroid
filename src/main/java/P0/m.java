package P0;

import A0.A;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f6251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f6252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f6254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6258i;
    public int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6262o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f6263p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6264q;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m(android.content.Context r6) {
        /*
            r5 = this;
            r5.<init>()
            P0.d r0 = new P0.d
            r0.<init>()
            P0.c r1 = new P0.c
            r1.<init>()
            r0.f6195a = r1
            P0.c r1 = new P0.c
            r1.<init>()
            r0.f6196b = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f6198d = r1
            r5.f6250a = r0
            r0 = 0
            if (r6 == 0) goto L52
            android.content.Context r6 = r6.getApplicationContext()
            int r3 = A0.A.f7a
            r4 = 17
            if (r3 < r4) goto L3c
            java.lang.String r3 = "display"
            java.lang.Object r3 = r6.getSystemService(r3)
            android.hardware.display.DisplayManager r3 = (android.hardware.display.DisplayManager) r3
            if (r3 == 0) goto L3c
            P0.k r4 = new P0.k
            r4.<init>(r3)
            goto L3d
        L3c:
            r4 = r0
        L3d:
            if (r4 != 0) goto L53
            java.lang.String r3 = "window"
            java.lang.Object r6 = r6.getSystemService(r3)
            android.view.WindowManager r6 = (android.view.WindowManager) r6
            if (r6 == 0) goto L52
            R1.q r3 = new R1.q
            r4 = 26
            r3.<init>(r6, r4)
            r4 = r3
            goto L53
        L52:
            r4 = r0
        L53:
            r5.f6251b = r4
            if (r4 == 0) goto L59
            P0.l r0 = P0.l.f6245e
        L59:
            r5.f6252c = r0
            r5.k = r1
            r5.f6259l = r1
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.f6255f = r6
            r6 = 1065353216(0x3f800000, float:1.0)
            r5.f6258i = r6
            r6 = 0
            r5.j = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.m.<init>(android.content.Context):void");
    }

    public final void a() {
        Surface surface;
        if (A.f7a < 30 || (surface = this.f6254e) == null || this.j == Integer.MIN_VALUE || this.f6257h == 0.0f) {
            return;
        }
        this.f6257h = 0.0f;
        i.a(surface, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r9 = this;
            int r0 = A0.A.f7a
            r1 = 30
            if (r0 < r1) goto L8d
            android.view.Surface r0 = r9.f6254e
            if (r0 != 0) goto Lc
            goto L8d
        Lc:
            P0.d r0 = r9.f6250a
            P0.c r2 = r0.f6195a
            boolean r2 = r2.a()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 == 0) goto L39
            P0.c r2 = r0.f6195a
            boolean r2 = r2.a()
            if (r2 == 0) goto L37
            P0.c r2 = r0.f6195a
            long r4 = r2.f6191e
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L2b
            goto L2e
        L2b:
            long r6 = r2.f6192f
            long r6 = r6 / r4
        L2e:
            double r4 = (double) r6
            r6 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r6 = r6 / r4
            float r2 = (float) r6
            goto L3b
        L37:
            r2 = r3
            goto L3b
        L39:
            float r2 = r9.f6255f
        L3b:
            float r4 = r9.f6256g
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 != 0) goto L42
            return
        L42:
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 == 0) goto L80
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 == 0) goto L80
            P0.c r1 = r0.f6195a
            boolean r1 = r1.a()
            if (r1 == 0) goto L71
            P0.c r1 = r0.f6195a
            boolean r1 = r1.a()
            if (r1 == 0) goto L5f
            P0.c r0 = r0.f6195a
            long r0 = r0.f6192f
            goto L64
        L5f:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L64:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L71
            r0 = 1017370378(0x3ca3d70a, float:0.02)
            goto L73
        L71:
            r0 = 1065353216(0x3f800000, float:1.0)
        L73:
            float r1 = r9.f6256g
            float r1 = r2 - r1
            float r1 = java.lang.Math.abs(r1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L8d
            goto L87
        L80:
            if (r5 == 0) goto L83
            goto L87
        L83:
            int r0 = r0.f6199e
            if (r0 < r1) goto L8d
        L87:
            r9.f6256g = r2
            r0 = 0
            r9.c(r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.m.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(boolean r4) {
        /*
            r3 = this;
            int r0 = A0.A.f7a
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f6254e
            if (r0 == 0) goto L30
            int r1 = r3.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f6253d
            if (r1 == 0) goto L21
            float r1 = r3.f6256g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f6258i
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f6257h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            return
        L2b:
            r3.f6257h = r1
            P0.i.a(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.m.c(boolean):void");
    }
}
