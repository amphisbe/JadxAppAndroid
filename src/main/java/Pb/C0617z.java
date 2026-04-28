package Pb;

import dc.C3337h;
import dc.InterfaceC3338i;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Pb.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0617z extends V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f6646c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6648b;

    static {
        Pattern pattern = J.f6422d;
        f6646c = I.a("application/x-www-form-urlencoded");
    }

    public C0617z(ArrayList encodedNames, ArrayList encodedValues) {
        Intrinsics.checkNotNullParameter(encodedNames, "encodedNames");
        Intrinsics.checkNotNullParameter(encodedValues, "encodedValues");
        this.f6647a = Qb.c.w(encodedNames);
        this.f6648b = Qb.c.w(encodedValues);
    }

    public final long a(InterfaceC3338i interfaceC3338i, boolean z3) throws EOFException {
        C3337h c3337hZ;
        if (z3) {
            c3337hZ = new C3337h();
        } else {
            Intrinsics.checkNotNull(interfaceC3338i);
            c3337hZ = interfaceC3338i.z();
        }
        List list = this.f6647a;
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (i7 > 0) {
                c3337hZ.U(38);
            }
            c3337hZ.c0((String) list.get(i7));
            c3337hZ.U(61);
            c3337hZ.c0((String) this.f6648b.get(i7));
        }
        if (!z3) {
            return 0L;
        }
        long j = c3337hZ.f31223b;
        c3337hZ.k();
        return j;
    }

    @Override // Pb.V
    public final long contentLength() {
        return a(null, true);
    }

    @Override // Pb.V
    public final J contentType() {
        return f6646c;
    }

    @Override // Pb.V
    public final void writeTo(InterfaceC3338i sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        a(sink, false);
    }
}
