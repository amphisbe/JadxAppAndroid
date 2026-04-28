package M4;

import Eb.C0431c;
import Eb.G;
import Eb.T;
import Eb.X;
import Eb.e0;
import Eb.n0;
import J9.o;
import Ja.A;
import Ja.AbstractC0504k;
import Ja.C0501h;
import Ja.C0505l;
import Ja.C0506m;
import K9.C;
import K9.q;
import Pb.D;
import Pb.O;
import X6.C0653p;
import Za.J;
import Za.f0;
import aa.C0709e;
import aa.C0710f;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import ba.InterfaceC0984A;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import com.google.android.gms.tasks.Task;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import h1.C3578c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import m.AbstractC3879d;
import mb.u;
import mb.v;
import nb.C4088a;
import ob.C4155k;
import yb.ExecutorC4732a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f5691a = 112;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f5692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f5693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static S2.b f5694d;

    public static int A(double d9) {
        if (Double.isNaN(d9)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d9 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d9 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d9);
    }

    public static int B(float f5) {
        if (Float.isNaN(f5)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f5);
    }

    public static final Ab.c C(Z5.e eVar, InterfaceC0984A type) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Ab.c cVarF = P4.f.F(eVar, type, true);
        if (cVarF != null) {
            return cVarF;
        }
        InterfaceC0999d interfaceC0999dF = X.f(type);
        Intrinsics.checkNotNullParameter(interfaceC0999dF, "<this>");
        X.g(interfaceC0999dF);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public static final Ab.c D(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        Ab.c cVarD = X.d(interfaceC0999d, new Ab.c[0]);
        if (cVarD != null) {
            return cVarD;
        }
        Object obj = e0.f2494a;
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        return (Ab.c) e0.f2494a.get(interfaceC0999d);
    }

    public static final ArrayList E(Z5.e eVar, List typeArguments, boolean z3) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (z3) {
            List list = typeArguments;
            arrayList = new ArrayList(q.k0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C(eVar, (InterfaceC0984A) it.next()));
            }
        } else {
            List<InterfaceC0984A> list2 = typeArguments;
            arrayList = new ArrayList(q.k0(list2, 10));
            for (InterfaceC0984A type : list2) {
                Intrinsics.checkNotNullParameter(eVar, "<this>");
                Intrinsics.checkNotNullParameter(type, "type");
                Ab.c cVarF = P4.f.F(eVar, type, false);
                if (cVarF == null) {
                    return null;
                }
                arrayList.add(cVarF);
            }
        }
        return arrayList;
    }

    public static final long F(int i7, nb.c unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(nb.c.f35208d) <= 0 ? i(P4.f.n(i7, unit, nb.c.f35206b)) : G(i7, unit);
    }

    public static final long G(long j, nb.c unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        nb.c cVar = nb.c.f35206b;
        long jN = P4.f.n(4611686018426999999L, cVar, unit);
        return ((-jN) > j || j > jN) ? g(S3.b.j(P4.f.m(j, unit, nb.c.f35207c), -4611686018427387903L, 4611686018427387903L)) : i(P4.f.n(j, unit, cVar));
    }

    public static String H(String str) {
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i7 < length) {
                    char c5 = charArray[i7];
                    if (c5 >= 'A' && c5 <= 'Z') {
                        charArray[i7] = (char) (c5 ^ ' ');
                    }
                    i7++;
                }
                return String.valueOf(charArray);
            }
            i7++;
        }
        return str;
    }

    public static String I(String str) {
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i7 < length) {
                    char c5 = charArray[i7];
                    if (c5 >= 'a' && c5 <= 'z') {
                        charArray[i7] = (char) (c5 ^ ' ');
                    }
                    i7++;
                }
                return String.valueOf(charArray);
            }
            i7++;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object J(pc.a r4, W9.l r5, N9.d r6) {
        /*
            boolean r0 = r6 instanceof jc.c
            if (r0 == 0) goto L13
            r0 = r6
            jc.c r0 = (jc.c) r0
            int r1 = r0.f33537c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33537c = r1
            goto L18
        L13:
            jc.c r0 = new jc.c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f33536b
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33537c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            W9.l r5 = r0.f33535a
            I4.d.u(r6)     // Catch: java.lang.Throwable -> L29
            goto L47
        L29:
            r4 = move-exception
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            I4.d.u(r6)
            r0.f33535a = r5     // Catch: java.lang.Throwable -> L29
            r0.f33537c = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r6 = r4.c(r0)     // Catch: java.lang.Throwable -> L29
            if (r6 != r1) goto L47
            return r1
        L41:
            if (r5 == 0) goto L46
            r5.invoke(r4)
        L46:
            r6 = 0
        L47:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.l.J(pc.a, W9.l, N9.d):java.lang.Object");
    }

    public static final void K() {
        f5691a = (f5691a & (-3)) | 2;
    }

    public static void L(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final long a(String str) {
        nb.c unit;
        long jH;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        nb.g gVar = C4088a.f35201b;
        char cCharAt2 = str.charAt(0);
        int i7 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z3 = (i7 > 0) && u.h0(str, '-');
        if (length <= i7) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i7) != 'P') {
            throw new IllegalArgumentException();
        }
        int i9 = i7 + 1;
        if (i9 == length) {
            throw new IllegalArgumentException();
        }
        nb.c cVar = null;
        long jG = 0;
        boolean z7 = false;
        while (i9 < length) {
            if (str.charAt(i9) != 'T') {
                int i10 = i9;
                while (i10 < str.length() && (('0' <= (cCharAt = str.charAt(i10)) && cCharAt < ':') || u.G("+-.", cCharAt))) {
                    i10++;
                }
                Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                String strSubstring = str.substring(i9, i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i9;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i11 = length2 + 1;
                if (z7) {
                    if (cCharAt3 == 'H') {
                        unit = nb.c.f35210f;
                    } else if (cCharAt3 == 'M') {
                        unit = nb.c.f35209e;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        unit = nb.c.f35208d;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    unit = nb.c.f35211g;
                }
                if (cVar != null && cVar.compareTo(unit) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iO = u.O(strSubstring, '.', 0, false, 6);
                if (unit != nb.c.f35208d || iO <= 0) {
                    jG = C4088a.g(jG, G(y(strSubstring), unit));
                } else {
                    Intrinsics.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring2 = strSubstring.substring(0, iO);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    long jG2 = C4088a.g(jG, G(y(strSubstring2), unit));
                    Intrinsics.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring3 = strSubstring.substring(iO);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    double d9 = Double.parseDouble(strSubstring3);
                    Intrinsics.checkNotNullParameter(unit, "unit");
                    double dL = P4.f.l(d9, unit, nb.c.f35206b);
                    if (Double.isNaN(dL)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    if (Double.isNaN(dL)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    long jRound = Math.round(dL);
                    if (-4611686018426999999L > jRound || jRound >= 4611686018427000000L) {
                        double dL2 = P4.f.l(d9, unit, nb.c.f35207c);
                        if (Double.isNaN(dL2)) {
                            throw new IllegalArgumentException("Cannot round NaN value.");
                        }
                        jH = h(Math.round(dL2));
                    } else {
                        jH = i(jRound);
                    }
                    jG = C4088a.g(jG2, jH);
                }
                cVar = unit;
                i9 = i11;
            } else {
                if (z7 || (i9 = i9 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z7 = true;
            }
        }
        return z3 ? C4088a.j(jG) : jG;
    }

    public static final Object b(Task task, C0653p frame) throws Exception {
        if (!task.isComplete()) {
            C4155k c4155k = new C4155k(1, fc.a.t(frame));
            c4155k.s();
            task.addOnCompleteListener(ExecutorC4732a.f39827a, new T.d(c4155k));
            Object objR = c4155k.r();
            if (objR != O9.a.f6161a) {
                return objR;
            }
            Intrinsics.checkNotNullParameter(frame, "frame");
            return objR;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static void c(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(Qb.c.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i7), str).toString());
            }
        }
    }

    public static void d(String str, String str2) {
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Qb.c.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i7), str2));
                sb2.append(Qb.c.p(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb2.toString().toString());
            }
        }
    }

    public static final db.h e(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        int iOrdinal = f0Var.ordinal();
        if (iOrdinal == 0) {
            return db.h.f31170d;
        }
        if (iOrdinal == 1) {
            return db.h.f31168b;
        }
        if (iOrdinal == 2) {
            return db.h.f31169c;
        }
        throw new A0.f();
    }

    public static final void f(String str, String str2) {
        if (((f5691a >> 1) & 1) == 1) {
            Log.d("TTVideoLog", "<" + str + ">" + str2);
        }
    }

    public static final long g(long j) {
        long j9 = (j << 1) + 1;
        nb.g gVar = C4088a.f35201b;
        int i7 = nb.b.f35205a;
        return j9;
    }

    public static final long h(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? g(S3.b.j(j, -4611686018427387903L, 4611686018427387903L)) : i(j * ((long) TTVideoEngineInterface.PLAYER_TIME_BASE));
    }

    public static final long i(long j) {
        long j9 = j << 1;
        nb.g gVar = C4088a.f35201b;
        int i7 = nb.b.f35205a;
        return j9;
    }

    public static void j(String str) {
        if (((f5691a >> 6) & 1) == 1) {
            Log.e("TTVideoLog", "<AppLogWrapper>".concat(str));
        }
    }

    public static final View k(ViewGroup viewGroup, int i7) {
        View childAt = viewGroup.getChildAt(i7);
        if (childAt != null) {
            return childAt;
        }
        StringBuilder sbQ = AbstractC3879d.q(i7, "Index: ", ", Size: ");
        sbQ.append(viewGroup.getChildCount());
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    public static final Class l(String className) {
        if (Y4.a.b(l.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            Y4.a.a(l.class, th);
            return null;
        }
    }

    public static final Method m(Class clazz, String methodName, Class... args) {
        if (Y4.a.b(l.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            Y4.a.a(l.class, th);
            return null;
        }
    }

    public static float n(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return S.e.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final Object o(AbstractC0504k abstractC0504k, C0506m extension) {
        Intrinsics.checkNotNullParameter(abstractC0504k, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        if (abstractC0504k.j(extension)) {
            return abstractC0504k.i(extension);
        }
        return null;
    }

    public static final Object p(AbstractC0504k abstractC0504k, C0506m extension, int i7) {
        Intrinsics.checkNotNullParameter(abstractC0504k, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        abstractC0504k.m(extension);
        C0501h c0501h = abstractC0504k.f4555a;
        c0501h.getClass();
        C0505l c0505l = extension.f4562d;
        if (!c0505l.f4558c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        A a3 = c0501h.f4550a;
        Object obj = a3.get(c0505l);
        if (i7 >= (obj == null ? 0 : ((List) obj).size())) {
            return null;
        }
        abstractC0504k.m(extension);
        if (!c0505l.f4558c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj2 = a3.get(c0505l);
        if (obj2 != null) {
            return extension.a(((List) obj2).get(i7));
        }
        throw new IndexOutOfBoundsException();
    }

    public static final Method q(Class clazz, String methodName, Class... args) {
        if (Y4.a.b(l.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            Y4.a.a(l.class, th);
            return null;
        }
    }

    public static final void r(String str) {
        if (((f5691a >> 2) & 1) == 1) {
            Log.i("TTVideoLog", "<Env>" + str);
        }
    }

    public static final Object s(Class clazz, Method method, Object obj, Object... args) {
        if (Y4.a.b(l.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            Y4.a.a(l.class, th);
            return null;
        }
    }

    public static boolean t() {
        try {
            if (f5693c == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f5693c == null) {
                f5692b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f5693c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f5693c.invoke(null, Long.valueOf(f5692b))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static D u(String... namesAndValues) {
        Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
        if (namesAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr = (String[]) namesAndValues.clone();
        int length = strArr.length;
        int i7 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            String str = strArr[i9];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr[i9] = u.s0(str).toString();
        }
        int iL = I4.d.l(0, strArr.length - 1, 2);
        if (iL >= 0) {
            while (true) {
                String str2 = strArr[i7];
                String str3 = strArr[i7 + 1];
                c(str2);
                d(str3, str2);
                if (i7 == iL) {
                    break;
                }
                i7 += 2;
            }
        }
        return new D(strArr);
    }

    public static float v(EdgeEffect edgeEffect, float f5, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return S.e.c(edgeEffect, f5, f10);
        }
        S.d.a(edgeEffect, f5, f10);
        return f5;
    }

    public static final Ab.c w(InterfaceC0999d rootClass, List types, ArrayList serializers) {
        Ab.c n0Var;
        Ab.c f0Var;
        Intrinsics.checkNotNullParameter(rootClass, "<this>");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Collection.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(List.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(List.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(ArrayList.class))) {
            n0Var = new C0431c((Ab.c) serializers.get(0), 0);
        } else if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(HashSet.class))) {
            n0Var = new C0431c((Ab.c) serializers.get(0), 1);
        } else {
            if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Set.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Set.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(LinkedHashSet.class))) {
                n0Var = new C0431c((Ab.c) serializers.get(0), 2);
            } else if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
                n0Var = new G((Ab.c) serializers.get(0), (Ab.c) serializers.get(1), 0);
            } else {
                if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Map.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Map.class)) ? true : Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(LinkedHashMap.class))) {
                    n0Var = new G((Ab.c) serializers.get(0), (Ab.c) serializers.get(1), 1);
                } else {
                    if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(Map.Entry.class))) {
                        Ab.c keySerializer = (Ab.c) serializers.get(0);
                        Ab.c valueSerializer = (Ab.c) serializers.get(1);
                        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
                        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
                        f0Var = new T(keySerializer, valueSerializer, 0);
                    } else if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(J9.j.class))) {
                        Ab.c keySerializer2 = (Ab.c) serializers.get(0);
                        Ab.c valueSerializer2 = (Ab.c) serializers.get(1);
                        Intrinsics.checkNotNullParameter(keySerializer2, "keySerializer");
                        Intrinsics.checkNotNullParameter(valueSerializer2, "valueSerializer");
                        f0Var = new T(keySerializer2, valueSerializer2, 1);
                    } else if (Intrinsics.areEqual(rootClass, Reflection.getOrCreateKotlinClass(o.class))) {
                        Ab.c aSerializer = (Ab.c) serializers.get(0);
                        Ab.c bSerializer = (Ab.c) serializers.get(1);
                        Ab.c cSerializer = (Ab.c) serializers.get(2);
                        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
                        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
                        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
                        n0Var = new n0(aSerializer, bSerializer, cSerializer);
                    } else {
                        Intrinsics.checkNotNullParameter(rootClass, "rootClass");
                        if (com.bumptech.glide.d.y(rootClass).isArray()) {
                            InterfaceC1000e classifier = ((InterfaceC0984A) types.get(0)).getClassifier();
                            Intrinsics.checkNotNull(classifier, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                            InterfaceC0999d kClass = (InterfaceC0999d) classifier;
                            Ab.c elementSerializer = (Ab.c) serializers.get(0);
                            Intrinsics.checkNotNullParameter(kClass, "kClass");
                            Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
                            f0Var = new Eb.f0(kClass, elementSerializer);
                        } else {
                            n0Var = null;
                        }
                    }
                    n0Var = f0Var;
                }
            }
        }
        if (n0Var != null) {
            return n0Var;
        }
        Object[] array = serializers.toArray(new Ab.c[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Ab.c[] cVarArr = (Ab.c[]) array;
        return X.d(rootClass, (Ab.c[]) Arrays.copyOf(cVarArr, cVarArr.length));
    }

    public static Ub.h x(String statusLine) throws ProtocolException {
        int i7;
        String strSubstring;
        Intrinsics.checkNotNullParameter(statusLine, "statusLine");
        boolean zG0 = u.g0(statusLine, "HTTP/1.", false);
        O o9 = O.HTTP_1_0;
        if (zG0) {
            i7 = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            int iCharAt = statusLine.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                o9 = O.HTTP_1_1;
            }
        } else {
            if (!u.g0(statusLine, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            i7 = 4;
        }
        int i9 = i7 + 3;
        if (statusLine.length() < i9) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
        try {
            String strSubstring2 = statusLine.substring(i7, i9);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i10 = Integer.parseInt(strSubstring2);
            if (statusLine.length() <= i9) {
                strSubstring = "";
            } else {
                if (statusLine.charAt(i9) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                strSubstring = statusLine.substring(i7 + 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new Ub.h(o9, i10, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
    }

    public static final long y(String str) {
        int length = str.length();
        int i7 = (length <= 0 || !u.G("+-", str.charAt(0))) ? 0 : 1;
        if (length - i7 > 16) {
            Iterable c0710f = new C0710f(i7, u.L(str), 1);
            if (!(c0710f instanceof Collection) || !((Collection) c0710f).isEmpty()) {
                Iterator it = c0710f.iterator();
                while (((C0709e) it).f9131c) {
                    char cCharAt = str.charAt(((C) it).nextInt());
                    if ('0' > cCharAt || cCharAt >= ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (u.g0(str, "+", false)) {
            str = v.u0(1, str);
        }
        return Long.parseLong(str);
    }

    public static C3578c z(J j, long j9) {
        jc.a test = new jc.a(2, null);
        Intrinsics.checkNotNullParameter(j, "<this>");
        Intrinsics.checkNotNullParameter(test, "test");
        C3578c c3578c = new C3578c();
        c3578c.f32545c = j;
        c3578c.f32546d = test;
        c3578c.f32544b = 1000L;
        c3578c.f32543a = j9;
        return c3578c;
    }
}
