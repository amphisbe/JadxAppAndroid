package p2;

import K9.F;
import K9.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f35907b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f35908a;

    static {
        F.x();
        f35907b = new m(x.f4883a);
    }

    public m(Map map) {
        this.f35908a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            if (Intrinsics.areEqual(this.f35908a, ((m) obj).f35908a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f35908a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f35908a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC4549a.o(entry.getValue());
            arrayList.add(new J9.j(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f35908a + ')';
    }
}
