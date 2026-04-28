package V6;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7949b;

    public b(Set set, c cVar) {
        this.f7948a = a(set);
        this.f7949b = cVar;
    }

    public static String a(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb2.append(aVar.f7946a);
            sb2.append('/');
            sb2.append(aVar.f7947b);
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }
}
