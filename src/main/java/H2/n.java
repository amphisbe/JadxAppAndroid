package H2;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class n extends X2.j {
    @Override // X2.j
    public final void c(Object obj, Object obj2) {
        o oVar = (o) obj;
        oVar.getClass();
        ArrayDeque arrayDeque = o.f3764b;
        synchronized (arrayDeque) {
            arrayDeque.offer(oVar);
        }
    }
}
