package Ba;

import K9.AbstractC0528l;
import a5.AbstractC0702b;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import pa.C4226b;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f599b = AbstractC0702b.A(Ca.a.f1032e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ha.f f601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ha.f f602e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Va.j f603a;

    static {
        Ca.a[] elements = {Ca.a.f1033f, Ca.a.f1036i};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f600c = AbstractC0528l.H0(elements);
        new Ha.f(1, 1, 2);
        f601d = new Ha.f(1, 1, 11);
        f602e = new Ha.f(1, 1, 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Xa.t a(na.AbstractC4046B r12, pa.C4226b r13) {
        /*
            r11 = this;
            java.lang.String r0 = "Could not read data from "
            java.lang.String r1 = "descriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.lang.String r1 = "kotlinClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            Ca.b r1 = r13.f36092b
            java.lang.Object r2 = r1.f1043f
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 != 0) goto L18
            java.lang.Object r2 = r1.f1044g
            java.lang.String[] r2 = (java.lang.String[]) r2
        L18:
            r3 = 0
            if (r2 == 0) goto L28
            java.lang.Object r1 = r1.f1041d
            Ca.a r1 = (Ca.a) r1
            java.util.Set r4 = Ba.f.f600c
            boolean r1 = r4.contains(r1)
            if (r1 == 0) goto L28
            goto L29
        L28:
            r2 = r3
        L29:
            if (r2 != 0) goto L2c
            return r3
        L2c:
            Ca.b r1 = r13.f36092b
            java.lang.Object r1 = r1.f1045h
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 != 0) goto L35
            return r3
        L35:
            J9.j r0 = Ha.h.h(r2, r1)     // Catch: java.lang.Throwable -> L3a Ja.q -> L3c
            goto L73
        L3a:
            r0 = move-exception
            goto L53
        L3c:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = r13.a()     // Catch: java.lang.Throwable -> L3a
            r4.append(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L3a
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L3a
            throw r2     // Catch: java.lang.Throwable -> L3a
        L53:
            Va.j r1 = r11.c()
            Va.k r1 = r1.f7997c
            r1.getClass()
            Ca.b r1 = r13.f36092b
            java.lang.Object r1 = r1.f1042e
            Ha.f r1 = (Ha.f) r1
            Va.j r2 = r11.c()
            Va.k r2 = r2.f7997c
            Ha.f r2 = jb.m.j(r2)
            boolean r1 = r1.b(r2)
            if (r1 != 0) goto Lba
            r0 = r3
        L73:
            if (r0 != 0) goto L76
            return r3
        L76:
            java.lang.Object r1 = r0.f4471a
            r5 = r1
            Ha.g r5 = (Ha.g) r5
            java.lang.Object r0 = r0.f4472b
            r4 = r0
            Da.C r4 = (Da.C) r4
            Ba.h r7 = new Ba.h
            r11.d(r13)
            r11.e(r13)
            Xa.l r0 = r11.b(r13)
            r7.<init>(r13, r4, r5, r0)
            Xa.t r0 = new Xa.t
            Ca.b r13 = r13.f36092b
            java.lang.Object r13 = r13.f1042e
            r6 = r13
            Ha.f r6 = (Ha.f) r6
            Va.j r8 = r11.c()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "scope for "
            r13.<init>(r1)
            r13.append(r7)
            java.lang.String r1 = " in "
            r13.append(r1)
            r13.append(r12)
            java.lang.String r9 = r13.toString()
            Ba.e r10 = Ba.e.f598a
            r2 = r0
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        Lba:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.f.a(na.B, pa.b):Xa.t");
    }

    public final Xa.l b(C4226b c4226b) {
        c().f7997c.getClass();
        int i7 = c4226b.f36092b.f1040c;
        return ((i7 & 16) == 0 || (i7 & 32) != 0) ? Xa.l.f8531a : Xa.l.f8532b;
    }

    public final Va.j c() {
        Va.j jVar = this.f603a;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("components");
        return null;
    }

    public final Va.o d(C4226b c4226b) {
        c().f7997c.getClass();
        if (((Ha.f) c4226b.f36092b.f1042e).b(jb.m.j(c().f7997c))) {
            return null;
        }
        Ha.f fVar = (Ha.f) c4226b.f36092b.f1042e;
        Ha.f fVar2 = Ha.f.f3858g;
        Ha.f fVarJ = jb.m.j(c().f7997c);
        Ha.f fVarJ2 = jb.m.j(c().f7997c);
        fVarJ2.getClass();
        Ha.f fVar3 = fVar.f3860f ? fVar2 : Ha.f.f3859h;
        fVar3.getClass();
        int i7 = fVarJ2.f3030b;
        int i9 = fVar3.f3030b;
        if (i9 <= i7 && (i9 < i7 || fVar3.f3031c <= fVarJ2.f3031c)) {
            fVar3 = fVarJ2;
        }
        return new Va.o(fVar, fVar2, fVarJ, fVar3, c4226b.a(), AbstractC4285c.a(c4226b.f36091a));
    }

    public final boolean e(C4226b c4226b) {
        c().f7997c.getClass();
        c().f7997c.getClass();
        Ca.b bVar = c4226b.f36092b;
        return (bVar.f1040c & 2) != 0 && Intrinsics.areEqual((Ha.f) bVar.f1042e, f601d);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Va.C0633e f(pa.C4226b r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Could not read data from "
            java.lang.String r1 = "kotlinClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            Ca.b r1 = r7.f36092b
            java.lang.Object r2 = r1.f1043f
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 != 0) goto L13
            java.lang.Object r2 = r1.f1044g
            java.lang.String[] r2 = (java.lang.String[]) r2
        L13:
            r3 = 0
            if (r2 == 0) goto L23
            java.lang.Object r4 = r1.f1041d
            Ca.a r4 = (Ca.a) r4
            java.util.Set r5 = Ba.f.f599b
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L23
            goto L24
        L23:
            r2 = r3
        L24:
            if (r2 != 0) goto L27
            return r3
        L27:
            java.lang.Object r4 = r1.f1045h
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 != 0) goto L2e
            return r3
        L2e:
            J9.j r0 = Ha.h.f(r2, r4)     // Catch: java.lang.Throwable -> L33 Ja.q -> L35
            goto L6a
        L33:
            r0 = move-exception
            goto L4c
        L35:
            r2 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L33
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r7.a()     // Catch: java.lang.Throwable -> L33
            r5.append(r0)     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L33
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L33
            throw r4     // Catch: java.lang.Throwable -> L33
        L4c:
            Va.j r2 = r6.c()
            Va.k r2 = r2.f7997c
            r2.getClass()
            java.lang.Object r2 = r1.f1042e
            Ha.f r2 = (Ha.f) r2
            Va.j r4 = r6.c()
            Va.k r4 = r4.f7997c
            Ha.f r4 = jb.m.j(r4)
            boolean r2 = r2.b(r4)
            if (r2 != 0) goto L8e
            r0 = r3
        L6a:
            if (r0 != 0) goto L6d
            return r3
        L6d:
            java.lang.Object r2 = r0.f4471a
            Ha.g r2 = (Ha.g) r2
            java.lang.Object r0 = r0.f4472b
            Da.j r0 = (Da.C0387j) r0
            Ba.p r3 = new Ba.p
            r6.d(r7)
            r6.e(r7)
            Xa.l r4 = r6.b(r7)
            r3.<init>(r7, r4)
            Va.e r7 = new Va.e
            java.lang.Object r1 = r1.f1042e
            Ha.f r1 = (Ha.f) r1
            r7.<init>(r2, r0, r1, r3)
            return r7
        L8e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.f.f(pa.b):Va.e");
    }
}
