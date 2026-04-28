package Q2;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6658a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6660c;

    @Override // Q2.f
    public final void g(g gVar) {
        this.f6658a.remove(gVar);
    }

    @Override // Q2.f
    public final void i(g gVar) {
        this.f6658a.add(gVar);
        if (this.f6660c) {
            gVar.onDestroy();
        } else if (this.f6659b) {
            gVar.onStart();
        } else {
            gVar.onStop();
        }
    }
}
