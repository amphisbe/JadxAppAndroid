package D2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1351a;

    public r(ArrayList arrayList) {
        this.f1351a = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f1351a.iterator();
    }
}
