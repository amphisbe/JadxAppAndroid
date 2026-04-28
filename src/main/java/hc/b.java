package hc;

import android.app.Fragment;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f32948a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32949b = new Object();

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        synchronized (this.f32949b) {
            try {
                for (c cVar : this.f32948a) {
                    if (cVar != null) {
                        cVar.onResume();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
