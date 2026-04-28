package k6;

import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: k6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3780e implements BackgroundDetector.BackgroundStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f33930a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z3) {
        synchronized (g.k) {
            try {
                for (g gVar : new ArrayList(g.f33933l.values())) {
                    if (gVar.f33938e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = gVar.f33942i.iterator();
                        while (it.hasNext()) {
                            g gVar2 = ((C3779d) it.next()).f33929a;
                            if (z3) {
                                gVar2.getClass();
                            } else {
                                ((N6.d) gVar2.f33941h.get()).b();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
