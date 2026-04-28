package kotlin.jvm.internal;

import K9.AbstractC0528l;
import ba.C0987D;
import ba.EnumC0988E;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import ba.InterfaceC1001f;
import ba.InterfaceC1002g;
import ba.InterfaceC1005j;
import ba.InterfaceC1007l;
import ba.InterfaceC1009n;
import ba.u;
import ba.w;
import ba.y;
import ea.x0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class Reflection {
    private static final InterfaceC0999d[] EMPTY_K_CLASS_ARRAY;
    static final String REFLECTION_NOT_AVAILABLE = " (Kotlin reflection is not available)";
    private static final ReflectionFactory factory;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) x0.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        factory = reflectionFactory;
        EMPTY_K_CLASS_ARRAY = new InterfaceC0999d[0];
    }

    public static InterfaceC0999d createKotlinClass(Class cls) {
        return factory.createKotlinClass(cls);
    }

    public static InterfaceC1002g function(FunctionReference functionReference) {
        return factory.function(functionReference);
    }

    public static InterfaceC0999d getOrCreateKotlinClass(Class cls) {
        return factory.getOrCreateKotlinClass(cls);
    }

    public static InterfaceC0999d[] getOrCreateKotlinClasses(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return EMPTY_K_CLASS_ARRAY;
        }
        InterfaceC0999d[] interfaceC0999dArr = new InterfaceC0999d[length];
        for (int i7 = 0; i7 < length; i7++) {
            interfaceC0999dArr[i7] = getOrCreateKotlinClass(clsArr[i7]);
        }
        return interfaceC0999dArr;
    }

    public static InterfaceC1001f getOrCreateKotlinPackage(Class cls) {
        return factory.getOrCreateKotlinPackage(cls, "");
    }

    public static InterfaceC0984A mutableCollectionType(InterfaceC0984A interfaceC0984A) {
        return factory.mutableCollectionType(interfaceC0984A);
    }

    public static InterfaceC1005j mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return factory.mutableProperty0(mutablePropertyReference0);
    }

    public static InterfaceC1007l mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return factory.mutableProperty1(mutablePropertyReference1);
    }

    public static InterfaceC1009n mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return factory.mutableProperty2(mutablePropertyReference2);
    }

    public static InterfaceC0984A nothingType(InterfaceC0984A interfaceC0984A) {
        return factory.nothingType(interfaceC0984A);
    }

    public static InterfaceC0984A nullableTypeOf(InterfaceC1000e interfaceC1000e) {
        return factory.typeOf(interfaceC1000e, Collections.emptyList(), true);
    }

    public static InterfaceC0984A platformType(InterfaceC0984A interfaceC0984A, InterfaceC0984A interfaceC0984A2) {
        return factory.platformType(interfaceC0984A, interfaceC0984A2);
    }

    public static u property0(PropertyReference0 propertyReference0) {
        return factory.property0(propertyReference0);
    }

    public static w property1(PropertyReference1 propertyReference1) {
        return factory.property1(propertyReference1);
    }

    public static y property2(PropertyReference2 propertyReference2) {
        return factory.property2(propertyReference2);
    }

    public static String renderLambdaToString(Lambda lambda) {
        return factory.renderLambdaToString(lambda);
    }

    public static void setUpperBounds(InterfaceC0985B interfaceC0985B, InterfaceC0984A interfaceC0984A) {
        factory.setUpperBounds(interfaceC0985B, Collections.singletonList(interfaceC0984A));
    }

    public static InterfaceC0984A typeOf(InterfaceC1000e interfaceC1000e) {
        return factory.typeOf(interfaceC1000e, Collections.emptyList(), false);
    }

    public static InterfaceC0985B typeParameter(Object obj, String str, EnumC0988E enumC0988E, boolean z3) {
        return factory.typeParameter(obj, str, enumC0988E, z3);
    }

    public static InterfaceC0999d createKotlinClass(Class cls, String str) {
        return factory.createKotlinClass(cls, str);
    }

    public static InterfaceC0999d getOrCreateKotlinClass(Class cls, String str) {
        return factory.getOrCreateKotlinClass(cls, str);
    }

    public static InterfaceC1001f getOrCreateKotlinPackage(Class cls, String str) {
        return factory.getOrCreateKotlinPackage(cls, str);
    }

    public static InterfaceC0984A nullableTypeOf(Class cls) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), true);
    }

    public static String renderLambdaToString(FunctionBase functionBase) {
        return factory.renderLambdaToString(functionBase);
    }

    public static void setUpperBounds(InterfaceC0985B interfaceC0985B, InterfaceC0984A... interfaceC0984AArr) {
        factory.setUpperBounds(interfaceC0985B, AbstractC0528l.F0(interfaceC0984AArr));
    }

    public static InterfaceC0984A typeOf(Class cls) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.emptyList(), false);
    }

    public static InterfaceC0984A nullableTypeOf(Class cls, C0987D c0987d) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(c0987d), true);
    }

    public static InterfaceC0984A typeOf(Class cls, C0987D c0987d) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Collections.singletonList(c0987d), false);
    }

    public static InterfaceC0984A nullableTypeOf(Class cls, C0987D c0987d, C0987D c0987d2) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(c0987d, c0987d2), true);
    }

    public static InterfaceC0984A typeOf(Class cls, C0987D c0987d, C0987D c0987d2) {
        return factory.typeOf(getOrCreateKotlinClass(cls), Arrays.asList(c0987d, c0987d2), false);
    }

    public static InterfaceC0984A nullableTypeOf(Class cls, C0987D... c0987dArr) {
        return factory.typeOf(getOrCreateKotlinClass(cls), AbstractC0528l.F0(c0987dArr), true);
    }

    public static InterfaceC0984A typeOf(Class cls, C0987D... c0987dArr) {
        return factory.typeOf(getOrCreateKotlinClass(cls), AbstractC0528l.F0(c0987dArr), false);
    }
}
