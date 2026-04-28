package H0;

import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: renamed from: H0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0481b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0481b f3594c = new C0481b(new int[]{2}, 8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0481b f3595d = new C0481b(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3596e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3598b;

    public C0481b(int[] iArr, int i7) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f3597a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f3597a = new int[0];
        }
        this.f3598b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0481b)) {
            return false;
        }
        C0481b c0481b = (C0481b) obj;
        return Arrays.equals(this.f3597a, c0481b.f3597a) && this.f3598b == c0481b.f3598b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f3597a) * 31) + this.f3598b;
    }

    public final String toString() {
        String string = Arrays.toString(this.f3597a);
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(67, string));
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(this.f3598b);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
