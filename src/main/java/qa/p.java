package qa;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends AbstractC4279A implements InterfaceC4751d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f36429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f36430b;

    public p(Type reflectType) {
        r nVar;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f36429a = reflectType;
        if (reflectType instanceof Class) {
            nVar = new n((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            nVar = new C4280B((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            nVar = new n((Class) rawType);
        }
        this.f36430b = nVar;
    }

    @Override // qa.AbstractC4279A, za.InterfaceC4749b
    public final C4286d a(Ia.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // qa.AbstractC4279A
    public final Type b() {
        return this.f36429a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList c() {
        /*
            r6 = this;
            java.lang.reflect.Type r0 = r6.f36429a
            java.util.List r0 = qa.AbstractC4285c.c(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = K9.q.k0(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L68
            java.lang.Object r2 = r0.next()
            java.lang.reflect.Type r2 = (java.lang.reflect.Type) r2
            java.lang.String r3 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L3b
            r4 = r2
            java.lang.Class r4 = (java.lang.Class) r4
            boolean r5 = r4.isPrimitive()
            if (r5 == 0) goto L3b
            qa.y r2 = new qa.y
            r2.<init>(r4)
            goto L64
        L3b:
            boolean r4 = r2 instanceof java.lang.reflect.GenericArrayType
            if (r4 != 0) goto L5e
            if (r3 == 0) goto L4b
            r3 = r2
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r3 = r3.isArray()
            if (r3 == 0) goto L4b
            goto L5e
        L4b:
            boolean r3 = r2 instanceof java.lang.reflect.WildcardType
            if (r3 == 0) goto L58
            qa.D r3 = new qa.D
            java.lang.reflect.WildcardType r2 = (java.lang.reflect.WildcardType) r2
            r3.<init>(r2)
        L56:
            r2 = r3
            goto L64
        L58:
            qa.p r3 = new qa.p
            r3.<init>(r2)
            goto L56
        L5e:
            qa.h r3 = new qa.h
            r3.<init>(r2)
            goto L56
        L64:
            r1.add(r2)
            goto L17
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: qa.p.c():java.util.ArrayList");
    }

    public final boolean d() {
        Type type = this.f36429a;
        if (!(type instanceof Class)) {
            return false;
        }
        TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return !(typeParameters.length == 0);
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        return K9.w.f4882a;
    }
}
