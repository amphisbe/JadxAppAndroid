package Wa;

import Ja.C0500g;
import Ja.C0506m;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Ua.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f8130m;

    static {
        C0500g c0500g = new C0500g();
        Ea.b.a(c0500g);
        Intrinsics.checkNotNullExpressionValue(c0500g, "apply(...)");
        C0506m packageFqName = Ea.b.f2418a;
        Intrinsics.checkNotNullExpressionValue(packageFqName, "packageFqName");
        C0506m constructorAnnotation = Ea.b.f2420c;
        Intrinsics.checkNotNullExpressionValue(constructorAnnotation, "constructorAnnotation");
        C0506m classAnnotation = Ea.b.f2419b;
        Intrinsics.checkNotNullExpressionValue(classAnnotation, "classAnnotation");
        C0506m functionAnnotation = Ea.b.f2421d;
        Intrinsics.checkNotNullExpressionValue(functionAnnotation, "functionAnnotation");
        C0506m propertyAnnotation = Ea.b.f2422e;
        Intrinsics.checkNotNullExpressionValue(propertyAnnotation, "propertyAnnotation");
        C0506m propertyGetterAnnotation = Ea.b.f2423f;
        Intrinsics.checkNotNullExpressionValue(propertyGetterAnnotation, "propertyGetterAnnotation");
        C0506m propertySetterAnnotation = Ea.b.f2424g;
        Intrinsics.checkNotNullExpressionValue(propertySetterAnnotation, "propertySetterAnnotation");
        C0506m enumEntryAnnotation = Ea.b.f2426i;
        Intrinsics.checkNotNullExpressionValue(enumEntryAnnotation, "enumEntryAnnotation");
        C0506m compileTimeValue = Ea.b.f2425h;
        Intrinsics.checkNotNullExpressionValue(compileTimeValue, "compileTimeValue");
        C0506m parameterAnnotation = Ea.b.j;
        Intrinsics.checkNotNullExpressionValue(parameterAnnotation, "parameterAnnotation");
        C0506m typeAnnotation = Ea.b.k;
        Intrinsics.checkNotNullExpressionValue(typeAnnotation, "typeAnnotation");
        C0506m typeParameterAnnotation = Ea.b.f2427l;
        Intrinsics.checkNotNullExpressionValue(typeParameterAnnotation, "typeParameterAnnotation");
        f8130m = new a(c0500g, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public static String a(Ia.c fqName) {
        String strB;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        String strB2 = fqName.b();
        Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
        sb2.append(u.Z(strB2, '.', '/'));
        sb2.append('/');
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder sb3 = new StringBuilder();
        if (fqName.d()) {
            strB = "default-package";
        } else {
            strB = fqName.f().b();
            Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        }
        sb3.append(strB);
        sb3.append(".kotlin_builtins");
        sb2.append(sb3.toString());
        return sb2.toString();
    }
}
