package y6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class H extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f39463b;

    public H(String str, byte[] bArr) {
        this.f39462a = str;
        this.f39463b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (this.f39462a.equals(((H) s0Var).f39462a)) {
            if (Arrays.equals(this.f39463b, (s0Var instanceof H ? (H) s0Var : (H) s0Var).f39463b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f39462a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f39463b);
    }

    public final String toString() {
        return "File{filename=" + this.f39462a + ", contents=" + Arrays.toString(this.f39463b) + "}";
    }
}
