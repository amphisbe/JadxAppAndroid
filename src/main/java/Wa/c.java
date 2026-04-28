package Wa;

import K9.q;
import R0.G;
import Va.j;
import Va.k;
import Va.m;
import Y1.h;
import Ya.o;
import ha.InterfaceC3633c;
import ha.p;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import ka.C3795J;
import ka.InterfaceC3787B;
import ka.InterfaceC3793H;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC3927b;
import ma.InterfaceC3929d;
import n3.C4015c;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC3633c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8132b = new e();

    public InterfaceC3793H a(o storageManager, InterfaceC3787B module, Iterable classDescriptorFactories, InterfaceC3929d platformDependentDeclarationFilter, InterfaceC3927b additionalClassPartsProvider, boolean z3) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "builtInsModule");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set packageFqNames = p.f32929q;
        b loadResource = new b(1, this.f8132b, 0);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(packageFqNames, "packageFqNames");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        Set<Ia.c> set = packageFqNames;
        ArrayList arrayList = new ArrayList(q.k0(set, 10));
        for (Ia.c cVar : set) {
            a.f8130m.getClass();
            String strA = a.a(cVar);
            InputStream inputStream = (InputStream) loadResource.invoke(strA);
            if (inputStream == null) {
                throw new IllegalStateException(Z1.a.l("Resource not found in classpath: ", strA));
            }
            arrayList.add(I4.d.c(cVar, storageManager, module, inputStream));
        }
        C3795J c3795j = new C3795J(arrayList);
        h hVar = new h(storageManager, module);
        G g10 = new G(c3795j);
        a aVar = a.f8130m;
        C4015c c4015c = new C4015c(module, hVar, aVar);
        k DO_NOTHING = m.f8020a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        j jVar = new j(storageManager, module, g10, c4015c, c3795j, classDescriptorFactories, hVar, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f7871a, null, new Rb.c(storageManager), null, 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).G0(jVar);
        }
        return c3795j;
    }
}
