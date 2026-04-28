package D0;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        h hVar = (h) obj;
        h hVar2 = (h) obj2;
        long j = hVar.f1180f;
        long j9 = hVar2.f1180f;
        return j - j9 == 0 ? hVar.compareTo(hVar2) : j < j9 ? -1 : 1;
    }
}
