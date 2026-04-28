package wa;

import Aa.q;
import Ba.f;
import Ba.g;
import Ya.l;
import ab.C0722l;
import ha.n;
import ka.C3804T;
import kotlin.jvm.internal.Intrinsics;
import na.z;
import o7.h;
import pa.C4227c;
import pa.C4229e;
import sa.C4418b;
import ta.C4455d;
import ta.u;

/* JADX INFO: renamed from: wa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4568a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f38601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4227c f38602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f38603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ua.h f38604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4229e f38605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ua.h f38606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ua.h f38607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rb.c f38608i;
    public final C4229e j;
    public final h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f38609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3804T f38610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4418b f38611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z f38612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n f38613p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C4455d f38614q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q f38615r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ta.n f38616s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C4569b f38617t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0722l f38618u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final u f38619v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g f38620w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Qa.e f38621x;

    public C4568a(l storageManager, h finder, C4227c kotlinClassFinder, f deserializedDescriptorResolver, ua.h signaturePropagator, C4229e errorReporter, ua.h javaPropertyInitializerEvaluator, Rb.c samConversionResolver, C4229e sourceElementFactory, h moduleClassResolver, g packagePartProvider, C3804T supertypeLoopChecker, C4418b lookupTracker, z module, n reflectionTypes, C4455d annotationTypeQualifierResolver, q signatureEnhancement, ta.n javaClassesTracker, C4569b settings, C0722l kotlinTypeChecker, u javaTypeEnhancementState, g javaModuleResolver) {
        ua.h javaResolverCache = ua.h.f37886b;
        Qa.e.f6775a.getClass();
        Qa.a syntheticPartsProvider = Qa.d.f6774b;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(signaturePropagator, "signaturePropagator");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        Intrinsics.checkNotNullParameter(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(sourceElementFactory, "sourceElementFactory");
        Intrinsics.checkNotNullParameter(moduleClassResolver, "moduleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        Intrinsics.checkNotNullParameter(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(reflectionTypes, "reflectionTypes");
        Intrinsics.checkNotNullParameter(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkNotNullParameter(signatureEnhancement, "signatureEnhancement");
        Intrinsics.checkNotNullParameter(javaClassesTracker, "javaClassesTracker");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.checkNotNullParameter(javaModuleResolver, "javaModuleResolver");
        Intrinsics.checkNotNullParameter(syntheticPartsProvider, "syntheticPartsProvider");
        this.f38600a = storageManager;
        this.f38601b = finder;
        this.f38602c = kotlinClassFinder;
        this.f38603d = deserializedDescriptorResolver;
        this.f38604e = signaturePropagator;
        this.f38605f = errorReporter;
        this.f38606g = javaResolverCache;
        this.f38607h = javaPropertyInitializerEvaluator;
        this.f38608i = samConversionResolver;
        this.j = sourceElementFactory;
        this.k = moduleClassResolver;
        this.f38609l = packagePartProvider;
        this.f38610m = supertypeLoopChecker;
        this.f38611n = lookupTracker;
        this.f38612o = module;
        this.f38613p = reflectionTypes;
        this.f38614q = annotationTypeQualifierResolver;
        this.f38615r = signatureEnhancement;
        this.f38616s = javaClassesTracker;
        this.f38617t = settings;
        this.f38618u = kotlinTypeChecker;
        this.f38619v = javaTypeEnhancementState;
        this.f38620w = javaModuleResolver;
        this.f38621x = syntheticPartsProvider;
    }
}
