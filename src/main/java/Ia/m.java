package ia;

import K9.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f33258c = new m(p.f0(C3690g.f33250c, C3693j.f33253c, C3691h.f33251c, C3692i.f33252c));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f33260b;

    public m(List kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        this.f33259a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            Ia.c cVar = ((k) obj).f33254a;
            Object arrayList = linkedHashMap.get(cVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f33260b = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x001a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ia.l a(Ia.c r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "className"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.LinkedHashMap r0 = r8.f33260b
            java.lang.Object r9 = r0.get(r9)
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            if (r9 != 0) goto L16
            return r0
        L16:
            java.util.Iterator r9 = r9.iterator()
        L1a:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L6f
            java.lang.Object r1 = r9.next()
            ia.k r1 = (ia.k) r1
            java.lang.String r2 = r1.f33255b
            r3 = 0
            boolean r2 = mb.u.g0(r10, r2, r3)
            if (r2 == 0) goto L1a
            java.lang.String r2 = r1.f33255b
            int r2 = r2.length()
            java.lang.String r2 = r10.substring(r2)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            int r4 = r2.length()
            if (r4 != 0) goto L46
        L44:
            r2 = r0
            goto L63
        L46:
            int r4 = r2.length()
            r5 = r3
        L4b:
            if (r3 >= r4) goto L5f
            char r6 = r2.charAt(r3)
            int r6 = r6 + (-48)
            if (r6 < 0) goto L44
            r7 = 10
            if (r6 >= r7) goto L44
            int r5 = r5 * 10
            int r5 = r5 + r6
            int r3 = r3 + 1
            goto L4b
        L5f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
        L63:
            if (r2 == 0) goto L1a
            int r9 = r2.intValue()
            ia.l r10 = new ia.l
            r10.<init>(r1, r9)
            return r10
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ia.m.a(Ia.c, java.lang.String):ia.l");
    }
}
