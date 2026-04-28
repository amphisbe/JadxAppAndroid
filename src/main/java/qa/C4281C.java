package qa;

import java.lang.annotation.Annotation;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4749b;

/* JADX INFO: renamed from: qa.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4281C extends r implements InterfaceC4749b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4279A f36399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation[] f36400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36402d;

    public C4281C(AbstractC4279A type, Annotation[] reflectAnnotations, String str, boolean z3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reflectAnnotations, "reflectAnnotations");
        this.f36399a = type;
        this.f36400b = reflectAnnotations;
        this.f36401c = str;
        this.f36402d = z3;
    }

    @Override // za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return U8.b.p(this.f36400b, fqName);
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        return U8.b.r(this.f36400b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(C4281C.class, sb2, ": ");
        sb2.append(this.f36402d ? "vararg " : "");
        String str = this.f36401c;
        sb2.append(str != null ? Ia.f.d(str) : null);
        sb2.append(": ");
        sb2.append(this.f36399a);
        return sb2.toString();
    }
}
