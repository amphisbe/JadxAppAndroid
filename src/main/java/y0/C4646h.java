package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* JADX INFO: renamed from: y0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4646h implements InterfaceC4644f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f39114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39115e;

    public C4646h(int i7, int i9, int i10, byte[] bArr) {
        this.f39111a = i7;
        this.f39112b = i9;
        this.f39113c = i10;
        this.f39114d = bArr;
    }

    public static int a(int i7) {
        if (i7 == 1) {
            return 1;
        }
        if (i7 != 9) {
            return (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : -1;
        }
        return 6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4646h.class != obj.getClass()) {
            return false;
        }
        C4646h c4646h = (C4646h) obj;
        return this.f39111a == c4646h.f39111a && this.f39112b == c4646h.f39112b && this.f39113c == c4646h.f39113c && Arrays.equals(this.f39114d, c4646h.f39114d);
    }

    public final int hashCode() {
        if (this.f39115e == 0) {
            this.f39115e = Arrays.hashCode(this.f39114d) + ((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f39111a) * 31) + this.f39112b) * 31) + this.f39113c) * 31);
        }
        return this.f39115e;
    }

    public final String toString() {
        boolean z3 = this.f39114d != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(this.f39111a);
        sb2.append(", ");
        sb2.append(this.f39112b);
        sb2.append(", ");
        sb2.append(this.f39113c);
        sb2.append(", ");
        sb2.append(z3);
        sb2.append(")");
        return sb2.toString();
    }
}
