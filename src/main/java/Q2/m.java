package Q2;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6682a = Collections.newSetFromMap(new WeakHashMap());

    @Override // Q2.g
    public final void onDestroy() {
        Iterator it = X2.m.d(this.f6682a).iterator();
        while (it.hasNext()) {
            ((U2.c) it.next()).onDestroy();
        }
    }

    @Override // Q2.g
    public final void onStart() {
        Iterator it = X2.m.d(this.f6682a).iterator();
        while (it.hasNext()) {
            ((U2.c) it.next()).onStart();
        }
    }

    @Override // Q2.g
    public final void onStop() {
        Iterator it = X2.m.d(this.f6682a).iterator();
        while (it.hasNext()) {
            ((U2.c) it.next()).onStop();
        }
    }
}
