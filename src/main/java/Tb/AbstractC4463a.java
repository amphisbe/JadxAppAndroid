package tb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: tb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4463a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G1.a f37646a = new G1.a("CLOSED", 1);

    public static final Object a(y yVar, long j, W9.p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (yVar.f37691c >= j && !yVar.d()) {
                return yVar;
            }
            Object obj = AbstractC4464b.f37647a.get(yVar);
            G1.a aVar = f37646a;
            if (obj == aVar) {
                return aVar;
            }
            y yVar2 = (y) ((AbstractC4464b) obj);
            if (yVar2 == null) {
                yVar2 = (y) pVar.invoke(Long.valueOf(yVar.f37691c + 1), yVar);
                do {
                    atomicReferenceFieldUpdater = AbstractC4464b.f37647a;
                    if (atomicReferenceFieldUpdater.compareAndSet(yVar, null, yVar2)) {
                        if (yVar.d()) {
                            yVar.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(yVar) == null);
            }
            yVar = yVar2;
        }
    }
}
