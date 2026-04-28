package pa;

import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: renamed from: pa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4226b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ca.b f36092b;

    public C4226b(Class cls, Ca.b bVar) {
        this.f36091a = cls;
        this.f36092b = bVar;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        String name = this.f36091a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(u.Z(name, '.', '/'));
        sb2.append(".class");
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4226b) {
            if (Intrinsics.areEqual(this.f36091a, ((C4226b) obj).f36091a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36091a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(C4226b.class, sb2, ": ");
        sb2.append(this.f36091a);
        return sb2.toString();
    }
}
