package ea;

import Da.C0401y;
import Ja.AbstractC0504k;
import Za.AbstractC0685y;
import ba.InterfaceC0998c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ja.C3716d;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ka.InterfaceC3787B;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference;
import kotlin.jvm.internal.RepeatableContainer;
import la.InterfaceC3854a;
import la.InterfaceC3855b;
import la.InterfaceC3861h;
import na.C4082t;
import pa.C4225a;
import pa.C4226b;
import qa.AbstractC4285c;
import qa.C4286d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ia.c f31476a = new Ia.c("kotlin.jvm.JvmStatic");

    public static final r a(InterfaceC0998c interfaceC0998c) {
        r rVar = interfaceC0998c instanceof r ? (r) interfaceC0998c : null;
        if (rVar != null) {
            return rVar;
        }
        I iB = b(interfaceC0998c);
        return iB != null ? iB : c(interfaceC0998c);
    }

    public static final I b(Object obj) {
        I i7 = obj instanceof I ? (I) obj : null;
        if (i7 != null) {
            return i7;
        }
        FunctionReference functionReference = obj instanceof FunctionReference ? (FunctionReference) obj : null;
        InterfaceC0998c interfaceC0998cCompute = functionReference != null ? functionReference.compute() : null;
        if (interfaceC0998cCompute instanceof I) {
            return (I) interfaceC0998cCompute;
        }
        return null;
    }

    public static final o0 c(Object obj) {
        o0 o0Var = obj instanceof o0 ? (o0) obj : null;
        if (o0Var != null) {
            return o0Var;
        }
        PropertyReference propertyReference = obj instanceof PropertyReference ? (PropertyReference) obj : null;
        InterfaceC0998c interfaceC0998cCompute = propertyReference != null ? propertyReference.compute() : null;
        if (interfaceC0998cCompute instanceof o0) {
            return (o0) interfaceC0998cCompute;
        }
        return null;
    }

    public static final ArrayList d(InterfaceC3854a interfaceC3854a) throws IllegalAccessException, InvocationTargetException {
        List listX;
        Intrinsics.checkNotNullParameter(interfaceC3854a, "<this>");
        InterfaceC3861h annotations = interfaceC3854a.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        Iterator it = annotations.iterator();
        while (true) {
            Annotation annotationJ = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC3855b interfaceC3855b = (InterfaceC3855b) it.next();
            InterfaceC3803S source = interfaceC3855b.getSource();
            if (source instanceof C4225a) {
                annotationJ = ((C4225a) source).f36090b;
            } else if (source instanceof pa.g) {
                qa.r rVar = ((pa.g) source).f36100b;
                C4286d c4286d = rVar instanceof C4286d ? (C4286d) rVar : null;
                if (c4286d != null) {
                    annotationJ = c4286d.f36415a;
                }
            } else {
                annotationJ = j(interfaceC3855b);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(com.bumptech.glide.d.y(com.bumptech.glide.d.v((Annotation) it2.next())).getSimpleName(), "Container")) {
                ArrayList arrayList2 = new ArrayList();
                for (Annotation annotation : arrayList) {
                    Class clsY = com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation));
                    if (!Intrinsics.areEqual(clsY.getSimpleName(), "Container") || clsY.getAnnotation(RepeatableContainer.class) == null) {
                        listX = Yb.l.X(annotation);
                    } else {
                        Object objInvoke = clsY.getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.VALUE, null).invoke(annotation, null);
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listX = Yb.d.I((Annotation[]) objInvoke);
                    }
                    K9.r.o0(listX, arrayList2);
                }
                return arrayList2;
            }
        }
        return arrayList;
    }

    public static final Object e(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (Intrinsics.areEqual(cls, Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (Intrinsics.areEqual(cls, Character.TYPE)) {
                    return (char) 0;
                }
                if (Intrinsics.areEqual(cls, Byte.TYPE)) {
                    return (byte) 0;
                }
                if (Intrinsics.areEqual(cls, Short.TYPE)) {
                    return (short) 0;
                }
                if (Intrinsics.areEqual(cls, Integer.TYPE)) {
                    return 0;
                }
                if (Intrinsics.areEqual(cls, Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (Intrinsics.areEqual(cls, Long.TYPE)) {
                    return 0L;
                }
                if (Intrinsics.areEqual(cls, Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (Intrinsics.areEqual(cls, Void.TYPE)) {
                    throw new IllegalStateException("Parameter with void type is illegal");
                }
                throw new UnsupportedOperationException("Unknown primitive: " + type);
            }
        }
        return null;
    }

    public static final InterfaceC3807b f(Class moduleAnchor, AbstractC0504k proto, Fa.f nameResolver, Fa.g typeTable, Fa.a metadataVersion, W9.p createDescriptor) {
        List list;
        Intrinsics.checkNotNullParameter(moduleAnchor, "moduleAnchor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(createDescriptor, "createDescriptor");
        pa.f fVarA = u0.a(moduleAnchor);
        if (proto instanceof C0401y) {
            list = ((C0401y) proto).f2016i;
        } else {
            if (!(proto instanceof Da.G)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((Da.G) proto).f1602i;
        }
        List list2 = list;
        Va.j jVar = fVarA.f36098a;
        InterfaceC3787B interfaceC3787B = jVar.f7996b;
        Fa.h hVar = Fa.h.f3076b;
        Intrinsics.checkNotNull(list2);
        return (InterfaceC3807b) createDescriptor.invoke(new Va.t(new D6.e(jVar, nameResolver, interfaceC3787B, typeTable, hVar, metadataVersion, null, null, list2)), proto);
    }

    public static final C4082t g(InterfaceC3809d interfaceC3809d) {
        Intrinsics.checkNotNullParameter(interfaceC3809d, "<this>");
        if (interfaceC3809d.z() == null) {
            return null;
        }
        InterfaceC3817l interfaceC3817lD = interfaceC3809d.d();
        Intrinsics.checkNotNull(interfaceC3817lD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC3811f) interfaceC3817lD).s0();
    }

    public static final boolean h(r0 r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<this>");
        AbstractC0685y abstractC0685y = r0Var.f31604a;
        return abstractC0685y != null && La.i.h(abstractC0685y);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class i(ClassLoader classLoader, Ia.b bVar, int i7) {
        String str = C3716d.f33449a;
        Ia.e eVarI = bVar.a().i();
        Intrinsics.checkNotNullExpressionValue(eVarI, "toUnsafe(...)");
        Ia.b bVarF = C3716d.f(eVarI);
        if (bVarF != null) {
            bVar = bVarF;
        }
        String strB = bVar.f4102a.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        String strB2 = bVar.f4103b.b();
        Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
        if (Intrinsics.areEqual(strB, "kotlin")) {
            switch (strB2.hashCode()) {
                case -901856463:
                    if (strB2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (strB2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (strB2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (strB2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (strB2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (strB2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (strB2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (strB2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (strB2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i7 > 0) {
            for (int i9 = 0; i9 < i7; i9++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (strB.length() > 0) {
            sb2.append(strB.concat("."));
        }
        sb2.append(mb.u.Z(strB2, '.', '$'));
        if (i7 > 0) {
            sb2.append(";");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return y6.u0.M(classLoader, string);
    }

    public static final Annotation j(InterfaceC3855b interfaceC3855b) {
        InterfaceC3811f interfaceC3811fD = Pa.e.d(interfaceC3855b);
        Class clsK = interfaceC3811fD != null ? k(interfaceC3811fD) : null;
        if (clsK == null) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = interfaceC3855b.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Ia.f fVar = (Ia.f) entry.getKey();
            Na.g gVar = (Na.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            Object objL = l(gVar, classLoader);
            J9.j jVar = objL != null ? new J9.j(fVar.b(), objL) : null;
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        Map mapH = K9.F.H(arrayList);
        Set setKeySet = mapH.keySet();
        ArrayList arrayList2 = new ArrayList(K9.q.k0(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) com.facebook.appevents.n.k(clsK, mapH, arrayList2);
    }

    public static final Class k(InterfaceC3811f interfaceC3811f) {
        Intrinsics.checkNotNullParameter(interfaceC3811f, "<this>");
        InterfaceC3803S source = interfaceC3811f.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        if (source instanceof Ba.p) {
            C4226b c4226b = ((Ba.p) source).f624b;
            Intrinsics.checkNotNull(c4226b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return c4226b.f36091a;
        }
        if (source instanceof pa.g) {
            qa.r rVar = ((pa.g) source).f36100b;
            Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((qa.n) rVar).f36427a;
        }
        Ia.b bVarF = Pa.e.f(interfaceC3811f);
        if (bVarF == null) {
            return null;
        }
        return i(AbstractC4285c.d(interfaceC3811f.getClass()), bVarF, 0);
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v17, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v19, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v21, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v22, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v23, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object l(Na.g r6, java.lang.ClassLoader r7) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.B0.l(Na.g, java.lang.ClassLoader):java.lang.Object");
    }
}
