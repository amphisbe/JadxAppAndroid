package qa;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qa.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4286d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Annotation f36415a;

    public C4286d(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f36415a = annotation;
    }

    public final ArrayList b() throws IllegalAccessException, InvocationTargetException {
        Annotation annotation = this.f36415a;
        Method[] declaredMethods = com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation)).getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object value = method.invoke(annotation, null);
            Intrinsics.checkNotNullExpressionValue(value, "invoke(...)");
            Ia.f fVarE = Ia.f.e(method.getName());
            Intrinsics.checkNotNullParameter(value, "value");
            arrayList.add(AbstractC4285c.e(value.getClass()) ? new s(fVarE, (Enum) value) : value instanceof Annotation ? new f(fVarE, (Annotation) value) : value instanceof Object[] ? new g(fVarE, (Object[]) value) : value instanceof Class ? new o(fVarE, (Class) value) : new u(fVarE, value));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4286d) {
            if (this.f36415a == ((C4286d) obj).f36415a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f36415a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(C4286d.class, sb2, ": ");
        sb2.append(this.f36415a);
        return sb2.toString();
    }
}
