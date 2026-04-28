package mb;

import K9.C0527k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m extends AbstractC4550a {
    public static String D(String str) {
        int length;
        Comparable comparable;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listZ = lb.k.Z(new C0527k(str, 4));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (!u.R((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!AbstractC3777b.r(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listZ.size();
        int iE0 = K9.p.e0(listZ);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listZ) {
            int i7 = length + 1;
            if (length < 0) {
                K9.p.j0();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iE0) && u.R(str3)) {
                str3 = null;
            } else {
                String line = v.u0(iIntValue, str3);
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    str3 = line;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            length = i7;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        K9.t.H0(arrayList3, sb2, "\n", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : null);
        return sb2.toString();
    }

    public static String E(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        if (u.R("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listZ = lb.k.Z(new C0527k(str, 4));
        int length = str.length();
        listZ.size();
        int iE0 = K9.p.e0(listZ);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listZ) {
            int i9 = i7 + 1;
            String line = null;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i7 != 0 && i7 != iE0) || !u.R(str2)) {
                int length2 = str2.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i10 = -1;
                        break;
                    }
                    if (!AbstractC3777b.r(str2.charAt(i10))) {
                        break;
                    }
                    i10++;
                }
                if (i10 != -1 && u.f0(str2, i10, "|", false)) {
                    int length3 = "|".length() + i10;
                    Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type java.lang.String");
                    line = str2.substring(length3);
                    Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
                }
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                } else {
                    line = str2;
                }
            }
            if (line != null) {
                arrayList.add(line);
            }
            i7 = i9;
        }
        StringBuilder sb2 = new StringBuilder(length);
        K9.t.H0(arrayList, sb2, "\n", (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, -1, "...", (112 & 64) != 0 ? null : null);
        return sb2.toString();
    }
}
