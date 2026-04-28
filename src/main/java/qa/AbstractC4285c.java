package qa;

import K9.AbstractC0528l;
import K9.F;
import androidx.exifinterface.media.ExifInterface;
import ba.InterfaceC0999d;
import com.adjust.sdk.Constants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: qa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4285c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f36411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f36412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f36413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36414d;

    static {
        int i7 = 0;
        List listF0 = K9.p.f0(Reflection.getOrCreateKotlinClass(Boolean.TYPE), Reflection.getOrCreateKotlinClass(Byte.TYPE), Reflection.getOrCreateKotlinClass(Character.TYPE), Reflection.getOrCreateKotlinClass(Double.TYPE), Reflection.getOrCreateKotlinClass(Float.TYPE), Reflection.getOrCreateKotlinClass(Integer.TYPE), Reflection.getOrCreateKotlinClass(Long.TYPE), Reflection.getOrCreateKotlinClass(Short.TYPE));
        f36411a = listF0;
        List<InterfaceC0999d> list = listF0;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        for (InterfaceC0999d interfaceC0999d : list) {
            arrayList.add(new J9.j(com.bumptech.glide.d.z(interfaceC0999d), com.bumptech.glide.d.A(interfaceC0999d)));
        }
        f36412b = F.H(arrayList);
        List<InterfaceC0999d> list2 = f36411a;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(list2, 10));
        for (InterfaceC0999d interfaceC0999d2 : list2) {
            arrayList2.add(new J9.j(com.bumptech.glide.d.A(interfaceC0999d2), com.bumptech.glide.d.z(interfaceC0999d2)));
        }
        f36413c = F.H(arrayList2);
        List listF02 = K9.p.f0(W9.a.class, W9.l.class, W9.p.class, W9.q.class, W9.r.class, W9.s.class, W9.t.class, W9.u.class, W9.v.class, W9.w.class, W9.b.class, W9.c.class, W9.d.class, W9.e.class, W9.f.class, W9.g.class, W9.h.class, W9.i.class, W9.j.class, W9.k.class, W9.m.class, W9.n.class, W9.o.class);
        ArrayList arrayList3 = new ArrayList(K9.q.k0(listF02, 10));
        for (Object obj : listF02) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            arrayList3.add(new J9.j((Class) obj, Integer.valueOf(i7)));
            i7 = i9;
        }
        f36414d = F.H(arrayList3);
    }

    public static final Ia.b a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(Z1.a.i(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(Z1.a.i(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null) {
                    Ia.b bVarA = a(declaringClass);
                    Ia.f fVarE = Ia.f.e(cls.getSimpleName());
                    Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
                    return bVarA.d(fVarE);
                }
                Ia.c topLevelFqName = new Ia.c(cls.getName());
                Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
                Ia.c cVarE = topLevelFqName.e();
                return new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)"));
            }
        }
        Ia.c cVar = new Ia.c(cls.getName());
        Ia.c cVarE2 = cVar.e();
        Intrinsics.checkNotNullExpressionValue(cVarE2, "parent(...)");
        Ia.c cVarJ = Ia.c.j(cVar.f());
        Intrinsics.checkNotNullExpressionValue(cVarJ, "topLevel(...)");
        return new Ia.b(cVarE2, cVarJ, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return mb.u.Z(name, '.', '/');
            }
            StringBuilder sb2 = new StringBuilder("L");
            String name2 = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb2.append(mb.u.Z(name2, '.', '/'));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals(Constants.LONG)) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return ExifInterface.LATITUDE_SOUTH;
                }
                break;
        }
        throw new IllegalArgumentException(Z1.a.i(cls, "Unsupported primitive type: "));
    }

    public static final List c(Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return K9.w.f4882a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return lb.k.Z(lb.k.Q(lb.k.T(C4284b.f36406b, type), C4284b.f36407c));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC0528l.F0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.checkNotNullExpressionValue(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final boolean e(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
