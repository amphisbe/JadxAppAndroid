package Za;

import ba.InterfaceC0999d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: Za.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0673l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f9000a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinPackage(AbstractC0673l.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.work.r f9001b;

    static {
        J j = K.f8938b;
        InterfaceC0999d kClass = Reflection.getOrCreateKotlinClass(C0672k.class);
        j.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String qualifiedName = kClass.getQualifiedName();
        Intrinsics.checkNotNull(qualifiedName);
        androidx.work.r rVar = new androidx.work.r(j.s(qualifiedName));
        Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f9001b = rVar;
    }

    public static final InterfaceC3861h a(K thisRef) {
        InterfaceC3861h interfaceC3861h;
        Intrinsics.checkNotNullParameter(thisRef, "<this>");
        Intrinsics.checkNotNullParameter(thisRef, "<this>");
        ba.z property = f9000a[0];
        androidx.work.r rVar = f9001b;
        rVar.getClass();
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        C0672k c0672k = (C0672k) thisRef.f32414a.get(rVar.f10429a);
        return (c0672k == null || (interfaceC3861h = c0672k.f8999a) == null) ? C3860g.f34179a : interfaceC3861h;
    }
}
