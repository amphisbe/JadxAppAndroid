package o5;

import java.util.Arrays;
import l5.C3845b;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3845b f35512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35513b;

    public k(C3845b c3845b, byte[] bArr) {
        if (c3845b == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f35512a = c3845b;
        this.f35513b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f35512a.equals(kVar.f35512a)) {
            return Arrays.equals(this.f35513b, kVar.f35513b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f35512a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f35513b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f35512a + ", bytes=[...]}";
    }
}
