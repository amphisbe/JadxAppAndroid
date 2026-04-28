package La;

import Za.AbstractC0685y;
import Za.P;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ka.AbstractC3822q;
import ka.C3804T;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.EnumC3812g;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3797L;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3820o;
import na.AbstractC4046B;
import na.C4053I;
import na.C4084v;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5410a = 0;

    static {
        new Ia.c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i7) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(InterfaceC3807b interfaceC3807b, LinkedHashSet linkedHashSet) {
        if (interfaceC3807b == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC3807b)) {
            return;
        }
        Iterator it = interfaceC3807b.a().e().iterator();
        while (it.hasNext()) {
            InterfaceC3807b interfaceC3807bA = ((InterfaceC3807b) it.next()).a();
            b(interfaceC3807bA, linkedHashSet);
            linkedHashSet.add(interfaceC3807bA);
        }
    }

    public static InterfaceC3811f c(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(45);
            throw null;
        }
        P pH0 = abstractC0685y.h0();
        if (pH0 == null) {
            a(46);
            throw null;
        }
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) pH0.d();
        if (interfaceC3811f != null) {
            return interfaceC3811f;
        }
        a(47);
        throw null;
    }

    public static InterfaceC3787B d(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(21);
            throw null;
        }
        InterfaceC3787B interfaceC3787BE = e(interfaceC3817l);
        if (interfaceC3787BE != null) {
            return interfaceC3787BE;
        }
        a(22);
        throw null;
    }

    public static InterfaceC3787B e(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(23);
            throw null;
        }
        while (interfaceC3817l != null) {
            if (interfaceC3817l instanceof InterfaceC3787B) {
                return (InterfaceC3787B) interfaceC3817l;
            }
            if (interfaceC3817l instanceof InterfaceC3797L) {
                return ((C4084v) ((InterfaceC3797L) interfaceC3817l)).f35183c;
            }
            interfaceC3817l = interfaceC3817l.d();
        }
        return null;
    }

    public static C3804T f(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(82);
            throw null;
        }
        if (interfaceC3817l instanceof C4053I) {
            interfaceC3817l = ((C4053I) interfaceC3817l).F0();
        }
        boolean z3 = interfaceC3817l instanceof InterfaceC3818m;
        C3804T c3804t = C3804T.f33985b;
        if (z3) {
            ((InterfaceC3818m) interfaceC3817l).getSource().a();
        }
        return c3804t;
    }

    public static Ia.e g(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l != null) {
            Ia.c cVarH = h(interfaceC3817l);
            return cVarH != null ? cVarH.i() : g(interfaceC3817l.d()).b(interfaceC3817l.getName());
        }
        a(2);
        throw null;
    }

    public static Ia.c h(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(5);
            throw null;
        }
        if ((interfaceC3817l instanceof InterfaceC3787B) || bb.l.f(interfaceC3817l)) {
            return Ia.c.f4105c;
        }
        if (interfaceC3817l instanceof InterfaceC3797L) {
            return ((C4084v) ((InterfaceC3797L) interfaceC3817l)).f35184d;
        }
        if (interfaceC3817l instanceof InterfaceC3792G) {
            return ((AbstractC4046B) ((InterfaceC3792G) interfaceC3817l)).f35045e;
        }
        return null;
    }

    public static InterfaceC3817l i(InterfaceC3817l interfaceC3817l, Class cls, boolean z3) {
        if (interfaceC3817l == null) {
            return null;
        }
        if (z3) {
            interfaceC3817l = interfaceC3817l.d();
        }
        while (interfaceC3817l != null) {
            if (cls.isInstance(interfaceC3817l)) {
                return interfaceC3817l;
            }
            interfaceC3817l = interfaceC3817l.d();
        }
        return null;
    }

    public static InterfaceC3811f j(InterfaceC3811f interfaceC3811f) {
        if (interfaceC3811f == null) {
            a(44);
            throw null;
        }
        Iterator it = interfaceC3811f.l().e().iterator();
        while (it.hasNext()) {
            InterfaceC3811f interfaceC3811fC = c((AbstractC0685y) it.next());
            if (interfaceC3811fC.getKind() != EnumC3812g.f34003b) {
                return interfaceC3811fC;
            }
        }
        return null;
    }

    public static boolean k(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l != null) {
            return n(interfaceC3817l, EnumC3812g.f34002a) && interfaceC3817l.getName().equals(Ia.h.f4119a);
        }
        a(34);
        throw null;
    }

    public static boolean l(InterfaceC3817l interfaceC3817l) {
        return n(interfaceC3817l, EnumC3812g.f34007f) && ((InterfaceC3811f) interfaceC3817l).O();
    }

    public static boolean m(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l != null) {
            return n(interfaceC3817l, EnumC3812g.f34005d);
        }
        a(36);
        throw null;
    }

    public static boolean n(InterfaceC3817l interfaceC3817l, EnumC3812g enumC3812g) {
        return (interfaceC3817l instanceof InterfaceC3811f) && ((InterfaceC3811f) interfaceC3817l).getKind() == enumC3812g;
    }

    public static boolean o(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l == null) {
            a(1);
            throw null;
        }
        while (interfaceC3817l != null) {
            if (k(interfaceC3817l) || ((interfaceC3817l instanceof InterfaceC3820o) && ((InterfaceC3820o) interfaceC3817l).getVisibility() == AbstractC3822q.f34022f)) {
                return true;
            }
            interfaceC3817l = interfaceC3817l.d();
        }
        return false;
    }

    public static boolean p(AbstractC0685y abstractC0685y, InterfaceC3811f interfaceC3811f) {
        if (abstractC0685y == null) {
            a(30);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(31);
            throw null;
        }
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD == null) {
            return false;
        }
        InterfaceC3817l interfaceC3817lA = interfaceC3814iD.a();
        return (interfaceC3817lA instanceof InterfaceC3814i) && interfaceC3811f.l().equals(((InterfaceC3814i) interfaceC3817lA).l());
    }

    public static boolean q(InterfaceC3817l interfaceC3817l) {
        return (n(interfaceC3817l, EnumC3812g.f34002a) || n(interfaceC3817l, EnumC3812g.f34003b)) && ((InterfaceC3811f) interfaceC3817l).h() == EnumC3786A.f33963c;
    }

    public static boolean r(AbstractC0685y abstractC0685y, InterfaceC3811f interfaceC3811f) {
        if (abstractC0685y == null) {
            a(32);
            throw null;
        }
        if (interfaceC3811f == null) {
            a(33);
            throw null;
        }
        if (p(abstractC0685y, interfaceC3811f)) {
            return true;
        }
        Iterator it = abstractC0685y.h0().e().iterator();
        while (it.hasNext()) {
            if (r((AbstractC0685y) it.next(), interfaceC3811f)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(InterfaceC3817l interfaceC3817l) {
        return interfaceC3817l != null && (interfaceC3817l.d() instanceof InterfaceC3792G);
    }

    public static InterfaceC3809d t(InterfaceC3809d interfaceC3809d) {
        if (interfaceC3809d == null) {
            a(59);
            throw null;
        }
        while (interfaceC3809d.getKind() == EnumC3808c.f33991b) {
            Collection collectionE = interfaceC3809d.e();
            if (collectionE.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC3809d);
            }
            interfaceC3809d = (InterfaceC3809d) collectionE.iterator().next();
        }
        return interfaceC3809d;
    }
}
