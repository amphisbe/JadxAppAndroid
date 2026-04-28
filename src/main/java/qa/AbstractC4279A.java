package qa;

import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: renamed from: qa.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4279A implements InterfaceC4751d {
    @Override // za.InterfaceC4749b
    public C4286d a(Ia.c fqName) {
        Object next;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(AbstractC4285c.a(com.bumptech.glide.d.y(com.bumptech.glide.d.v(((C4286d) next).f36415a))).a(), fqName)) {
                break;
            }
        }
        return (C4286d) next;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC4279A) && Intrinsics.areEqual(b(), ((AbstractC4279A) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
