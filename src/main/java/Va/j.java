package Va;

import Ja.C0500g;
import R0.G;
import Za.C0676o;
import ab.C0720j;
import ab.C0722l;
import ab.InterfaceC0721k;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3796K;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;
import n3.C4015c;
import sa.C4418b;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ya.o f7995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3787B f7996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f7997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f7998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0630b f7999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3796K f8000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f8001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f8002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4418b f8003i;
    public final n j;
    public final Iterable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Y1.h f8004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f8005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC3927b f8006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC3929d f8007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0500g f8008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC0721k f8009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f8010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f8011s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h f8012t;

    public j(Ya.o storageManager, InterfaceC3787B moduleDescriptor, f classDataFinder, InterfaceC0630b annotationAndConstantLoader, InterfaceC3796K packageFragmentProvider, m errorReporter, n flexibleTypeDeserializer, Iterable fictitiousClassDescriptorFactories, Y1.h notFoundClasses, InterfaceC3927b additionalClassPartsProvider, InterfaceC3929d platformDependentDeclarationFilter, C0500g extensionRegistryLite, InterfaceC0721k kotlinTypeChecker, Rb.c samConversionResolver, List typeAttributeTranslators, l enumEntriesDeserializationSupport) {
        k configuration = k.f8013c;
        k localClassifierTypeSettings = k.f8017g;
        C4418b lookupTracker = C4418b.f37286a;
        k contractDeserializer = i.f7994a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.checkNotNullParameter(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.checkNotNullParameter(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f7995a = storageManager;
        this.f7996b = moduleDescriptor;
        this.f7997c = configuration;
        this.f7998d = classDataFinder;
        this.f7999e = annotationAndConstantLoader;
        this.f8000f = packageFragmentProvider;
        this.f8001g = localClassifierTypeSettings;
        this.f8002h = errorReporter;
        this.f8003i = lookupTracker;
        this.j = flexibleTypeDeserializer;
        this.k = fictitiousClassDescriptorFactories;
        this.f8004l = notFoundClasses;
        this.f8005m = contractDeserializer;
        this.f8006n = additionalClassPartsProvider;
        this.f8007o = platformDependentDeclarationFilter;
        this.f8008p = extensionRegistryLite;
        this.f8009q = kotlinTypeChecker;
        this.f8010r = typeAttributeTranslators;
        this.f8011s = enumEntriesDeserializationSupport;
        this.f8012t = new h(this);
    }

    public final D6.e a(InterfaceC3792G descriptor, Fa.f nameResolver, Fa.g typeTable, Fa.h versionRequirementTable, Fa.a metadataVersion, Ba.h hVar) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new D6.e(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, hVar, null, K9.w.f4882a);
    }

    public final InterfaceC3811f b(Ia.b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Set set = h.f7991c;
        return this.f8012t.a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Ya.o oVar, InterfaceC3787B interfaceC3787B, G g10, C4015c c4015c, InterfaceC3796K interfaceC3796K, Iterable iterable, Y1.h hVar, InterfaceC3927b interfaceC3927b, InterfaceC3929d interfaceC3929d, C0500g c0500g, C0722l c0722l, Rb.c cVar, k kVar, int i7) {
        C0722l c0722l2;
        k kVar2 = m.f8020a;
        k kVar3 = k.f8015e;
        if ((i7 & 65536) != 0) {
            InterfaceC0721k.f9153b.getClass();
            c0722l2 = C0720j.f9152b;
        } else {
            c0722l2 = c0722l;
        }
        this(oVar, interfaceC3787B, g10, c4015c, interfaceC3796K, kVar2, kVar3, iterable, hVar, interfaceC3927b, interfaceC3929d, c0500g, c0722l2, cVar, Yb.l.X(C0676o.f9005a), (i7 & 524288) != 0 ? k.f8014d : kVar);
    }
}
