package qa;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;
import ka.e0;
import ka.h0;
import ka.k0;
import kotlin.jvm.internal.Intrinsics;
import oa.C4128a;
import oa.C4129b;
import oa.C4130c;
import za.InterfaceC4749b;
import za.InterfaceC4750c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v extends r implements InterfaceC4749b, InterfaceC4750c {
    @Override // za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Member memberB = b();
        Intrinsics.checkNotNull(memberB, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        AnnotatedElement annotatedElement = (AnnotatedElement) memberB;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return U8.b.p(declaredAnnotations, fqName);
    }

    public abstract Member b();

    public final Ia.f c() {
        String name = b().getName();
        return name != null ? Ia.f.e(name) : Ia.h.f4119a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList d(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.v.d(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.ArrayList");
    }

    public final k0 e() {
        int modifiers = b().getModifiers();
        return Modifier.isPublic(modifiers) ? h0.f34010c : Modifier.isPrivate(modifiers) ? e0.f34000c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? C4130c.f35549c : C4129b.f35548c : C4128a.f35547c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v) && Intrinsics.areEqual(b(), ((v) obj).b());
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Member memberB = b();
        Intrinsics.checkNotNull(memberB, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        AnnotatedElement annotatedElement = (AnnotatedElement) memberB;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? K9.w.f4882a : U8.b.r(declaredAnnotations);
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
