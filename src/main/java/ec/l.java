package ec;

import K9.F;
import K9.t;
import W9.p;
import dc.A;
import dc.C3337h;
import dc.C3342m;
import dc.D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import m.AbstractC3879d;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {
    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = A.f31173b;
        A aL = B8.c.l("/", false);
        LinkedHashMap linkedHashMapD = F.D(new J9.j(aL, new i(aL)));
        for (i iVar : t.Y0(new R5.l(3), arrayList)) {
            if (((i) linkedHashMapD.put(iVar.f31659a, iVar)) == null) {
                while (true) {
                    A a3 = iVar.f31659a;
                    A aB = a3.b();
                    if (aB != null) {
                        i iVar2 = (i) linkedHashMapD.get(aB);
                        if (iVar2 != null) {
                            iVar2.f31666h.add(a3);
                            break;
                        }
                        i iVar3 = new i(aB);
                        linkedHashMapD.put(aB, iVar3);
                        iVar3.f31666h.add(a3);
                        iVar = iVar3;
                    }
                }
            }
        }
        return linkedHashMapD;
    }

    public static final String b(int i7) {
        StringBuilder sb2 = new StringBuilder("0x");
        AbstractC3777b.g(16);
        String string = Integer.toString(i7, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        return sb2.toString();
    }

    public static final i c(D d9) throws IOException {
        Long lValueOf;
        int i7;
        long j;
        Intrinsics.checkNotNullParameter(d9, "<this>");
        int iL = d9.l();
        if (iL != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(iL));
        }
        d9.skip(4L);
        short sN = d9.n();
        int i9 = sN & 65535;
        if ((sN & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i9));
        }
        int iN = d9.n() & 65535;
        short sN2 = d9.n();
        int i10 = sN2 & 65535;
        short sN3 = d9.n();
        int i11 = sN3 & 65535;
        if (i10 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i11 >> 9) & 127) + 1980, ((i11 >> 5) & 15) - 1, sN3 & 31, (i10 >> 11) & 31, (i10 >> 5) & 63, (sN2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l9 = lValueOf;
        d9.l();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = ((long) d9.l()) & 4294967295L;
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = ((long) d9.l()) & 4294967295L;
        int iN2 = d9.n() & 65535;
        int iN3 = d9.n() & 65535;
        int iN4 = d9.n() & 65535;
        d9.skip(8L);
        Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = ((long) d9.l()) & 4294967295L;
        String strO = d9.o(iN2);
        if (u.G(strO, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if (longRef2.element == 4294967295L) {
            j = 8;
            i7 = iN;
        } else {
            i7 = iN;
            j = 0;
        }
        if (longRef.element == 4294967295L) {
            j += (long) 8;
        }
        if (longRef3.element == 4294967295L) {
            j += (long) 8;
        }
        long j9 = j;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        d(d9, iN3, new j(booleanRef, j9, longRef2, d9, longRef, longRef3));
        if (j9 > 0 && !booleanRef.element) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strO2 = d9.o(iN4);
        String str = A.f31173b;
        return new i(B8.c.l("/", false).d(strO), u.H(strO, "/", false), strO2, longRef.element, longRef2.element, i7, l9, longRef3.element);
    }

    public static final void d(D d9, int i7, p pVar) throws IOException {
        long j = i7;
        while (j != 0) {
            if (j < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iN = d9.n() & 65535;
            long jN = ((long) d9.n()) & 65535;
            long j9 = j - ((long) 4);
            if (j9 < jN) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            d9.v(jN);
            C3337h c3337h = d9.f31185b;
            long j10 = c3337h.f31223b;
            pVar.invoke(Integer.valueOf(iN), Long.valueOf(jN));
            long j11 = (c3337h.f31223b + jN) - j10;
            if (j11 < 0) {
                throw new IOException(AbstractC3879d.k(iN, "unsupported zip: too many bytes processed for "));
            }
            if (j11 > 0) {
                c3337h.skip(j11);
            }
            j = j9 - jN;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C3342m e(D d9, C3342m c3342m) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c3342m != null ? (Long) c3342m.f31237g : 0;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        int iL = d9.l();
        if (iL != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(iL));
        }
        d9.skip(2L);
        short sN = d9.n();
        int i7 = sN & 65535;
        if ((sN & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i7));
        }
        d9.skip(18L);
        long jN = ((long) d9.n()) & 65535;
        int iN = d9.n() & 65535;
        d9.skip(jN);
        if (c3342m == null) {
            d9.skip(iN);
            return null;
        }
        d(d9, iN, new k(d9, objectRef, objectRef2, objectRef3));
        return new C3342m(c3342m.f31232b, c3342m.f31233c, null, (Long) c3342m.f31235e, (Long) objectRef3.element, (Long) objectRef.element, (Long) objectRef2.element);
    }
}
