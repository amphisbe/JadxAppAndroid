package Ha;

import Cb.j;
import Ga.i;
import K9.A;
import K9.B;
import K9.F;
import K9.p;
import K9.q;
import K9.t;
import K9.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Fa.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f3861d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f3862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f3863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3864c;

    static {
        String strJ0 = t.J0(p.f0('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listF0 = p.f0(AbstractC3879d.m(strJ0, "/Any"), AbstractC3879d.m(strJ0, "/Nothing"), AbstractC3879d.m(strJ0, "/Unit"), AbstractC3879d.m(strJ0, "/Throwable"), AbstractC3879d.m(strJ0, "/Number"), AbstractC3879d.m(strJ0, "/Byte"), AbstractC3879d.m(strJ0, "/Double"), AbstractC3879d.m(strJ0, "/Float"), AbstractC3879d.m(strJ0, "/Int"), AbstractC3879d.m(strJ0, "/Long"), AbstractC3879d.m(strJ0, "/Short"), AbstractC3879d.m(strJ0, "/Boolean"), AbstractC3879d.m(strJ0, "/Char"), AbstractC3879d.m(strJ0, "/CharSequence"), AbstractC3879d.m(strJ0, "/String"), AbstractC3879d.m(strJ0, "/Comparable"), AbstractC3879d.m(strJ0, "/Enum"), AbstractC3879d.m(strJ0, "/Array"), AbstractC3879d.m(strJ0, "/ByteArray"), AbstractC3879d.m(strJ0, "/DoubleArray"), AbstractC3879d.m(strJ0, "/FloatArray"), AbstractC3879d.m(strJ0, "/IntArray"), AbstractC3879d.m(strJ0, "/LongArray"), AbstractC3879d.m(strJ0, "/ShortArray"), AbstractC3879d.m(strJ0, "/BooleanArray"), AbstractC3879d.m(strJ0, "/CharArray"), AbstractC3879d.m(strJ0, "/Cloneable"), AbstractC3879d.m(strJ0, "/Annotation"), AbstractC3879d.m(strJ0, "/collections/Iterable"), AbstractC3879d.m(strJ0, "/collections/MutableIterable"), AbstractC3879d.m(strJ0, "/collections/Collection"), AbstractC3879d.m(strJ0, "/collections/MutableCollection"), AbstractC3879d.m(strJ0, "/collections/List"), AbstractC3879d.m(strJ0, "/collections/MutableList"), AbstractC3879d.m(strJ0, "/collections/Set"), AbstractC3879d.m(strJ0, "/collections/MutableSet"), AbstractC3879d.m(strJ0, "/collections/Map"), AbstractC3879d.m(strJ0, "/collections/MutableMap"), AbstractC3879d.m(strJ0, "/collections/Map.Entry"), AbstractC3879d.m(strJ0, "/collections/MutableMap.MutableEntry"), AbstractC3879d.m(strJ0, "/collections/Iterator"), AbstractC3879d.m(strJ0, "/collections/MutableIterator"), AbstractC3879d.m(strJ0, "/collections/ListIterator"), AbstractC3879d.m(strJ0, "/collections/MutableListIterator"));
        f3861d = listF0;
        j jVarH1 = t.h1(listF0);
        int iA = F.A(q.k0(jVarH1, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = jVarH1.iterator();
        while (true) {
            B b8 = (B) it;
            if (!b8.f4857b.hasNext()) {
                return;
            }
            A a3 = (A) b8.next();
            linkedHashMap.put((String) a3.f4855b, Integer.valueOf(a3.f4854a));
        }
    }

    public g(Ga.j types, String[] strings) {
        Set localNameIndices;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(strings, "strings");
        List list = types.f3386c;
        if (list.isEmpty()) {
            localNameIndices = y.f4884a;
        } else {
            Intrinsics.checkNotNull(list);
            localNameIndices = t.g1(list);
        }
        List<i> list2 = types.f3385b;
        Intrinsics.checkNotNullExpressionValue(list2, "getRecordList(...)");
        Intrinsics.checkNotNullParameter(list2, "<this>");
        ArrayList records = new ArrayList();
        records.ensureCapacity(list2.size());
        for (i iVar : list2) {
            int i7 = iVar.f3374c;
            for (int i9 = 0; i9 < i7; i9++) {
                records.add(iVar);
            }
        }
        records.trimToSize();
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.f3862a = strings;
        this.f3863b = localNameIndices;
        this.f3864c = records;
    }

    @Override // Fa.f
    public final boolean R(int i7) {
        return this.f3863b.contains(Integer.valueOf(i7));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    @Override // Fa.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getString(int r10) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Ha.g.getString(int):java.lang.String");
    }

    @Override // Fa.f
    public final String j0(int i7) {
        return getString(i7);
    }
}
