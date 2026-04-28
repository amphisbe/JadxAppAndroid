package ha;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.G;
import Za.P;
import Za.U;
import Za.c0;
import Za.e0;
import Za.f0;
import ia.C3684a;
import ia.C3693j;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3793H;
import ka.InterfaceC3800O;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import ma.C3926a;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;
import na.AbstractC4046B;
import na.C4052H;
import na.C4053I;
import na.z;
import sa.EnumC4419c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ia.f f32836e = Ia.f.g("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f32837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.i f32838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.e f32839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.l f32840d;

    public i(Ya.l lVar) {
        this.f32840d = lVar;
        lVar.a(new C3636f(this, 0));
        this.f32838b = new Ya.i(lVar, new C3636f(this, 1));
        this.f32839c = lVar.b(new C3637g(this, 0));
    }

    public static boolean A(AbstractC0685y abstractC0685y, Ia.e eVar) {
        if (abstractC0685y == null) {
            a(98);
            throw null;
        }
        if (eVar != null) {
            return G(abstractC0685y.h0(), eVar);
        }
        a(99);
        throw null;
    }

    public static boolean B(AbstractC0685y abstractC0685y, Ia.e eVar) {
        if (eVar != null) {
            return A(abstractC0685y, eVar) && !abstractC0685y.m0();
        }
        a(136);
        throw null;
    }

    public static boolean C(InterfaceC3827v interfaceC3827v) {
        if (interfaceC3827v.a().getAnnotations().f(o.f32901m)) {
            return true;
        }
        if (!(interfaceC3827v instanceof InterfaceC3800O)) {
            return false;
        }
        InterfaceC3800O interfaceC3800O = (InterfaceC3800O) interfaceC3827v;
        boolean zB = interfaceC3800O.B();
        C4052H getter = interfaceC3800O.getGetter();
        C4053I setter = interfaceC3800O.getSetter();
        if (getter != null && C(getter)) {
            if (!zB) {
                return true;
            }
            if (setter != null && C(setter)) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(AbstractC0685y abstractC0685y, Ia.e eVar) {
        if (abstractC0685y == null) {
            a(106);
            throw null;
        }
        if (eVar != null) {
            return !abstractC0685y.m0() && A(abstractC0685y, eVar);
        }
        a(107);
        throw null;
    }

    public static boolean E(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(137);
            throw null;
        }
        if (abstractC0685y != null) {
            return A(abstractC0685y, o.f32889b) && !c0.e(abstractC0685y);
        }
        a(139);
        throw null;
    }

    public static boolean F(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            a(95);
            throw null;
        }
        if (!abstractC0685y.m0()) {
            InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
            if (interfaceC3814iD instanceof InterfaceC3811f) {
                InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3814iD;
                if (interfaceC3811f == null) {
                    a(97);
                    throw null;
                }
                if (t(interfaceC3811f) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean G(P p7, Ia.e eVar) {
        if (p7 == null) {
            a(102);
            throw null;
        }
        if (eVar != null) {
            InterfaceC3814i interfaceC3814iD = p7.d();
            return (interfaceC3814iD instanceof InterfaceC3811f) && b((InterfaceC3811f) interfaceC3814iD, eVar);
        }
        a(103);
        throw null;
    }

    public static boolean H(InterfaceC3814i interfaceC3814i) {
        if (interfaceC3814i == null) {
            a(10);
            throw null;
        }
        for (InterfaceC3817l interfaceC3817lD = interfaceC3814i; interfaceC3817lD != null; interfaceC3817lD = interfaceC3817lD.d()) {
            if (interfaceC3817lD instanceof InterfaceC3792G) {
                return ((AbstractC4046B) ((InterfaceC3792G) interfaceC3817lD)).f35045e.h(p.k);
            }
        }
        return false;
    }

    public static /* synthetic */ void a(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                i9 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
            case 73:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 136:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case 76:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i7) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 49:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case 61:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case 63:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case 65:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case 70:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case 88:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i7) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 76:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 77:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case 89:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 95:
                objArr[2] = "isPrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 108:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 109:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case 120:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case 136:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case 149:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 153:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case 159:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(InterfaceC3811f interfaceC3811f, Ia.e eVar) {
        if (interfaceC3811f == null) {
            a(104);
            throw null;
        }
        if (eVar != null) {
            return interfaceC3811f.getName().equals(eVar.f()) && eVar.equals(La.e.g(interfaceC3811f));
        }
        a(105);
        throw null;
    }

    public static k r(InterfaceC3814i interfaceC3814i) {
        if (interfaceC3814i == null) {
            a(78);
            throw null;
        }
        if (o.f32890b0.contains(interfaceC3814i.getName())) {
            return (k) o.f32894d0.get(La.e.g(interfaceC3814i));
        }
        return null;
    }

    public static k t(InterfaceC3811f interfaceC3811f) {
        if (interfaceC3811f == null) {
            a(77);
            throw null;
        }
        if (o.f32888a0.contains(interfaceC3811f.getName())) {
            return (k) o.f32892c0.get(La.e.g(interfaceC3811f));
        }
        return null;
    }

    public static boolean x(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            return A(abstractC0685y, o.f32887a);
        }
        a(140);
        throw null;
    }

    public static boolean y(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            return A(abstractC0685y, o.f32897g);
        }
        a(89);
        throw null;
    }

    public static boolean z(InterfaceC3817l interfaceC3817l) {
        if (interfaceC3817l != null) {
            return La.e.i(interfaceC3817l, Wa.d.class, false) != null;
        }
        a(9);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [J9.g, java.lang.Object] */
    public final void c(boolean z3) {
        Ia.f moduleName = f32836e;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Ya.l storageManager = this.f32840d;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(this, "builtIns");
        z zVar = new z(moduleName, storageManager, this, 48);
        this.f32837a = zVar;
        InterfaceC3633c.f32826a.getClass();
        InterfaceC3793H providerForModuleContent = ((Wa.c) ((InterfaceC3633c) C3632b.f32825b.getValue())).a(storageManager, this.f32837a, l(), p(), d(), z3);
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        zVar.f35199h = providerForModuleContent;
        z zVar2 = this.f32837a;
        zVar2.F0(zVar2);
    }

    public InterfaceC3927b d() {
        return C3926a.f34517b;
    }

    public final B e() {
        B bF = j("Any").f();
        if (bF != null) {
            return bF;
        }
        a(51);
        throw null;
    }

    public final AbstractC0685y f(AbstractC0685y abstractC0685y) {
        Ia.b arrayClassId;
        InterfaceC3811f interfaceC3811fR;
        B bF = null;
        if (abstractC0685y == null) {
            a(68);
            throw null;
        }
        if (y(abstractC0685y)) {
            if (abstractC0685y.b0().size() != 1) {
                throw new IllegalStateException();
            }
            AbstractC0685y abstractC0685yB = ((U) abstractC0685y.b0().get(0)).b();
            if (abstractC0685yB != null) {
                return abstractC0685yB;
            }
            a(69);
            throw null;
        }
        e0 e0VarG = c0.g(abstractC0685y, false);
        AbstractC0685y abstractC0685y2 = (AbstractC0685y) ((C3638h) this.f32838b.invoke()).f32835b.get(e0VarG);
        if (abstractC0685y2 != null) {
            return abstractC0685y2;
        }
        int i7 = La.e.f5410a;
        InterfaceC3814i interfaceC3814iD = e0VarG.h0().d();
        InterfaceC3787B interfaceC3787BE = interfaceC3814iD == null ? null : La.e.e(interfaceC3814iD);
        if (interfaceC3787BE != null) {
            InterfaceC3814i interfaceC3814iD2 = e0VarG.h0().d();
            if (interfaceC3814iD2 != null) {
                Set set = t.f32941a;
                Ia.f name = interfaceC3814iD2.getName();
                Intrinsics.checkNotNullParameter(name, "name");
                if (t.f32944d.contains(name) && (arrayClassId = Pa.e.f(interfaceC3814iD2)) != null) {
                    Intrinsics.checkNotNullParameter(arrayClassId, "arrayClassId");
                    Ia.b bVar = (Ia.b) t.f32942b.get(arrayClassId);
                    if (bVar != null && (interfaceC3811fR = Yb.l.R(interfaceC3787BE, bVar)) != null) {
                        bF = interfaceC3811fR.f();
                    }
                }
            }
            if (bF != null) {
                return bF;
            }
        }
        throw new IllegalStateException("not array: " + abstractC0685y);
    }

    public final B g(e0 e0Var) {
        f0 f0Var = f0.f8984c;
        if (e0Var != null) {
            return h(f0Var, e0Var, C3860g.f34179a);
        }
        a(84);
        throw null;
    }

    public final B h(f0 f0Var, AbstractC0685y abstractC0685y, InterfaceC3861h interfaceC3861h) {
        if (abstractC0685y == null) {
            a(80);
            throw null;
        }
        B bT = AbstractC0664c.t(AbstractC0664c.D(interfaceC3861h), j("Array"), Collections.singletonList(new G(abstractC0685y, f0Var)));
        if (bT != null) {
            return bT;
        }
        a(82);
        throw null;
    }

    public final InterfaceC3811f i(Ia.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        z zVarK = k();
        EnumC4419c enumC4419c = EnumC4419c.f37287a;
        InterfaceC3811f interfaceC3811fI0 = Yb.d.i0(zVarK, cVar);
        if (interfaceC3811fI0 != null) {
            return interfaceC3811fI0;
        }
        a(13);
        throw null;
    }

    public final InterfaceC3811f j(String str) {
        if (str != null) {
            return (InterfaceC3811f) this.f32839c.invoke(Ia.f.e(str));
        }
        a(14);
        throw null;
    }

    public final z k() {
        this.f32837a.getClass();
        z zVar = this.f32837a;
        if (zVar != null) {
            return zVar;
        }
        a(7);
        throw null;
    }

    public Iterable l() {
        List listSingletonList = Collections.singletonList(new C3684a(this.f32840d, k()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final B m() {
        B bO = o();
        if (bO != null) {
            return bO;
        }
        a(53);
        throw null;
    }

    public final B n() {
        B bF = j("Nothing").f();
        if (bF != null) {
            return bF;
        }
        a(49);
        throw null;
    }

    public final B o() {
        B bU0 = e().u0(true);
        if (bU0 != null) {
            return bU0;
        }
        a(52);
        throw null;
    }

    public InterfaceC3929d p() {
        return C3926a.f34519d;
    }

    public final B q(k kVar) {
        if (kVar == null) {
            a(74);
            throw null;
        }
        B b8 = (B) ((C3638h) this.f32838b.invoke()).f32834a.get(kVar);
        if (b8 != null) {
            return b8;
        }
        a(75);
        throw null;
    }

    public final B s(k kVar) {
        if (kVar == null) {
            a(54);
            throw null;
        }
        B bF = j(kVar.f32851a.b()).f();
        if (bF != null) {
            return bF;
        }
        a(55);
        throw null;
    }

    public final B u() {
        B bF = j("String").f();
        if (bF != null) {
            return bF;
        }
        a(66);
        throw null;
    }

    public final InterfaceC3811f v(int i7) {
        return i(p.f32920f.c(Ia.f.e(C3693j.f33253c.f33255b + i7)));
    }

    public final B w() {
        B bF = j("Unit").f();
        if (bF != null) {
            return bF;
        }
        a(65);
        throw null;
    }
}
