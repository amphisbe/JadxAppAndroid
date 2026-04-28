package C1;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f772d;

    public l(int i7) {
        this.f769a = new long[i7];
        this.f770b = new boolean[i7];
        this.f771c = new int[i7];
    }

    public final int[] a() {
        synchronized (this) {
            try {
                if (!this.f772d) {
                    return null;
                }
                long[] jArr = this.f769a;
                int length = jArr.length;
                int i7 = 0;
                int i9 = 0;
                while (i7 < length) {
                    int i10 = i9 + 1;
                    int i11 = 1;
                    boolean z3 = jArr[i7] > 0;
                    boolean[] zArr = this.f770b;
                    if (z3 != zArr[i9]) {
                        int[] iArr = this.f771c;
                        if (!z3) {
                            i11 = 2;
                        }
                        iArr[i9] = i11;
                    } else {
                        this.f771c[i9] = 0;
                    }
                    zArr[i9] = z3;
                    i7++;
                    i9 = i10;
                }
                this.f772d = false;
                return (int[]) this.f771c.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
