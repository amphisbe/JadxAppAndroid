package p6;

import java.util.Set;

/* JADX INFO: renamed from: p6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC4214c {
    default Object a(Class cls) {
        return g(q.a(cls));
    }

    O6.b b(q qVar);

    o c(q qVar);

    default O6.b d(Class cls) {
        return b(q.a(cls));
    }

    O6.b e(q qVar);

    default Set f(q qVar) {
        return (Set) e(qVar).get();
    }

    default Object g(q qVar) {
        O6.b bVarB = b(qVar);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }
}
