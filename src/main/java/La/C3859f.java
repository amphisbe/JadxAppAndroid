package la;

import K9.v;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: la.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3859f implements InterfaceC3861h {
    @Override // la.InterfaceC3861h
    public final InterfaceC3855b d(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // la.InterfaceC3861h
    public final boolean f(Ia.c cVar) {
        return com.bumptech.glide.c.p(this, cVar);
    }

    @Override // la.InterfaceC3861h
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return v.f4881a;
    }

    public final String toString() {
        return "EMPTY";
    }
}
