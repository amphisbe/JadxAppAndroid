package Ka;

import K9.y;
import ba.z;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements k {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ z[] f4937X = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "startFromName", "getStartFromName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "debugMode", "getDebugMode()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "verbose", "getVerbose()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(m.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final l f4938A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final l f4939B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final l f4940C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final l f4941D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final l f4942E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final l f4943F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final l f4944G;
    public final l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final l f4945I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final l f4946J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final l f4947K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final l f4948L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final l f4949M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final l f4950N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final l f4951O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final l f4952P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final l f4953Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final l f4954R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final l f4955S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final l f4956T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final l f4957U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final l f4958V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final l f4959W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f4961b = new l(b.f4891d, this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f4963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f4964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f4965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f4966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f4967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f4968i;
    public final l j;
    public final l k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f4969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f4970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l f4971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l f4972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l f4973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l f4974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f4975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f4976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final l f4977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l f4978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f4979v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final l f4980w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final l f4981x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f4982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final l f4983z;

    public m() {
        Boolean bool = Boolean.TRUE;
        this.f4962c = new l(bool, this);
        this.f4963d = new l(bool, this);
        this.f4964e = new l(j.f4919b, this);
        Boolean bool2 = Boolean.FALSE;
        this.f4965f = new l(bool2, this);
        this.f4966g = new l(bool2, this);
        this.f4967h = new l(bool2, this);
        this.f4968i = new l(bool2, this);
        this.j = new l(bool2, this);
        this.k = new l(bool, this);
        this.f4969l = new l(bool2, this);
        this.f4970m = new l(bool2, this);
        this.f4971n = new l(bool2, this);
        this.f4972o = new l(bool, this);
        this.f4973p = new l(bool, this);
        this.f4974q = new l(bool2, this);
        this.f4975r = new l(bool2, this);
        this.f4976s = new l(bool2, this);
        this.f4977t = new l(bool2, this);
        this.f4978u = new l(bool2, this);
        this.f4979v = new l(null, this);
        this.f4980w = new l(bool2, this);
        this.f4981x = new l(bool2, this);
        this.f4982y = new l(d.f4905p, this);
        this.f4983z = new l(d.f4906q, this);
        this.f4938A = new l(bool, this);
        this.f4939B = new l(p.f4987b, this);
        this.f4940C = new l(e.f4908a, this);
        this.f4941D = new l(u.f4996a, this);
        this.f4942E = new l(q.f4989a, this);
        this.f4943F = new l(bool2, this);
        this.f4944G = new l(bool2, this);
        this.H = new l(r.f4993a, this);
        this.f4945I = new l(bool2, this);
        this.f4946J = new l(bool2, this);
        this.f4947K = new l(y.f4884a, this);
        this.f4948L = new l(n.f4984a, this);
        this.f4949M = new l(null, this);
        this.f4950N = new l(a.f4885c, this);
        this.f4951O = new l(bool2, this);
        this.f4952P = new l(bool, this);
        this.f4953Q = new l(bool, this);
        this.f4954R = new l(bool2, this);
        this.f4955S = new l(bool, this);
        this.f4956T = new l(bool, this);
        this.f4957U = new l(bool2, this);
        this.f4958V = new l(bool2, this);
        this.f4959W = new l(bool, this);
    }

    @Override // Ka.k
    public final void a() {
        this.f4943F.b(this, f4937X[30], Boolean.TRUE);
    }

    @Override // Ka.k
    public final void b() {
        this.f4944G.b(this, f4937X[31], Boolean.TRUE);
    }

    @Override // Ka.k
    public final void c(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f4961b.b(this, f4937X[0], cVar);
    }

    @Override // Ka.k
    public final void d() {
        this.f4980w.b(this, f4937X[21], Boolean.TRUE);
    }

    @Override // Ka.k
    public final void e() {
        this.f4965f.b(this, f4937X[4], Boolean.TRUE);
    }

    @Override // Ka.k
    public final Set f() {
        return (Set) this.f4948L.a(this, f4937X[36]);
    }

    @Override // Ka.k
    public final void g() {
        this.f4981x.b(this, f4937X[22], Boolean.TRUE);
    }

    @Override // Ka.k
    public final void h() {
        this.f4967h.b(this, f4937X[6], Boolean.TRUE);
    }

    @Override // Ka.k
    public final void i(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f4964e.b(this, f4937X[3], set);
    }

    @Override // Ka.k
    public final void j(LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<set-?>");
        this.f4948L.b(this, f4937X[36], linkedHashSet);
    }

    @Override // Ka.k
    public final void k() {
        this.f4962c.b(this, f4937X[1], Boolean.FALSE);
    }

    @Override // Ka.k
    public final void l(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.f4942E.b(this, f4937X[29], qVar);
    }

    @Override // Ka.k
    public final void m() {
        s sVar = u.f4997b;
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.f4941D.b(this, f4937X[28], sVar);
    }

    public final boolean n() {
        return ((Boolean) this.f4967h.a(this, f4937X[6])).booleanValue();
    }
}
