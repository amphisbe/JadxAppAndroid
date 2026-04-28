package ea;

import Za.C0676o;
import ab.C0720j;
import ab.C0722l;
import ab.InterfaceC0721k;
import ia.C3684a;
import ja.C3719g;
import ja.C3722j;
import ja.C3728p;
import ja.C3730r;
import ja.EnumC3720h;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import ka.C3804T;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import na.C4073k;
import pa.C4227c;
import pa.C4229e;
import qa.AbstractC4285c;
import sa.C4418b;
import ta.C4455d;
import wa.C4568a;
import wa.C4569b;
import wa.C4571d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f31617a = new ConcurrentHashMap();

    public static final pa.f a(Class cls) {
        Ya.l lVar;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = AbstractC4285c.d(cls);
        C0 c02 = new C0(classLoader);
        ConcurrentHashMap concurrentHashMap = f31617a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(c02);
        if (weakReference != null) {
            pa.f fVar = (pa.f) weakReference.get();
            if (fVar != null) {
                return fVar;
            }
            concurrentHashMap.remove(c02, weakReference);
        }
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        C4227c kotlinClassFinder = new C4227c(classLoader);
        ClassLoader classLoader2 = J9.A.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
        C4227c finder = new C4227c(classLoader2);
        o7.h javaClassFinder = new o7.h(classLoader);
        String moduleName = "runtime module for " + classLoader;
        C4229e errorReporter = C4229e.f36096b;
        C4229e javaSourceElementFactory = C4229e.f36097c;
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(finder, "jvmBuiltInsKotlinClassFinder");
        Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
        Ya.l storageManager = new Ya.l("DeserializationComponentsForJava.ModuleData");
        EnumC3720h enumC3720h = EnumC3720h.f33471a;
        C3722j c3722j = new C3722j(storageManager);
        Ia.f fVarG = Ia.f.g("<" + moduleName + '>');
        Intrinsics.checkNotNullExpressionValue(fVarG, "special(...)");
        na.z moduleDescriptor = new na.z(fVarG, storageManager, c3722j, 56);
        Ya.n nVar = storageManager.f8687a;
        nVar.lock();
        try {
            if (c3722j.f32837a == null) {
                c3722j.f32837a = moduleDescriptor;
                nVar.unlock();
                Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
                ha.l computation = new ha.l(moduleDescriptor, 1);
                Intrinsics.checkNotNullParameter(computation, "computation");
                c3722j.f33475f = computation;
                Ba.f deserializedDescriptorResolver = new Ba.f();
                o7.h singleModuleClassResolver = new o7.h(11);
                Y1.h notFoundClasses = new Y1.h(storageManager, moduleDescriptor);
                C0 c03 = c02;
                Ba.g packagePartProvider = Ba.g.f606d;
                Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
                Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                Intrinsics.checkNotNullParameter(storageManager, "storageManager");
                Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
                Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
                Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
                Intrinsics.checkNotNullParameter(singleModuleClassResolver, "singleModuleClassResolver");
                Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
                ua.h DO_NOTHING = ua.h.f37887c;
                Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
                ua.h EMPTY = ua.h.f37886b;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                ua.h hVar = ua.h.f37885a;
                Rb.c cVar = new Rb.c(storageManager);
                C3804T c3804t = C3804T.f33986c;
                C4418b c4418b = C4418b.f37286a;
                ha.n nVar2 = new ha.n(moduleDescriptor, notFoundClasses);
                ta.u uVar = ta.u.f37600d;
                C4455d c4455d = new C4455d(uVar);
                C4569b javaResolverSettings = C4569b.f38622a;
                Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
                Aa.f typeEnhancement = new Aa.f();
                Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
                Aa.q qVar = new Aa.q();
                ta.n nVar3 = ta.n.f37583a;
                InterfaceC0721k.f9153b.getClass();
                C0722l kotlinTypeChecker = C0720j.f9152b;
                C4571d lazyJavaPackageFragmentProvider = new C4571d(new C4568a(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, hVar, cVar, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, c3804t, c4418b, moduleDescriptor, nVar2, c4455d, qVar, nVar3, javaResolverSettings, kotlinTypeChecker, uVar, new Ba.g()));
                Ha.f jvmMetadataVersion = Ha.f.f3858g;
                Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
                Intrinsics.checkNotNullParameter(storageManager, "storageManager");
                Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
                Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
                Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
                Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
                qc.c cVar2 = new qc.c(deserializedDescriptorResolver, kotlinClassFinder);
                Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
                Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
                Intrinsics.checkNotNullParameter(storageManager, "storageManager");
                Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
                Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
                Ba.d dVar = new Ba.d(moduleDescriptor, notFoundClasses, storageManager, kotlinClassFinder);
                Intrinsics.checkNotNullParameter(jvmMetadataVersion, "<set-?>");
                dVar.f597f = jvmMetadataVersion;
                Va.k deserializationConfiguration = Va.k.f8013c;
                R1.q deserializationComponentsForJava = new R1.q(storageManager, moduleDescriptor, cVar2, dVar, lazyJavaPackageFragmentProvider, notFoundClasses, kotlinTypeChecker, new Fa.g(Yb.l.X(C0676o.f9005a), 1));
                Intrinsics.checkNotNullParameter(deserializationComponentsForJava, "components");
                Va.j jVar = (Va.j) deserializationComponentsForJava.f6940b;
                Intrinsics.checkNotNullParameter(jVar, "<set-?>");
                deserializedDescriptorResolver.f603a = jVar;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                V6.c cVar3 = new V6.c(lazyJavaPackageFragmentProvider);
                Intrinsics.checkNotNullParameter(cVar3, "<set-?>");
                singleModuleClassResolver.f35541b = cVar3;
                C3728p additionalClassPartsProvider = c3722j.I();
                C3728p platformDependentDeclarationFilter = c3722j.I();
                Rb.c samConversionResolver = new Rb.c(storageManager);
                Intrinsics.checkNotNullParameter(storageManager, "storageManager");
                Intrinsics.checkNotNullParameter(finder, "finder");
                Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
                Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
                Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
                Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
                Intrinsics.checkNotNullParameter(deserializationConfiguration, "deserializationConfiguration");
                Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
                Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
                C3730r c3730r = new C3730r(storageManager, finder, moduleDescriptor);
                R0.G g10 = new R0.G(c3730r);
                Wa.a aVar = Wa.a.f8130m;
                C4015c c4015c = new C4015c(moduleDescriptor, notFoundClasses, aVar);
                Intrinsics.checkNotNullExpressionValue(Va.m.f8020a, "DO_NOTHING");
                Va.j jVar2 = new Va.j(storageManager, moduleDescriptor, g10, c4015c, c3730r, K9.p.f0(new C3684a(storageManager, moduleDescriptor), new C3719g(storageManager, moduleDescriptor)), notFoundClasses, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f7871a, kotlinTypeChecker, samConversionResolver, Va.k.f8016f, 262144);
                Intrinsics.checkNotNullParameter(jVar2, "<set-?>");
                c3730r.f33502c = jVar2;
                moduleDescriptor.F0(moduleDescriptor);
                C4073k providerForModuleContent = new C4073k(K9.p.f0(lazyJavaPackageFragmentProvider, c3730r), "CompositeProvider@RuntimeModuleData for " + moduleDescriptor);
                Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
                moduleDescriptor.f35199h = providerForModuleContent;
                Intrinsics.checkNotNullParameter(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                pa.f fVar2 = new pa.f(jVar, new a2.f(deserializedDescriptorResolver, kotlinClassFinder));
                while (true) {
                    C0 c04 = c03;
                    ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                    WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(c04, new WeakReference(fVar2));
                    if (weakReference2 == null) {
                        return fVar2;
                    }
                    pa.f fVar3 = (pa.f) weakReference2.get();
                    if (fVar3 != null) {
                        return fVar3;
                    }
                    concurrentHashMap3.remove(c04, weakReference2);
                    c03 = c04;
                    concurrentHashMap2 = concurrentHashMap3;
                }
            } else {
                lVar = storageManager;
                try {
                    throw new AssertionError("Built-ins module is already set: " + c3722j.f32837a + " (attempting to reset to " + moduleDescriptor + ")");
                } catch (Throwable th) {
                    e = th;
                }
            }
        } catch (Throwable th2) {
            e = th2;
            lVar = storageManager;
        }
        try {
            lVar.f8688b.getClass();
            Intrinsics.checkNotNullParameter(e, "e");
            throw e;
        } catch (Throwable th3) {
            nVar.unlock();
            throw th3;
        }
    }
}
