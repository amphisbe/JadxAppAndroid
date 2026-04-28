package Ja;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Ja.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0501h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0501h f4549c = new C0501h(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f4550a = new A(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4551b;

    public C0501h() {
    }

    public static int c(O o9, Object obj) {
        switch (o9.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return A0.x.i(((Long) obj).longValue());
            case 3:
                return A0.x.i(((Long) obj).longValue());
            case 4:
                return A0.x.c(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return A0.x.h(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported.", e2);
                }
            case 9:
                return ((AbstractC0495b) obj).a();
            case 10:
                return A0.x.f((AbstractC0495b) obj);
            case 11:
                if (obj instanceof AbstractC0498e) {
                    AbstractC0498e abstractC0498e = (AbstractC0498e) obj;
                    return abstractC0498e.size() + A0.x.h(abstractC0498e.size());
                }
                byte[] bArr = (byte[]) obj;
                return A0.x.h(bArr.length) + bArr.length;
            case 12:
                return A0.x.h(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC0508o ? A0.x.c(((InterfaceC0508o) obj).getNumber()) : A0.x.c(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return A0.x.h((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return A0.x.i((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(C0505l c0505l, Object obj) {
        O o9 = c0505l.f4557b;
        boolean z3 = c0505l.f4558c;
        int i7 = c0505l.f4556a;
        if (!z3) {
            int iJ = A0.x.j(i7);
            if (o9 == O.f4521e) {
                iJ *= 2;
            }
            return c(o9, obj) + iJ;
        }
        int iC = 0;
        for (Object obj2 : (List) obj) {
            int iJ2 = A0.x.j(i7);
            if (o9 == O.f4521e) {
                iJ2 *= 2;
            }
            iC += c(o9, obj2) + iJ2;
        }
        return iC;
    }

    public static boolean e(Map.Entry entry) {
        C0505l c0505l = (C0505l) entry.getKey();
        if (c0505l.f4557b.f4525a != P.MESSAGE) {
            return true;
        }
        if (!c0505l.f4558c) {
            Object value = entry.getValue();
            if (value instanceof AbstractC0495b) {
                return ((AbstractC0495b) value).isInitialized();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((AbstractC0495b) it.next()).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public static Object h(H0.v vVar, O o9) {
        switch (o9.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(vVar.m()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(vVar.l()));
            case 2:
                return Long.valueOf(vVar.o());
            case 3:
                return Long.valueOf(vVar.o());
            case 4:
                return Integer.valueOf(vVar.n());
            case 5:
                return Long.valueOf(vVar.m());
            case 6:
                return Integer.valueOf(vVar.l());
            case 7:
                return Boolean.valueOf(vVar.o() != 0);
            case 8:
                int iN = vVar.n();
                int i7 = vVar.f3683a;
                int i9 = vVar.f3685c;
                if (iN > i7 - i9 || iN <= 0) {
                    return iN == 0 ? "" : new String(vVar.k(iN), "UTF-8");
                }
                String str = new String((byte[]) vVar.f3690h, i9, iN, "UTF-8");
                vVar.f3685c += iN;
                return str;
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return vVar.h();
            case 12:
                return Integer.valueOf(vVar.n());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(vVar.l());
            case 15:
                return Long.valueOf(vVar.m());
            case 16:
                int iN2 = vVar.n();
                return Integer.valueOf((-(iN2 & 1)) ^ (iN2 >>> 1));
            case 17:
                long jO = vVar.o();
                return Long.valueOf((-(jO & 1)) ^ (jO >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(Ja.O r2, java.lang.Object r3) {
        /*
            r3.getClass()
            Ja.P r2 = r2.f4525a
            int r2 = r2.ordinal()
            r0 = 1
            r1 = 0
            switch(r2) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L30;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L27;
                case 6: goto L1e;
                case 7: goto L12;
                case 8: goto Lf;
                default: goto Le;
            }
        Le:
            goto L38
        Lf:
            boolean r1 = r3 instanceof Ja.AbstractC0495b
            goto L38
        L12:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof Ja.InterfaceC0508o
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r1 = r0
            goto L38
        L1e:
            boolean r2 = r3 instanceof Ja.AbstractC0498e
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1b
            goto L1c
        L27:
            boolean r1 = r3 instanceof java.lang.String
            goto L38
        L2a:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L38
        L2d:
            boolean r1 = r3 instanceof java.lang.Double
            goto L38
        L30:
            boolean r1 = r3 instanceof java.lang.Float
            goto L38
        L33:
            boolean r1 = r3 instanceof java.lang.Long
            goto L38
        L36:
            boolean r1 = r3 instanceof java.lang.Integer
        L38:
            if (r1 == 0) goto L3b
            return
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Ja.C0501h.j(Ja.O, java.lang.Object):void");
    }

    public static void k(A0.x xVar, O o9, Object obj) {
        switch (o9.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                xVar.getClass();
                xVar.A(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                xVar.getClass();
                xVar.z(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                xVar.C(((Long) obj).longValue());
                break;
            case 3:
                xVar.C(((Long) obj).longValue());
                break;
            case 4:
                xVar.t(((Integer) obj).intValue());
                break;
            case 5:
                xVar.A(((Long) obj).longValue());
                break;
            case 6:
                xVar.z(((Integer) obj).intValue());
                break;
            case 7:
                xVar.w(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                xVar.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                xVar.B(bytes.length);
                xVar.y(bytes);
                break;
            case 9:
                xVar.getClass();
                ((AbstractC0495b) obj).d(xVar);
                break;
            case 10:
                xVar.v((AbstractC0495b) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0498e)) {
                    byte[] bArr = (byte[]) obj;
                    xVar.getClass();
                    xVar.B(bArr.length);
                    xVar.y(bArr);
                } else {
                    AbstractC0498e abstractC0498e = (AbstractC0498e) obj;
                    xVar.getClass();
                    xVar.B(abstractC0498e.size());
                    xVar.x(abstractC0498e);
                }
                break;
            case 12:
                xVar.B(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC0508o)) {
                    xVar.t(((Integer) obj).intValue());
                } else {
                    xVar.t(((InterfaceC0508o) obj).getNumber());
                }
                break;
            case 14:
                xVar.z(((Integer) obj).intValue());
                break;
            case 15:
                xVar.A(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                xVar.B((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                xVar.C((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a(C0505l c0505l, Object obj) {
        List arrayList;
        if (!c0505l.f4558c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        j(c0505l.f4557b, obj);
        A a3 = this.f4550a;
        Object obj2 = a3.get(c0505l);
        if (obj2 == null) {
            arrayList = new ArrayList();
            a3.put(c0505l, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0501h clone() {
        A a3;
        C0501h c0501h = new C0501h();
        int i7 = 0;
        while (true) {
            a3 = this.f4550a;
            if (i7 >= a3.f4499b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) a3.f4499b.get(i7);
            c0501h.i((C0505l) entry.getKey(), entry.getValue());
            i7++;
        }
        for (Map.Entry entry2 : a3.d()) {
            c0501h.i((C0505l) entry2.getKey(), entry2.getValue());
        }
        return c0501h;
    }

    public final void f() {
        if (this.f4551b) {
            return;
        }
        A a3 = this.f4550a;
        if (!a3.f4501d) {
            for (int i7 = 0; i7 < a3.f4499b.size(); i7++) {
                Map.Entry entry = (Map.Entry) a3.f4499b.get(i7);
                if (((C0505l) entry.getKey()).f4558c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : a3.d()) {
                if (((C0505l) entry2.getKey()).f4558c) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!a3.f4501d) {
            a3.f4500c = a3.f4500c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(a3.f4500c);
            a3.f4501d = true;
        }
        this.f4551b = true;
    }

    public final void g(Map.Entry entry) {
        C0505l c0505l = (C0505l) entry.getKey();
        Object value = entry.getValue();
        boolean z3 = c0505l.f4558c;
        A a3 = this.f4550a;
        if (z3) {
            Object arrayList = a3.get(c0505l);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            a3.put(c0505l, arrayList);
            return;
        }
        if (c0505l.f4557b.f4525a != P.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            a3.put(c0505l, value);
            return;
        }
        Object obj2 = a3.get(c0505l);
        if (obj2 != null) {
            a3.put(c0505l, ((AbstractC0495b) obj2).c().c((AbstractC0507n) ((AbstractC0495b) value)).a());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        a3.put(c0505l, value);
    }

    public final void i(C0505l c0505l, Object obj) {
        boolean z3 = c0505l.f4558c;
        O o9 = c0505l.f4557b;
        if (!z3) {
            j(o9, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(o9, it.next());
            }
            obj = arrayList;
        }
        this.f4550a.put(c0505l, obj);
    }

    public C0501h(int i7) {
        f();
    }
}
