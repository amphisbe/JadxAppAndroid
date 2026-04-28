package Pb;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6405a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6408d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f6411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f6412h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6406b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6407c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6409e = -1;

    public E() {
        ArrayList arrayList = new ArrayList();
        this.f6410f = arrayList;
        arrayList.add("");
    }

    public final F a() {
        ArrayList arrayList;
        String str = this.f6405a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strG = C0612u.g(0, 0, this.f6406b, 7, false);
        String strG2 = C0612u.g(0, 0, this.f6407c, 7, false);
        String str2 = this.f6408d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iB = b();
        ArrayList arrayList2 = this.f6410f;
        ArrayList arrayList3 = new ArrayList(K9.q.k0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C0612u.g(0, 0, (String) it.next(), 7, false));
        }
        ArrayList<String> arrayList4 = this.f6411g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(K9.q.k0(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C0612u.g(0, 0, str3, 3, true) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f6412h;
        return new F(str, strG, strG2, str2, iB, arrayList3, arrayList, str4 != null ? C0612u.g(0, 0, str4, 7, false) : null, toString());
    }

    public final int b() {
        int i7 = this.f6409e;
        if (i7 != -1) {
            return i7;
        }
        String scheme = this.f6405a;
        Intrinsics.checkNotNull(scheme);
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (Intrinsics.areEqual(scheme, "http")) {
            return 80;
        }
        return Intrinsics.areEqual(scheme, "https") ? 443 : -1;
    }

    public final void c(String str) {
        String strD;
        this.f6411g = (str == null || (strD = C0612u.d(str, 0, 0, " \"'<>#", true, false, true, false, null, 211)) == null) ? null : C0612u.i(strD);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r33, Pb.F r34) {
        /*
            Method dump skipped, instruction units count: 1095
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Pb.E.d(java.lang.String, Pb.F):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Pb.E.toString():java.lang.String");
    }
}
