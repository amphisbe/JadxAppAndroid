package R0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6794d;

    public D(int i7, byte[] bArr, int i9, int i10) {
        this.f6791a = i7;
        this.f6792b = bArr;
        this.f6793c = i9;
        this.f6794d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d9 = (D) obj;
        return this.f6791a == d9.f6791a && this.f6793c == d9.f6793c && this.f6794d == d9.f6794d && Arrays.equals(this.f6792b, d9.f6792b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f6792b) + (this.f6791a * 31)) * 31) + this.f6793c) * 31) + this.f6794d;
    }
}
