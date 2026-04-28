package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f9785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f9786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f9787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f9788d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f9785a = cls;
        f9786b = A(false);
        f9787c = A(true);
        f9788d = new i0();
    }

    public static i0 A(boolean z3) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (i0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void B(i0 i0Var, AbstractC0743u abstractC0743u, AbstractC0743u abstractC0743u2) {
        i0Var.getClass();
        h0 h0Var = abstractC0743u.unknownFields;
        h0 h0Var2 = abstractC0743u2.unknownFields;
        if (!h0Var2.equals(h0.f9815f)) {
            int i7 = h0Var.f9816a + h0Var2.f9816a;
            int[] iArrCopyOf = Arrays.copyOf(h0Var.f9817b, i7);
            System.arraycopy(h0Var2.f9817b, 0, iArrCopyOf, h0Var.f9816a, h0Var2.f9816a);
            Object[] objArrCopyOf = Arrays.copyOf(h0Var.f9818c, i7);
            System.arraycopy(h0Var2.f9818c, 0, objArrCopyOf, h0Var.f9816a, h0Var2.f9816a);
            h0Var = new h0(i7, iArrCopyOf, objArrCopyOf, true);
        }
        abstractC0743u.unknownFields = h0Var;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.T(i7, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11++;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.R(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static void E(int i7, List list, I i9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        i9.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((C0732i) i9.f9744a).U(i7, (C0729f) list.get(i10));
        }
    }

    public static void F(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                double dDoubleValue = ((Double) list.get(i10)).doubleValue();
                c0732i.getClass();
                c0732i.Y(i7, Double.doubleToRawLongBits(dDoubleValue));
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 8;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.Z(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void G(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.a0(i7, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += C0732i.C(((Integer) list.get(i11)).intValue());
        }
        c0732i.g0(iC);
        while (i10 < list.size()) {
            c0732i.b0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void H(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.W(i7, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 4;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.X(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void I(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.Y(i7, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 8;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.Z(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void J(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                float fFloatValue = ((Float) list.get(i10)).floatValue();
                c0732i.getClass();
                c0732i.W(i7, Float.floatToRawIntBits(fFloatValue));
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 4;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.X(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void K(int i7, List list, I i9, a0 a0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i9.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            i9.h(i7, list.get(i10), a0Var);
        }
    }

    public static void L(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.a0(i7, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iC = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iC += C0732i.C(((Integer) list.get(i11)).intValue());
        }
        c0732i.g0(iC);
        while (i10 < list.size()) {
            c0732i.b0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void M(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.h0(i7, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += C0732i.O(((Long) list.get(i11)).longValue());
        }
        c0732i.g0(iO);
        while (i10 < list.size()) {
            c0732i.i0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void N(int i7, List list, I i9, a0 a0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        i9.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            i9.k(i7, list.get(i10), a0Var);
        }
    }

    public static void O(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.W(i7, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 4;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.X(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void P(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.Y(i7, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0732i.f9821h;
            i11 += 8;
        }
        c0732i.g0(i11);
        while (i10 < list.size()) {
            c0732i.Z(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void Q(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                c0732i.f0(i7, (iIntValue >> 31) ^ (iIntValue << 1));
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iM = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iIntValue2 = ((Integer) list.get(i11)).intValue();
            iM += C0732i.M((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0732i.g0(iM);
        while (i10 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i10)).intValue();
            c0732i.g0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i10++;
        }
    }

    public static void R(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                c0732i.h0(i7, (jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jLongValue2 = ((Long) list.get(i11)).longValue();
            iO += C0732i.O((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0732i.g0(iO);
        while (i10 < list.size()) {
            long jLongValue3 = ((Long) list.get(i10)).longValue();
            c0732i.i0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i10++;
        }
    }

    public static void S(int i7, List list, I i9) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        i9.getClass();
        boolean z3 = list instanceof C;
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.c0(i7, (String) list.get(i10));
                i10++;
            }
            return;
        }
        C c5 = (C) list;
        while (i10 < list.size()) {
            Object raw = c5.getRaw(i10);
            if (raw instanceof String) {
                c0732i.c0(i7, (String) raw);
            } else {
                c0732i.U(i7, (C0729f) raw);
            }
            i10++;
        }
    }

    public static void T(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.f0(i7, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iM = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM += C0732i.M(((Integer) list.get(i11)).intValue());
        }
        c0732i.g0(iM);
        while (i10 < list.size()) {
            c0732i.g0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void U(int i7, List list, I i9, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0732i c0732i = (C0732i) i9.f9744a;
        int i10 = 0;
        if (!z3) {
            while (i10 < list.size()) {
                c0732i.h0(i7, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0732i.e0(i7, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += C0732i.O(((Long) list.get(i11)).longValue());
        }
        c0732i.g0(iO);
        while (i10 < list.size()) {
            c0732i.i0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static int a(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0732i.s(i7) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = C0732i.K(i7) * size;
        for (int i9 = 0; i9 < list.size(); i9++) {
            iK += C0732i.u((C0729f) list.get(i9));
        }
        return iK;
    }

    public static int d(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0744v) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iC = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iC += C0732i.C(((Integer) list.get(i7)).intValue());
        }
        return iC;
    }

    public static int f(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0732i.x(i7) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0732i.y(i7) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i7, List list, a0 a0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iA += C0732i.A(i7, (AbstractC0724a) list.get(i9), a0Var);
        }
        return iA;
    }

    public static int k(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0744v) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iC = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iC += C0732i.C(((Integer) list.get(i7)).intValue());
        }
        return iC;
    }

    public static int m(int i7, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0732i.K(i7) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof G) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iO = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iO += C0732i.O(((Long) list.get(i7)).longValue());
        }
        return iO;
    }

    public static int o(int i7, Object obj, a0 a0Var) {
        int iK = C0732i.K(i7);
        int iB = ((AbstractC0724a) obj).b(a0Var);
        return C0732i.M(iB) + iB + iK;
    }

    public static int p(int i7, List list, a0 a0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = C0732i.K(i7) * size;
        for (int i9 = 0; i9 < size; i9++) {
            int iB = ((AbstractC0724a) list.get(i9)).b(a0Var);
            iK += C0732i.M(iB) + iB;
        }
        return iK;
    }

    public static int q(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0744v) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM = 0;
        for (int i7 = 0; i7 < size; i7++) {
            int iIntValue = ((Integer) list.get(i7)).intValue();
            iM += C0732i.M((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iM;
    }

    public static int s(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof G) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iO = 0;
        for (int i7 = 0; i7 < size; i7++) {
            long jLongValue = ((Long) list.get(i7)).longValue();
            iO += C0732i.O((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iO;
    }

    public static int u(int i7, List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        int iK = C0732i.K(i7) * size;
        if (list instanceof C) {
            C c5 = (C) list;
            while (i9 < size) {
                Object raw = c5.getRaw(i9);
                iK = (raw instanceof C0729f ? C0732i.u((C0729f) raw) : C0732i.J((String) raw)) + iK;
                i9++;
            }
        } else {
            while (i9 < size) {
                Object obj = list.get(i9);
                iK = (obj instanceof C0729f ? C0732i.u((C0729f) obj) : C0732i.J((String) obj)) + iK;
                i9++;
            }
        }
        return iK;
    }

    public static int v(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0744v) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iM += C0732i.M(((Integer) list.get(i7)).intValue());
        }
        return iM;
    }

    public static int x(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0732i.K(i7) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof G) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iO = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iO += C0732i.O(((Long) list.get(i7)).longValue());
        }
        return iO;
    }

    public static Object z(int i7, List list, Object obj, i0 i0Var) {
        return obj;
    }
}
