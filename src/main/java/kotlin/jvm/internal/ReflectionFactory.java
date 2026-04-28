package kotlin.jvm.internal;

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
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectionFactory {
    private static final String KOTLIN_JVM_FUNCTIONS = "kotlin.jvm.functions.";

    public InterfaceC0999d createKotlinClass(Class cls) {
        return new ClassReference(cls);
    }

    public InterfaceC1002g function(FunctionReference functionReference) {
        return functionReference;
    }

    public InterfaceC0999d getOrCreateKotlinClass(Class cls) {
        return new ClassReference(cls);
    }

    public InterfaceC1001f getOrCreateKotlinPackage(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    public InterfaceC0984A mutableCollectionType(InterfaceC0984A interfaceC0984A) {
        TypeReference typeReference = (TypeReference) interfaceC0984A;
        return new TypeReference(interfaceC0984A.getClassifier(), interfaceC0984A.getArguments(), typeReference.getPlatformTypeUpperBound(), typeReference.getFlags() | 2);
    }

    public InterfaceC1005j mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public InterfaceC1007l mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public InterfaceC1009n mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    public InterfaceC0984A nothingType(InterfaceC0984A interfaceC0984A) {
        TypeReference typeReference = (TypeReference) interfaceC0984A;
        return new TypeReference(interfaceC0984A.getClassifier(), interfaceC0984A.getArguments(), typeReference.getPlatformTypeUpperBound(), typeReference.getFlags() | 4);
    }

    public InterfaceC0984A platformType(InterfaceC0984A interfaceC0984A, InterfaceC0984A interfaceC0984A2) {
        return new TypeReference(interfaceC0984A.getClassifier(), interfaceC0984A.getArguments(), interfaceC0984A2, ((TypeReference) interfaceC0984A).getFlags());
    }

    public u property0(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public w property1(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public y property2(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    public String renderLambdaToString(Lambda lambda) {
        return renderLambdaToString((FunctionBase) lambda);
    }

    public void setUpperBounds(InterfaceC0985B interfaceC0985B, List<InterfaceC0984A> list) {
        ((TypeParameterReference) interfaceC0985B).setUpperBounds(list);
    }

    public InterfaceC0984A typeOf(InterfaceC1000e interfaceC1000e, List<C0987D> list, boolean z3) {
        return new TypeReference(interfaceC1000e, list, z3);
    }

    public InterfaceC0985B typeParameter(Object obj, String str, EnumC0988E enumC0988E, boolean z3) {
        return new TypeParameterReference(obj, str, enumC0988E, z3);
    }

    public InterfaceC0999d createKotlinClass(Class cls, String str) {
        return new ClassReference(cls);
    }

    public InterfaceC0999d getOrCreateKotlinClass(Class cls, String str) {
        return new ClassReference(cls);
    }

    public String renderLambdaToString(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith(KOTLIN_JVM_FUNCTIONS) ? string.substring(21) : string;
    }
}
