package O0;

import A0.A;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6005e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6001a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6002b = 65536;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6006f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a[] f6007g = new a[100];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a[] f6003c = new a[1];

    public final synchronized void a(a[] aVarArr) {
        try {
            int i7 = this.f6006f;
            int length = aVarArr.length + i7;
            a[] aVarArr2 = this.f6007g;
            if (length >= aVarArr2.length) {
                this.f6007g = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i7 + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                a[] aVarArr3 = this.f6007g;
                int i9 = this.f6006f;
                this.f6006f = i9 + 1;
                aVarArr3[i9] = aVar;
            }
            this.f6005e -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(int i7) {
        boolean z3 = i7 < this.f6004d;
        this.f6004d = i7;
        if (z3) {
            c();
        }
    }

    public final synchronized void c() {
        int iMax = Math.max(0, A.g(this.f6004d, this.f6002b) - this.f6005e);
        int i7 = this.f6006f;
        if (iMax >= i7) {
            return;
        }
        Arrays.fill(this.f6007g, iMax, i7, (Object) null);
        this.f6006f = iMax;
    }
}
