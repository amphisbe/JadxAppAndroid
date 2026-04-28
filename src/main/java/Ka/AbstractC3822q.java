package ka;

import K9.AbstractC0528l;
import gb.C3551o;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.jvm.internal.Intrinsics;
import na.C4058N;
import na.InterfaceC4056L;

/* JADX INFO: renamed from: ka.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3822q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3821p f34017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3821p f34018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3821p f34019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3821p f34020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3821p f34021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3821p f34022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3821p f34023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C3821p f34024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C3821p f34025i;
    public static final C3821p j;
    public static final C3804T k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C3804T f34026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C3804T f34027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C3551o f34028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f34029o;

    static {
        e0 e0Var = e0.f34000c;
        C3821p c3821p = new C3821p(e0Var, 0);
        f34017a = c3821p;
        f0 f0Var = f0.f34001c;
        C3821p c3821p2 = new C3821p(f0Var, 1);
        f34018b = c3821p2;
        g0 g0Var = g0.f34009c;
        C3821p c3821p3 = new C3821p(g0Var, 2);
        f34019c = c3821p3;
        b0 b0Var = b0.f33989c;
        C3821p c3821p4 = new C3821p(b0Var, 3);
        f34020d = c3821p4;
        h0 h0Var = h0.f34010c;
        C3821p c3821p5 = new C3821p(h0Var, 4);
        f34021e = c3821p5;
        d0 d0Var = d0.f33996c;
        C3821p c3821p6 = new C3821p(d0Var, 5);
        f34022f = c3821p6;
        a0 a0Var = a0.f33988c;
        C3821p c3821p7 = new C3821p(a0Var, 6);
        f34023g = c3821p7;
        c0 c0Var = c0.f33995c;
        C3821p c3821p8 = new C3821p(c0Var, 7);
        f34024h = c3821p8;
        i0 i0Var = i0.f34011c;
        C3821p c3821p9 = new C3821p(i0Var, 8);
        f34025i = c3821p9;
        C3821p[] elements = {c3821p, c3821p2, c3821p4, c3821p6};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collections.unmodifiableSet(AbstractC0528l.H0(elements));
        HashMap map = new HashMap(6);
        map.put(c3821p2, 0);
        map.put(c3821p, 0);
        map.put(c3821p4, 1);
        map.put(c3821p3, 1);
        map.put(c3821p5, 2);
        Collections.unmodifiableMap(map);
        j = c3821p5;
        k = new C3804T(2);
        f34026l = new C3804T(3);
        f34027m = new C3804T(4);
        Iterator it = ServiceLoader.load(C3551o.class, C3551o.class.getClassLoader()).iterator();
        f34028n = it.hasNext() ? (C3551o) it.next() : C3551o.f32441a;
        HashMap map2 = new HashMap();
        f34029o = map2;
        map2.put(e0Var, c3821p);
        map2.put(f0Var, c3821p2);
        map2.put(g0Var, c3821p3);
        map2.put(b0Var, c3821p4);
        map2.put(h0Var, c3821p5);
        map2.put(d0Var, c3821p6);
        map2.put(a0Var, c3821p7);
        map2.put(c0Var, c3821p8);
        map2.put(i0Var, c3821p9);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ka.AbstractC3822q.a(int):void");
    }

    public static Integer b(C3821p visibility, C3821p visibility2) {
        if (visibility == null) {
            a(12);
            throw null;
        }
        if (visibility2 == null) {
            a(13);
            throw null;
        }
        Intrinsics.checkNotNullParameter(visibility2, "visibility");
        k0 k0Var = visibility.f34015a;
        k0 k0Var2 = visibility2.f34015a;
        Integer numA = k0Var.a(k0Var2);
        if (numA != null) {
            return numA;
        }
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Integer numA2 = k0Var2.a(k0Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static InterfaceC3820o c(C3804T c3804t, InterfaceC3809d interfaceC3809d, InterfaceC3817l interfaceC3817l) {
        InterfaceC3820o interfaceC3820oC;
        if (interfaceC3809d == null) {
            a(8);
            throw null;
        }
        if (interfaceC3817l == null) {
            a(9);
            throw null;
        }
        for (InterfaceC3820o interfaceC3820o = (InterfaceC3820o) interfaceC3809d.a(); interfaceC3820o != null && interfaceC3820o.getVisibility() != f34022f; interfaceC3820o = (InterfaceC3820o) La.e.i(interfaceC3820o, InterfaceC3820o.class, true)) {
            if (!interfaceC3820o.getVisibility().a(c3804t, interfaceC3820o, interfaceC3817l)) {
                return interfaceC3820o;
            }
        }
        if (!(interfaceC3809d instanceof InterfaceC4056L) || (interfaceC3820oC = c(c3804t, ((C4058N) ((InterfaceC4056L) interfaceC3809d)).f35085F, interfaceC3817l)) == null) {
            return null;
        }
        return interfaceC3820oC;
    }

    public static boolean d(InterfaceC3820o interfaceC3820o, InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(7);
            throw null;
        }
        C3804T c3804tF = La.e.f(interfaceC3817l);
        if (c3804tF != C3804T.f33985b) {
            return c3804tF.equals(La.e.f(interfaceC3820o));
        }
        return false;
    }

    public static boolean e(C3821p c3821p) {
        if (c3821p != null) {
            return c3821p == f34017a || c3821p == f34018b;
        }
        a(14);
        throw null;
    }

    public static C3821p f(k0 k0Var) {
        if (k0Var == null) {
            a(15);
            throw null;
        }
        C3821p c3821p = (C3821p) f34029o.get(k0Var);
        if (c3821p != null) {
            return c3821p;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + k0Var);
    }
}
