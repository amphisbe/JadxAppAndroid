package ea;

import Da.C0378a;
import Da.C0401y;
import Ja.AbstractC0495b;
import Ja.C0500g;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import a.AbstractC0687a;
import ba.EnumC0988E;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0998c;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import ba.InterfaceC1001f;
import ba.InterfaceC1002g;
import ba.InterfaceC1005j;
import ba.InterfaceC1007l;
import ba.InterfaceC1009n;
import da.C3325a;
import ja.C3716d;
import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3827v;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.jvm.internal.ReflectionFactory;
import na.C4054J;

/* JADX INFO: loaded from: classes4.dex */
public class x0 extends ReflectionFactory {
    public static G a(CallableReference callableReference) {
        InterfaceC1001f owner = callableReference.getOwner();
        return owner instanceof G ? (G) owner : C3387d.f31543b;
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0999d createKotlinClass(Class cls) {
        return new C3379A(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC1002g function(FunctionReference functionReference) {
        G container = a(functionReference);
        String name = functionReference.getName();
        String signature = functionReference.getSignature();
        Object boundReceiver = functionReference.getBoundReceiver();
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new I(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0999d getOrCreateKotlinClass(Class cls) {
        return AbstractC3385c.a(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC1001f getOrCreateKotlinPackage(Class jClass, String str) {
        Za.J j = AbstractC3385c.f31536a;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return (InterfaceC1001f) AbstractC3385c.f31537b.p(jClass);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0984A mutableCollectionType(InterfaceC0984A type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AbstractC0685y abstractC0685y = ((r0) type).f31604a;
        if (!(abstractC0685y instanceof Za.B)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + type).toString());
        }
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        InterfaceC3811f interfaceC3811f = interfaceC3814iD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iD : null;
        if (interfaceC3811f == null) {
            throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + type);
        }
        Za.B b8 = (Za.B) abstractC0685y;
        String str = C3716d.f33449a;
        Ia.c cVar = (Ia.c) C3716d.k.get(Pa.e.h(interfaceC3811f));
        if (cVar == null) {
            throw new IllegalArgumentException("Not a readonly collection: " + interfaceC3811f);
        }
        InterfaceC3811f interfaceC3811fI = Pa.e.e(interfaceC3811f).i(cVar);
        Intrinsics.checkNotNullExpressionValue(interfaceC3811fI, "getBuiltInClassByFqName(...)");
        Za.P pL = interfaceC3811fI.l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        return new r0(AbstractC0664c.u(b8, pL), null);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC1005j mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return new K(a(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC1007l mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return new M(a(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC1009n mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return new O(a(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0984A nothingType(InterfaceC0984A type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AbstractC0685y abstractC0685y = ((r0) type).f31604a;
        if (!(abstractC0685y instanceof Za.B)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a Nothing type: " + type).toString());
        }
        Za.B b8 = (Za.B) abstractC0685y;
        Za.P pL = com.bumptech.glide.e.n(abstractC0685y).j("Nothing").l();
        Intrinsics.checkNotNullExpressionValue(pL, "getTypeConstructor(...)");
        return new r0(AbstractC0664c.u(b8, pL), null);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0984A platformType(InterfaceC0984A lowerBound, InterfaceC0984A upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        AbstractC0685y abstractC0685y = ((r0) lowerBound).f31604a;
        Intrinsics.checkNotNull(abstractC0685y, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC0685y abstractC0685y2 = ((r0) upperBound).f31604a;
        Intrinsics.checkNotNull(abstractC0685y2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new r0(AbstractC0664c.f((Za.B) abstractC0685y, (Za.B) abstractC0685y2), null);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final ba.u property0(PropertyReference0 propertyReference0) {
        return new C3384b0(a(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final ba.w property1(PropertyReference1 propertyReference1) {
        return new e0(a(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final ba.y property2(PropertyReference2 propertyReference2) {
        return new h0(a(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final String renderLambdaToString(FunctionBase functionBase) throws Ja.q {
        I iB;
        Intrinsics.checkNotNullParameter(functionBase, "<this>");
        Metadata metadata = (Metadata) functionBase.getClass().getAnnotation(Metadata.class);
        I i7 = null;
        if (metadata != null) {
            String[] data = metadata.d1();
            if (data.length == 0) {
                data = null;
            }
            if (data != null) {
                String[] strings = metadata.d2();
                C0500g c0500g = Ha.h.f3865a;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Ha.a.a(data));
                C0500g c0500g2 = Ha.h.f3865a;
                Ha.g gVarG = Ha.h.g(byteArrayInputStream, strings);
                C0378a c0378a = C0401y.f2008v;
                C0500g c0500g3 = Ha.h.f3865a;
                c0378a.getClass();
                H0.v vVar = new H0.v(byteArrayInputStream);
                AbstractC0495b abstractC0495b = (AbstractC0495b) c0378a.a(vVar, c0500g3);
                try {
                    vVar.b(0);
                    if (!abstractC0495b.isInitialized()) {
                        Ja.q qVar = new Ja.q(new A0.f().getMessage());
                        qVar.f4565a = abstractC0495b;
                        throw qVar;
                    }
                    C0401y c0401y = (C0401y) abstractC0495b;
                    Ha.f fVar = new Ha.f(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = functionBase.getClass();
                    Da.X x3 = c0401y.f2021p;
                    Intrinsics.checkNotNullExpressionValue(x3, "getTypeTable(...)");
                    i7 = new I(C3387d.f31543b, (C4054J) B0.f(cls, c0401y, gVarG, new Fa.g(x3), fVar, C3325a.f31165a));
                } catch (Ja.q e2) {
                    e2.f4565a = abstractC0495b;
                    throw e2;
                }
            }
        }
        if (i7 == null || (iB = B0.b(i7)) == null) {
            return super.renderLambdaToString(functionBase);
        }
        Ka.i iVar = y0.f31636a;
        InterfaceC3827v invoke = iB.f();
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        StringBuilder sb2 = new StringBuilder();
        y0.a(sb2, invoke);
        List listW = invoke.w();
        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
        K9.t.H0(listW, sb2, ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) != 0 ? "" : ")", -1, "...", (112 & 64) != 0 ? null : C3383b.f31531l);
        sb2.append(" -> ");
        AbstractC0685y returnType = invoke.getReturnType();
        Intrinsics.checkNotNull(returnType);
        sb2.append(y0.d(returnType));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final void setUpperBounds(InterfaceC0985B interfaceC0985B, List list) {
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0984A typeOf(InterfaceC1000e interfaceC1000e, List arguments, boolean z3) {
        if (!(interfaceC1000e instanceof ClassBasedDeclarationContainer)) {
            return AbstractC0687a.g(interfaceC1000e, arguments, z3, Collections.emptyList());
        }
        Class<?> jClass = ((ClassBasedDeclarationContainer) interfaceC1000e).getJClass();
        Za.J j = AbstractC3385c.f31536a;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (arguments.isEmpty()) {
            return z3 ? (InterfaceC0984A) AbstractC3385c.f31539d.p(jClass) : (InterfaceC0984A) AbstractC3385c.f31538c.p(jClass);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) AbstractC3385c.f31540e.p(jClass);
        J9.j jVar = new J9.j(arguments, Boolean.valueOf(z3));
        Object obj = concurrentHashMap.get(jVar);
        if (obj == null) {
            r0 r0VarG = AbstractC0687a.g(AbstractC3385c.a(jClass), arguments, z3, K9.w.f4882a);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(jVar, r0VarG);
            obj = objPutIfAbsent == null ? r0VarG : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return (InterfaceC0984A) obj;
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0985B typeParameter(Object obj, String str, EnumC0988E enumC0988E, boolean z3) {
        List<InterfaceC0985B> typeParameters;
        if (obj instanceof InterfaceC0999d) {
            typeParameters = ((InterfaceC0999d) obj).getTypeParameters();
        } else {
            if (!(obj instanceof InterfaceC0998c)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "Type parameter container must be a class or a callable: "));
            }
            typeParameters = ((InterfaceC0998c) obj).getTypeParameters();
        }
        for (InterfaceC0985B interfaceC0985B : typeParameters) {
            if (interfaceC0985B.getName().equals(str)) {
                return interfaceC0985B;
            }
        }
        throw new IllegalArgumentException("Type parameter " + str + " is not found in container: " + obj);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0999d createKotlinClass(Class cls, String str) {
        return new C3379A(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final InterfaceC0999d getOrCreateKotlinClass(Class cls, String str) {
        return AbstractC3385c.a(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    public final String renderLambdaToString(Lambda lambda) {
        return renderLambdaToString((FunctionBase) lambda);
    }
}
