package p6;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import k6.AbstractC3777b;
import m.AbstractC3879d;

/* JADX INFO: renamed from: p6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4220i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f36065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36067c;

    public C4220i(Class cls, int i7, int i9) {
        this(q.a(cls), i7, i9);
    }

    public static C4220i a(Class cls) {
        return new C4220i(cls, 1, 0);
    }

    public static C4220i b(q qVar) {
        return new C4220i(qVar, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4220i)) {
            return false;
        }
        C4220i c4220i = (C4220i) obj;
        return this.f36065a.equals(c4220i.f36065a) && this.f36066b == c4220i.f36066b && this.f36067c == c4220i.f36067c;
    }

    public final int hashCode() {
        return ((((this.f36065a.hashCode() ^ 1000003) * 1000003) ^ this.f36066b) * 1000003) ^ this.f36067c;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f36065a);
        sb2.append(", type=");
        int i7 = this.f36066b;
        sb2.append(i7 == 1 ? "required" : i7 == 0 ? "optional" : "set");
        sb2.append(", injection=");
        int i9 = this.f36067c;
        if (i9 == 0) {
            str = DevicePublicKeyStringDef.DIRECT;
        } else if (i9 == 1) {
            str = "provider";
        } else {
            if (i9 != 2) {
                throw new AssertionError(AbstractC3879d.k(i9, "Unsupported injection: "));
            }
            str = "deferred";
        }
        return com.mbridge.msdk.video.bt.component.e.i(sb2, str, "}");
    }

    public C4220i(q qVar, int i7, int i9) {
        AbstractC3777b.f(qVar, "Null dependency anInterface.");
        this.f36065a = qVar;
        this.f36066b = i7;
        this.f36067c = i9;
    }
}
