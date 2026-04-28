package lc;

import Pb.C0595c;
import Pb.I;
import Pb.b0;
import dc.D;
import dc.InterfaceC3339j;
import dc.J;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f34267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34269c;

    public b(Rb.f fVar, String str, String str2) {
        this.f34268b = str;
        this.f34269c = str2;
        this.f34267a = U8.b.d(new C0595c((J) fVar.f7099c.get(1), fVar, 2));
    }

    @Override // Pb.b0
    public final long contentLength() {
        try {
            String str = this.f34269c;
            if (str != null) {
                return Long.parseLong(str);
            }
            return -1L;
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // Pb.b0
    public final Pb.J contentType() {
        String str = this.f34268b;
        if (str == null) {
            return null;
        }
        Pattern pattern = Pb.J.f6422d;
        return I.b(str);
    }

    @Override // Pb.b0
    public final InterfaceC3339j source() {
        return this.f34267a;
    }
}
