package Na;

import Za.AbstractC0685y;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5978a;

    public g(Object obj) {
        this.f5978a = obj;
    }

    public abstract AbstractC0685y a(InterfaceC3787B interfaceC3787B);

    public Object b() {
        return this.f5978a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            Object objB = b();
            g gVar = obj instanceof g ? (g) obj : null;
            if (!Intrinsics.areEqual(objB, gVar != null ? gVar.b() : null)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
