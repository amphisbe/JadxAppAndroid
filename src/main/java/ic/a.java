package ic;

import H0.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x[] f33261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f33264d;

    public final void a(long j) {
        int i7 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.f33262b;
        x xVar = this.f33261a[i7];
        for (x xVar2 = xVar; xVar2 != null; xVar2 = (x) xVar2.f3697b) {
            if (xVar2.f3696a == j) {
                return;
            }
        }
        this.f33261a[i7] = new x(j, xVar);
        this.f33264d++;
        if (this.f33264d > this.f33263c) {
            int i9 = this.f33262b;
            int i10 = i9 * 2;
            x[] xVarArr = new x[i10];
            for (x xVar3 : this.f33261a) {
                while (xVar3 != null) {
                    long j9 = xVar3.f3696a;
                    int i11 = ((((int) j9) ^ ((int) (j9 >>> 32))) & Integer.MAX_VALUE) % i10;
                    x xVar4 = (x) xVar3.f3697b;
                    xVar3.f3697b = xVarArr[i11];
                    xVarArr[i11] = xVar3;
                    xVar3 = xVar4;
                }
            }
            this.f33261a = xVarArr;
            this.f33262b = i10;
            this.f33263c = (i9 * 8) / 3;
        }
    }
}
