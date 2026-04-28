package d6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import x6.C4595d;
import x6.C4598g;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31158b;

    public /* synthetic */ w(Object obj, int i7) {
        this.f31157a = i7;
        this.f31158b = obj;
    }

    private final void a() {
        G1.b bVar = (G1.b) this.f31158b;
        Map mapUnmodifiableMap = null;
        ((AtomicReference) bVar.f3229d).set(null);
        synchronized (bVar) {
            if (((AtomicMarkableReference) bVar.f3228c).isMarked()) {
                C4595d c4595d = (C4595d) ((AtomicMarkableReference) bVar.f3228c).getReference();
                synchronized (c4595d) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(c4595d.f38751a));
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bVar.f3228c;
                atomicMarkableReference.set((C4595d) atomicMarkableReference.getReference(), false);
            }
        }
        if (mapUnmodifiableMap != null) {
            B6.e eVar = (B6.e) bVar.f3230e;
            ((C4598g) eVar.f547b).h((String) eVar.f546a, mapUnmodifiableMap, bVar.f3227b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.w.run():void");
    }
}
