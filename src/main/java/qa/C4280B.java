package qa;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4749b;

/* JADX INFO: renamed from: qa.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4280B extends r implements InterfaceC4749b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TypeVariable f36398a;

    public C4280B(TypeVariable typeVariable) {
        Intrinsics.checkNotNullParameter(typeVariable, "typeVariable");
        this.f36398a = typeVariable;
    }

    @Override // za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        TypeVariable typeVariable = this.f36398a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return U8.b.p(declaredAnnotations, fqName);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4280B) {
            if (Intrinsics.areEqual(this.f36398a, ((C4280B) obj).f36398a)) {
                return true;
            }
        }
        return false;
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f36398a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? K9.w.f4882a : U8.b.r(declaredAnnotations);
    }

    public final int hashCode() {
        return this.f36398a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(C4280B.class, sb2, ": ");
        sb2.append(this.f36398a);
        return sb2.toString();
    }
}
