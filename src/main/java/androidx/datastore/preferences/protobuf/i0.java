package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static boolean a(Object obj, E5.h hVar) throws C0748z {
        int iE = hVar.e();
        int i7 = iE >>> 3;
        int i9 = iE & 7;
        if (i9 == 0) {
            ((h0) obj).c(i7 << 3, Long.valueOf(hVar.y()));
            return true;
        }
        if (i9 == 1) {
            ((h0) obj).c((i7 << 3) | 1, Long.valueOf(hVar.q()));
            return true;
        }
        if (i9 == 2) {
            ((h0) obj).c((i7 << 3) | 2, hVar.h());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw C0748z.b();
            }
            ((h0) obj).c((i7 << 3) | 5, Integer.valueOf(hVar.o()));
            return true;
        }
        h0 h0VarB = h0.b();
        int i10 = i7 << 3;
        int i11 = i10 | 4;
        while (hVar.c() != Integer.MAX_VALUE && a(h0VarB, hVar)) {
        }
        if (i11 != hVar.e()) {
            throw new C0748z("Protocol message end-group tag did not match expected tag.");
        }
        h0VarB.f9820e = false;
        ((h0) obj).c(i10 | 3, h0VarB);
        return true;
    }

    public static h0 b() {
        return h0.b();
    }
}
