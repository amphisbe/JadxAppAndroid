package n5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f34981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f34982b;

    public p(byte[] bArr, byte[] bArr2) {
        this.f34981a = bArr;
        this.f34982b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b8 = (B) obj;
        boolean z3 = b8 instanceof p;
        if (Arrays.equals(this.f34981a, z3 ? ((p) b8).f34981a : ((p) b8).f34981a)) {
            if (Arrays.equals(this.f34982b, z3 ? ((p) b8).f34982b : ((p) b8).f34982b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f34981a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f34982b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f34981a) + ", encryptedBlob=" + Arrays.toString(this.f34982b) + "}";
    }
}
