package kotlin.jvm.internal;

import J9.c;
import K9.F;
import K9.p;
import W9.a;
import W9.b;
import W9.e;
import W9.f;
import W9.g;
import W9.h;
import W9.i;
import W9.j;
import W9.k;
import W9.l;
import W9.m;
import W9.n;
import W9.o;
import W9.q;
import W9.r;
import W9.s;
import W9.t;
import W9.v;
import W9.w;
import ba.EnumC0989F;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0998c;
import ba.InterfaceC0999d;
import ba.InterfaceC1002g;
import com.adjust.sdk.Constants;
import com.bumptech.glide.d;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001TB\u0013\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013R\u001e\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020#0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010!R\u001e\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010!R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R \u00104\u001a\b\u0012\u0004\u0012\u0002000(8VX\u0097\u0004¢\u0006\f\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010+R \u00108\u001a\b\u0012\u0004\u0012\u0002050(8VX\u0097\u0004¢\u0006\f\u0012\u0004\b7\u00103\u001a\u0004\b6\u0010+R(\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010(8VX\u0097\u0004¢\u0006\f\u0012\u0004\b:\u00103\u001a\u0004\b9\u0010+R\u001c\u0010@\u001a\u0004\u0018\u00010<8VX\u0097\u0004¢\u0006\f\u0012\u0004\b?\u00103\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bC\u00103\u001a\u0004\bA\u0010BR\u001a\u0010D\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bE\u00103\u001a\u0004\bD\u0010BR\u001a\u0010F\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bG\u00103\u001a\u0004\bF\u0010BR\u001a\u0010H\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bI\u00103\u001a\u0004\bH\u0010BR\u001a\u0010J\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bK\u00103\u001a\u0004\bJ\u0010BR\u001a\u0010L\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bM\u00103\u001a\u0004\bL\u0010BR\u001a\u0010N\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bO\u00103\u001a\u0004\bN\u0010BR\u001a\u0010P\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bQ\u00103\u001a\u0004\bP\u0010BR\u001a\u0010R\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bS\u00103\u001a\u0004\bR\u0010B¨\u0006U"}, d2 = {"Lkotlin/jvm/internal/ClassReference;", "Lba/d;", "", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "isInstance", "(Ljava/lang/Object;)Z", "other", "equals", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "error", "()Ljava/lang/Void;", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "getSimpleName", "simpleName", "getQualifiedName", "qualifiedName", "", "Lba/c;", "getMembers", "()Ljava/util/Collection;", "members", "Lba/g;", "getConstructors", "constructors", "getNestedClasses", "nestedClasses", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "getObjectInstance", "()Ljava/lang/Object;", "objectInstance", "Lba/B;", "getTypeParameters", "getTypeParameters$annotations", "()V", "typeParameters", "Lba/A;", "getSupertypes", "getSupertypes$annotations", "supertypes", "getSealedSubclasses", "getSealedSubclasses$annotations", "sealedSubclasses", "Lba/F;", "getVisibility", "()Lba/F;", "getVisibility$annotations", "visibility", "isFinal", "()Z", "isFinal$annotations", "isOpen", "isOpen$annotations", "isAbstract", "isAbstract$annotations", "isSealed", "isSealed$annotations", "isData", "isData$annotations", "isInner", "isInner$annotations", "isCompanion", "isCompanion$annotations", "isFun", "isFun$annotations", "isValue", "isValue$annotations", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n1567#2:206\n1598#2,4:207\n1261#2,4:211\n1246#2,4:217\n462#3:215\n412#3:216\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:206\n107#1:207,4\n155#1:211,4\n163#1:217,4\n163#1:215\n163#1:216\n*E\n"})
public final class ClassReference implements InterfaceC0999d, ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Class<? extends c>, Integer> FUNCTION_CLASSES;
    private static final HashMap<String, String> classFqNames;
    private static final HashMap<String, String> primitiveFqNames;
    private static final HashMap<String, String> primitiveWrapperFqNames;
    private static final Map<String, String> simpleNames;
    private final Class<?> jClass;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\t\u0010\bJ#\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\f\u0010\rR,\u0010\u0011\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0004\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R0\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R(\u0010\u001a\u001a\u0016\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00060\u0006\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lkotlin/jvm/internal/ClassReference$Companion;", "", "<init>", "()V", "Ljava/lang/Class;", "jClass", "", "getClassSimpleName", "(Ljava/lang/Class;)Ljava/lang/String;", "getClassQualifiedName", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "isInstance", "(Ljava/lang/Object;Ljava/lang/Class;)Z", "", "LJ9/c;", "", "FUNCTION_CLASSES", "Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "primitiveFqNames", "Ljava/util/HashMap;", "primitiveWrapperFqNames", "classFqNames", "kotlin.jvm.PlatformType", "simpleNames", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getClassQualifiedName(Class<?> jClass) {
            String str;
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String strConcat = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String str2 = (String) ClassReference.classFqNames.get(jClass.getName());
                return str2 == null ? jClass.getCanonicalName() : str2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) ClassReference.classFqNames.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "kotlin.Array" : strConcat;
        }

        public final String getClassSimpleName(Class<?> jClass) {
            String str;
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String strConcat = null;
            if (jClass.isAnonymousClass()) {
                return null;
            }
            if (!jClass.isLocalClass()) {
                if (!jClass.isArray()) {
                    String str2 = (String) ClassReference.simpleNames.get(jClass.getName());
                    return str2 == null ? jClass.getSimpleName() : str2;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) ClassReference.simpleNames.get(componentType.getName())) != null) {
                    strConcat = str.concat("Array");
                }
                return strConcat == null ? "Array" : strConcat;
            }
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.checkNotNull(simpleName);
                String strJ0 = u.j0(simpleName, enclosingMethod.getName() + '$');
                if (strJ0 != null) {
                    return strJ0;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.checkNotNull(simpleName);
                return u.i0(simpleName);
            }
            Intrinsics.checkNotNull(simpleName);
            return u.j0(simpleName, enclosingConstructor.getName() + '$');
        }

        public final boolean isInstance(Object value, Class<?> jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            Map map = ClassReference.FUNCTION_CLASSES;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(jClass);
            if (num != null) {
                return TypeIntrinsics.isFunctionOfArity(value, num.intValue());
            }
            if (jClass.isPrimitive()) {
                Intrinsics.checkNotNullParameter(jClass, "<this>");
                jClass = d.z(Reflection.getOrCreateKotlinClass(jClass));
            }
            return jClass.isInstance(value);
        }

        private Companion() {
        }
    }

    static {
        List listF0 = p.f0(a.class, l.class, W9.p.class, q.class, r.class, s.class, t.class, W9.u.class, v.class, w.class, b.class, W9.c.class, W9.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, o.class);
        ArrayList arrayList = new ArrayList(K9.q.k0(listF0, 10));
        int i7 = 0;
        for (Object obj : listF0) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                p.j0();
                throw null;
            }
            arrayList.add(new J9.j((Class) obj, Integer.valueOf(i7)));
            i7 = i9;
        }
        FUNCTION_CLASSES = F.H(arrayList);
        HashMap<String, String> mapR = Z1.a.r("boolean", "kotlin.Boolean", "char", "kotlin.Char");
        mapR.put("byte", "kotlin.Byte");
        mapR.put("short", "kotlin.Short");
        mapR.put("int", "kotlin.Int");
        mapR.put("float", "kotlin.Float");
        mapR.put(Constants.LONG, "kotlin.Long");
        mapR.put("double", "kotlin.Double");
        primitiveFqNames = mapR;
        HashMap<String, String> mapR2 = Z1.a.r("java.lang.Boolean", "kotlin.Boolean", "java.lang.Character", "kotlin.Char");
        mapR2.put("java.lang.Byte", "kotlin.Byte");
        mapR2.put("java.lang.Short", "kotlin.Short");
        mapR2.put("java.lang.Integer", "kotlin.Int");
        mapR2.put("java.lang.Float", "kotlin.Float");
        mapR2.put("java.lang.Long", "kotlin.Long");
        mapR2.put("java.lang.Double", "kotlin.Double");
        primitiveWrapperFqNames = mapR2;
        HashMap<String, String> mapR3 = Z1.a.r("java.lang.Object", "kotlin.Any", "java.lang.String", "kotlin.String");
        mapR3.put("java.lang.CharSequence", "kotlin.CharSequence");
        mapR3.put("java.lang.Throwable", "kotlin.Throwable");
        mapR3.put("java.lang.Cloneable", "kotlin.Cloneable");
        mapR3.put("java.lang.Number", "kotlin.Number");
        mapR3.put("java.lang.Comparable", "kotlin.Comparable");
        mapR3.put("java.lang.Enum", "kotlin.Enum");
        mapR3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        mapR3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        mapR3.put("java.util.Iterator", "kotlin.collections.Iterator");
        mapR3.put("java.util.Collection", "kotlin.collections.Collection");
        mapR3.put("java.util.List", "kotlin.collections.List");
        mapR3.put("java.util.Set", "kotlin.collections.Set");
        mapR3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        mapR3.put("java.util.Map", "kotlin.collections.Map");
        mapR3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        mapR3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        mapR3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        mapR3.putAll(mapR);
        mapR3.putAll(mapR2);
        Collection<String> collectionValues = mapR.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            Intrinsics.checkNotNull(str);
            sb2.append(u.k0('.', str, str));
            sb2.append("CompanionObject");
            mapR3.put(sb2.toString(), str.concat(".Companion"));
        }
        for (Map.Entry<Class<? extends c>, Integer> entry : FUNCTION_CLASSES.entrySet()) {
            mapR3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        classFqNames = mapR3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(F.A(mapR3.size()));
        Iterator<T> it = mapR3.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            Intrinsics.checkNotNull(str2);
            linkedHashMap.put(key, u.k0('.', str2, str2));
        }
        simpleNames = linkedHashMap;
    }

    public ClassReference(Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
    }

    private final Void error() {
        throw new V9.a();
    }

    public static /* synthetic */ void getSealedSubclasses$annotations() {
    }

    public static /* synthetic */ void getSupertypes$annotations() {
    }

    public static /* synthetic */ void getTypeParameters$annotations() {
    }

    public static /* synthetic */ void getVisibility$annotations() {
    }

    public static /* synthetic */ void isAbstract$annotations() {
    }

    public static /* synthetic */ void isCompanion$annotations() {
    }

    public static /* synthetic */ void isData$annotations() {
    }

    public static /* synthetic */ void isFinal$annotations() {
    }

    public static /* synthetic */ void isFun$annotations() {
    }

    public static /* synthetic */ void isInner$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isSealed$annotations() {
    }

    public static /* synthetic */ void isValue$annotations() {
    }

    public boolean equals(Object other) {
        return (other instanceof ClassReference) && Intrinsics.areEqual(d.z(this), d.z((InterfaceC0999d) other));
    }

    @Override // ba.InterfaceC0997b
    public List<Annotation> getAnnotations() {
        error();
        throw new A0.f();
    }

    public Collection<InterfaceC1002g> getConstructors() {
        error();
        throw new A0.f();
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class<?> getJClass() {
        return this.jClass;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Collection<InterfaceC0998c> getMembers() {
        error();
        throw new A0.f();
    }

    public Collection<InterfaceC0999d> getNestedClasses() {
        error();
        throw new A0.f();
    }

    public Object getObjectInstance() {
        error();
        throw new A0.f();
    }

    @Override // ba.InterfaceC0999d
    public String getQualifiedName() {
        return INSTANCE.getClassQualifiedName(getJClass());
    }

    public List<InterfaceC0999d> getSealedSubclasses() {
        error();
        throw new A0.f();
    }

    @Override // ba.InterfaceC0999d
    public String getSimpleName() {
        return INSTANCE.getClassSimpleName(getJClass());
    }

    public List<InterfaceC0984A> getSupertypes() {
        error();
        throw new A0.f();
    }

    @Override // ba.InterfaceC0999d
    public List<InterfaceC0985B> getTypeParameters() {
        error();
        throw new A0.f();
    }

    public EnumC0989F getVisibility() {
        error();
        throw new A0.f();
    }

    public int hashCode() {
        return d.z(this).hashCode();
    }

    public boolean isAbstract() {
        error();
        throw new A0.f();
    }

    public boolean isCompanion() {
        error();
        throw new A0.f();
    }

    public boolean isData() {
        error();
        throw new A0.f();
    }

    public boolean isFinal() {
        error();
        throw new A0.f();
    }

    public boolean isFun() {
        error();
        throw new A0.f();
    }

    public boolean isInner() {
        error();
        throw new A0.f();
    }

    @Override // ba.InterfaceC0999d
    public boolean isInstance(Object value) {
        return INSTANCE.isInstance(value, getJClass());
    }

    public boolean isOpen() {
        error();
        throw new A0.f();
    }

    public boolean isSealed() {
        error();
        throw new A0.f();
    }

    @Override // ba.InterfaceC0999d
    public boolean isValue() {
        error();
        throw new A0.f();
    }

    public String toString() {
        return getJClass() + " (Kotlin reflection is not available)";
    }
}
