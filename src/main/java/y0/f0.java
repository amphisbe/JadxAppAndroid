package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f39103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f39104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f39106d;

    public f0(Y y10, int[] iArr, int i7, boolean[] zArr) {
        int length = iArr.length;
        int i9 = y10.f39027a;
        A0.b.e(i9 == length && i9 == zArr.length);
        this.f39103a = y10;
        this.f39104b = (int[]) iArr.clone();
        this.f39105c = i7;
        this.f39106d = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f39105c == f0Var.f39105c && this.f39103a.equals(f0Var.f39103a) && Arrays.equals(this.f39104b, f0Var.f39104b) && Arrays.equals(this.f39106d, f0Var.f39106d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f39106d) + ((((Arrays.hashCode(this.f39104b) + (this.f39103a.hashCode() * 31)) * 31) + this.f39105c) * 31);
    }
}
