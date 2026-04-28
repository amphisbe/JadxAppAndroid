package xa;

import D2.F;
import K9.AbstractC0528l;
import Za.AbstractC0685y;
import Za.a0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ka.C3821p;
import ka.InterfaceC3811f;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import la.C3859f;
import la.C3860g;
import na.C4061Q;
import na.C4070h;
import qa.AbstractC4279A;
import qa.C4280B;
import va.C4535b;
import wa.C4568a;
import wa.C4570c;
import wa.InterfaceC4572e;
import ya.C4724a;

/* JADX INFO: renamed from: xa.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4620j implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38824a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A5.e f38825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4624n f38826c;

    public C4620j(A5.e eVar, C4624n c4624n) {
        this.f38825b = eVar;
        this.f38826c = c4624n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, na.h, na.s, va.b] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v22, types: [xa.n] */
    /* JADX WARN: Type inference failed for: r2v27, types: [xa.n] */
    /* JADX WARN: Type inference failed for: r8v9, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // W9.a
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        C4624n c4624n;
        C4610E c4610e;
        int i7;
        A5.e eVar;
        List listG0;
        String str;
        String str2;
        ?? EmptyList;
        a2.f fVar;
        J9.j jVar;
        ?? r14;
        List listD;
        switch (this.f38824a) {
            case 0:
                C4624n this$0 = this.f38826c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                A5.e c5 = this.f38825b;
                Intrinsics.checkNotNullParameter(c5, "$c");
                Constructor<?>[] declaredConstructors = this$0.f38839o.f36427a.getDeclaredConstructors();
                Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
                List listZ = lb.k.Z(lb.k.V(lb.k.O(AbstractC0528l.n0(declaredConstructors), qa.i.f36422a), qa.j.f36423a));
                ArrayList arrayList = new ArrayList(listZ.size());
                Iterator it = listZ.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    A5.e eVar2 = this$0.f38875b;
                    InterfaceC3811f interfaceC3811f = this$0.f38838n;
                    if (!zHasNext) {
                        qa.n nVar = this$0.f38839o;
                        boolean zG = nVar.g();
                        C3859f c3859f = C3860g.f34179a;
                        int i9 = 6;
                        C4610E c4610e2 = null;
                        if (zG) {
                            C4535b c4535bW0 = C4535b.W0(interfaceC3811f, c3859f, true, ((C4568a) eVar2.f190b).j.a(nVar));
                            Intrinsics.checkNotNullExpressionValue(c4535bW0, "createJavaConstructor(...)");
                            ArrayList arrayListF = nVar.f();
                            ArrayList arrayList2 = new ArrayList(arrayListF.size());
                            C4724a c4724aX = J4.i.x(a0.f8966b, false, false, null, 6);
                            Iterator it2 = arrayListF.iterator();
                            int i10 = 0;
                            while (it2.hasNext()) {
                                qa.z zVar = (qa.z) it2.next();
                                arrayList2.add(new C4061Q(c4535bW0, null, i10, c3859f, zVar.c(), ((a2.f) eVar2.f194f).G(zVar.f(), c4724aX), false, false, false, null, ((C4568a) eVar2.f190b).j.a(zVar)));
                                c4610e2 = null;
                                i9 = 6;
                                i10++;
                                it2 = it2;
                                c4724aX = c4724aX;
                                this$0 = this$0;
                            }
                            c4624n = this$0;
                            c4610e = c4610e2;
                            i7 = i9;
                            c4535bW0.O0(false);
                            C3821p PROTECTED_AND_PACKAGE = interfaceC3811f.getVisibility();
                            Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "getVisibility(...)");
                            if (Intrinsics.areEqual(PROTECTED_AND_PACKAGE, ta.p.f37588b)) {
                                PROTECTED_AND_PACKAGE = ta.p.f37589c;
                                Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                            }
                            c4535bW0.T0(arrayList2, PROTECTED_AND_PACKAGE);
                            c4535bW0.N0(false);
                            c4535bW0.P0(interfaceC3811f.f());
                            String strF = fc.a.f(c4535bW0, 2);
                            if (arrayList.isEmpty()) {
                                arrayList.add(c4535bW0);
                                ((C4568a) c5.f190b).f38606g.getClass();
                            } else {
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    if (Intrinsics.areEqual(fc.a.f((C4070h) it3.next(), 2), strF)) {
                                    }
                                }
                                arrayList.add(c4535bW0);
                                ((C4568a) c5.f190b).f38606g.getClass();
                            }
                        } else {
                            c4624n = this$0;
                            c4610e = null;
                            i7 = 6;
                        }
                        ((Qa.a) ((C4568a) c5.f190b).f38621x).a(interfaceC3811f, arrayList, c5);
                        C4568a c4568a = (C4568a) c5.f190b;
                        if (arrayList.isEmpty()) {
                            Class cls = nVar.f36427a;
                            boolean zIsAnnotation = cls.isAnnotation();
                            cls.isInterface();
                            if (zIsAnnotation) {
                                ?? W02 = C4535b.W0(interfaceC3811f, c3859f, true, ((C4568a) eVar2.f190b).j.a(nVar));
                                Intrinsics.checkNotNullExpressionValue(W02, "createJavaConstructor(...)");
                                if (zIsAnnotation) {
                                    Collection collectionD = nVar.d();
                                    EmptyList = new ArrayList(collectionD.size());
                                    C4724a c4724aX2 = J4.i.x(a0.f8966b, true, false, c4610e, i7);
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList<qa.w> arrayList4 = new ArrayList();
                                    for (Object obj : collectionD) {
                                        if (Intrinsics.areEqual(((qa.w) obj).c(), ta.y.f37612b)) {
                                            arrayList3.add(obj);
                                        } else {
                                            arrayList4.add(obj);
                                        }
                                    }
                                    arrayList3.size();
                                    qa.w wVar = (qa.w) K9.t.E0(arrayList3);
                                    a2.f fVar2 = (a2.f) eVar2.f194f;
                                    if (wVar != null) {
                                        AbstractC4279A abstractC4279AF = wVar.f();
                                        if (abstractC4279AF instanceof qa.h) {
                                            qa.h hVar = (qa.h) abstractC4279AF;
                                            jVar = new J9.j(fVar2.F(hVar, c4724aX2, true), fVar2.G(hVar.f36420b, c4724aX2));
                                        } else {
                                            jVar = new J9.j(fVar2.G(abstractC4279AF, c4724aX2), c4610e);
                                        }
                                        fVar = fVar2;
                                        str = "getVisibility(...)";
                                        eVar = c5;
                                        str2 = "PROTECTED_AND_PACKAGE";
                                        c4624n.v(EmptyList, W02, 0, wVar, (AbstractC0685y) jVar.f4471a, (AbstractC0685y) jVar.f4472b);
                                    } else {
                                        fVar = fVar2;
                                        str = "getVisibility(...)";
                                        eVar = c5;
                                        str2 = "PROTECTED_AND_PACKAGE";
                                    }
                                    int i11 = wVar != null ? 1 : 0;
                                    int i12 = 0;
                                    for (qa.w wVar2 : arrayList4) {
                                        a2.f fVar3 = fVar;
                                        c4624n.v(EmptyList, W02, i12 + i11, wVar2, fVar3.G(wVar2.f(), c4724aX2), null);
                                        i12++;
                                        fVar = fVar3;
                                    }
                                } else {
                                    str = "getVisibility(...)";
                                    eVar = c5;
                                    str2 = "PROTECTED_AND_PACKAGE";
                                    EmptyList = Collections.emptyList();
                                }
                                W02.O0(false);
                                C3821p visibility = interfaceC3811f.getVisibility();
                                Intrinsics.checkNotNullExpressionValue(visibility, str);
                                if (Intrinsics.areEqual(visibility, ta.p.f37588b)) {
                                    visibility = ta.p.f37589c;
                                    Intrinsics.checkNotNullExpressionValue(visibility, str2);
                                }
                                W02.T0(EmptyList, visibility);
                                W02.N0(true);
                                W02.P0(interfaceC3811f.f());
                                ((C4568a) eVar2.f190b).f38606g.getClass();
                                r14 = W02;
                            } else {
                                r14 = c4610e;
                                eVar = c5;
                            }
                            listG0 = K9.p.g0(r14);
                        } else {
                            eVar = c5;
                            listG0 = arrayList;
                        }
                        return K9.t.c1(c4568a.f38615r.c(eVar, listG0));
                    }
                    qa.q typeParameterOwner = (qa.q) it.next();
                    C4570c c4570cU = com.facebook.appevents.i.u(eVar2, typeParameterOwner);
                    C4568a c4568a2 = (C4568a) eVar2.f190b;
                    C4535b containingDeclaration = C4535b.W0(interfaceC3811f, c4570cU, false, c4568a2.j.a(typeParameterOwner));
                    Intrinsics.checkNotNullExpressionValue(containingDeclaration, "createJavaConstructor(...)");
                    int size = interfaceC3811f.g().size();
                    Intrinsics.checkNotNullParameter(eVar2, "<this>");
                    Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
                    Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
                    A5.e eVar3 = new A5.e(c4568a2, new Gb.y(eVar2, containingDeclaration, typeParameterOwner, size), eVar2.f192d);
                    Constructor constructor = typeParameterOwner.f36431a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    Intrinsics.checkNotNull(genericParameterTypes);
                    if (genericParameterTypes.length == 0) {
                        listD = K9.w.f4882a;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) Yb.d.N(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            throw new IllegalStateException("Illegal generic signature: " + constructor);
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            Intrinsics.checkNotNull(parameterAnnotations);
                            parameterAnnotations = (Annotation[][]) Yb.d.N(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        Intrinsics.checkNotNull(genericParameterTypes);
                        Intrinsics.checkNotNull(parameterAnnotations);
                        listD = typeParameterOwner.d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    F fU = z.u(eVar3, containingDeclaration, listD);
                    List listG = interfaceC3811f.g();
                    Intrinsics.checkNotNullExpressionValue(listG, "getDeclaredTypeParameters(...)");
                    List list = listG;
                    ArrayList typeParameters = typeParameterOwner.getTypeParameters();
                    ArrayList arrayList5 = new ArrayList(K9.q.k0(typeParameters, 10));
                    Iterator it4 = typeParameters.iterator();
                    while (it4.hasNext()) {
                        W wC = ((InterfaceC4572e) eVar3.f191c).c((C4280B) it4.next());
                        Intrinsics.checkNotNull(wC);
                        arrayList5.add(wC);
                    }
                    containingDeclaration.U0((List) fU.f1255c, J4.i.y(typeParameterOwner.e()), K9.t.Q0(arrayList5, list));
                    containingDeclaration.N0(false);
                    containingDeclaration.O0(fU.f1254b);
                    containingDeclaration.P0(interfaceC3811f.f());
                    ((C4568a) eVar3.f190b).f38606g.getClass();
                    arrayList.add(containingDeclaration);
                }
                break;
            default:
                A5.e c8 = this.f38825b;
                Intrinsics.checkNotNullParameter(c8, "$c");
                C4624n this$02 = this.f38826c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return K9.t.g1(((Qa.a) ((C4568a) c8.f190b).f38621x).f(this$02.f38838n, c8));
        }
    }

    public C4620j(C4624n c4624n, A5.e eVar) {
        this.f38826c = c4624n;
        this.f38825b = eVar;
    }
}
