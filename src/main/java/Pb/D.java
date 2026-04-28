package Pb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class D implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f6404a;

    public D(String[] strArr) {
        this.f6404a = strArr;
    }

    public final String b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.f6404a;
        int length = strArr.length - 2;
        int iL = I4.d.l(length, 0, -2);
        if (iL <= length) {
            while (!mb.u.J(name, strArr[length])) {
                if (length != iL) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            if (Arrays.equals(this.f6404a, ((D) obj).f6404a)) {
                return true;
            }
        }
        return false;
    }

    public final String g(int i7) {
        return this.f6404a[i7 * 2];
    }

    public final C h() {
        C c5 = new C(0);
        K9.r.p0(c5.f6403a, this.f6404a);
        return c5;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6404a);
    }

    public final TreeMap i() {
        Intrinsics.checkNotNullParameter(StringCompanionObject.INSTANCE, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            String strG = g(i7);
            Locale locale = Locale.US;
            String strJ = AbstractC4549a.j(locale, "US", strG, locale, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(strJ);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strJ, arrayList);
            }
            arrayList.add(j(i7));
        }
        return treeMap;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        J9.j[] jVarArr = new J9.j[size];
        for (int i7 = 0; i7 < size; i7++) {
            jVarArr[i7] = new J9.j(g(i7), j(i7));
        }
        return ArrayIteratorKt.iterator(jVarArr);
    }

    public final String j(int i7) {
        return this.f6404a[(i7 * 2) + 1];
    }

    public final List k(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i7 = 0; i7 < size; i7++) {
            if (mb.u.J(name, g(i7))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(j(i7));
            }
        }
        if (arrayList == null) {
            return K9.w.f4882a;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f6404a.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            String strG = g(i7);
            String strJ = j(i7);
            sb2.append(strG);
            sb2.append(": ");
            if (Qb.c.p(strG)) {
                strJ = "██";
            }
            sb2.append(strJ);
            sb2.append("\n");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
