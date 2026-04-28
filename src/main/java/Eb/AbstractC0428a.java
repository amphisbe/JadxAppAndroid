package Eb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0428a implements Ab.c {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // Ab.c
    public Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return e(decoder);
    }

    public final Object e(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Object objA = a();
        int iB = b(objA);
        Db.a aVarB = decoder.b(getDescriptor());
        while (true) {
            int iJ = aVarB.j(getDescriptor());
            if (iJ == -1) {
                aVarB.c(getDescriptor());
                return h(objA);
            }
            f(aVarB, iJ + iB, objA, true);
        }
    }

    public abstract void f(Db.a aVar, int i7, Object obj, boolean z3);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
