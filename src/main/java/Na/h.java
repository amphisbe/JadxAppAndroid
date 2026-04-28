package Na;

import K9.AbstractC0528l;
import Za.B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5979a = new h();

    public final b a(List list, InterfaceC3787B interfaceC3787B, ha.k kVar) {
        List listC1 = K9.t.c1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listC1.iterator();
        while (it.hasNext()) {
            g gVarB = b(it.next(), null);
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        if (interfaceC3787B == null) {
            return new b(arrayList, new Aa.b(kVar, 7));
        }
        B bQ = interfaceC3787B.c().q(kVar);
        Intrinsics.checkNotNullExpressionValue(bQ, "getPrimitiveArrayKotlinType(...)");
        return new x(arrayList, bQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [K9.w] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [Na.h] */
    public final g b(Object obj, InterfaceC3787B interfaceC3787B) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new v(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new k(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch = (Character) obj;
            ch.getClass();
            return new e(ch);
        }
        if (obj instanceof Float) {
            return new c(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new c(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new c(bool);
        }
        if (obj instanceof String) {
            return new w((String) obj);
        }
        boolean z3 = obj instanceof byte[];
        ?? X9 = K9.w.f4882a;
        int i7 = 0;
        if (z3) {
            byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    Intrinsics.checkNotNullParameter(bArr, "<this>");
                    X9 = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i7 < length2) {
                        X9.add(Byte.valueOf(bArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Byte.valueOf(bArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.f32846h);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    Intrinsics.checkNotNullParameter(sArr, "<this>");
                    X9 = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i7 < length4) {
                        X9.add(Short.valueOf(sArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Short.valueOf(sArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.f32847i);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            int length5 = iArr.length;
            ?? G02 = X9;
            if (length5 != 0) {
                G02 = length5 != 1 ? AbstractC0528l.G0(iArr) : Yb.l.X(Integer.valueOf(iArr[0]));
            }
            return a(G02, interfaceC3787B, ha.k.j);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            int length6 = jArr.length;
            if (length6 != 0) {
                if (length6 != 1) {
                    Intrinsics.checkNotNullParameter(jArr, "<this>");
                    X9 = new ArrayList(jArr.length);
                    int length7 = jArr.length;
                    while (i7 < length7) {
                        X9.add(Long.valueOf(jArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Long.valueOf(jArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.f32848l);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            Intrinsics.checkNotNullParameter(cArr, "<this>");
            int length8 = cArr.length;
            if (length8 != 0) {
                if (length8 != 1) {
                    Intrinsics.checkNotNullParameter(cArr, "<this>");
                    X9 = new ArrayList(cArr.length);
                    int length9 = cArr.length;
                    while (i7 < length9) {
                        X9.add(Character.valueOf(cArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Character.valueOf(cArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.f32845g);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            int length10 = fArr.length;
            if (length10 != 0) {
                if (length10 != 1) {
                    Intrinsics.checkNotNullParameter(fArr, "<this>");
                    X9 = new ArrayList(fArr.length);
                    int length11 = fArr.length;
                    while (i7 < length11) {
                        X9.add(Float.valueOf(fArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Float.valueOf(fArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.k);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            Intrinsics.checkNotNullParameter(dArr, "<this>");
            int length12 = dArr.length;
            if (length12 != 0) {
                if (length12 != 1) {
                    Intrinsics.checkNotNullParameter(dArr, "<this>");
                    X9 = new ArrayList(dArr.length);
                    int length13 = dArr.length;
                    while (i7 < length13) {
                        X9.add(Double.valueOf(dArr[i7]));
                        i7++;
                    }
                } else {
                    X9 = Yb.l.X(Double.valueOf(dArr[0]));
                }
            }
            return a(X9, interfaceC3787B, ha.k.f32849m);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new u(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        int length14 = zArr.length;
        if (length14 != 0) {
            if (length14 != 1) {
                Intrinsics.checkNotNullParameter(zArr, "<this>");
                X9 = new ArrayList(zArr.length);
                int length15 = zArr.length;
                while (i7 < length15) {
                    X9.add(Boolean.valueOf(zArr[i7]));
                    i7++;
                }
            } else {
                X9 = Yb.l.X(Boolean.valueOf(zArr[0]));
            }
        }
        return a(X9, interfaceC3787B, ha.k.f32844f);
    }
}
