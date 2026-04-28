package ha;

import ja.C3721i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3793H;
import kotlin.jvm.internal.Intrinsics;
import na.C4073k;
import na.C4084v;
import na.z;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f32856b;

    public /* synthetic */ l(z zVar, int i7) {
        this.f32855a = i7;
        this.f32856b = zVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f32855a) {
            case 0:
                z module = this.f32856b;
                Intrinsics.checkNotNullParameter(module, "$module");
                return ((C4084v) module.d0(p.f32923i)).f35187g;
            case 1:
                z moduleDescriptor = this.f32856b;
                Intrinsics.checkNotNullParameter(moduleDescriptor, "$moduleDescriptor");
                return new C3721i(moduleDescriptor);
            default:
                z this$0 = this.f32856b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Fa.g gVar = this$0.f35198g;
                if (gVar == null) {
                    StringBuilder sb2 = new StringBuilder("Dependencies of module ");
                    String str = this$0.getName().f4115a;
                    Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                    sb2.append(str);
                    sb2.append(" were not set before querying module content");
                    throw new AssertionError(sb2.toString());
                }
                this$0.E0();
                List list = gVar.f3075b;
                list.contains(this$0);
                List list2 = list;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(K9.q.k0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    InterfaceC3793H interfaceC3793H = ((z) it2.next()).f35199h;
                    Intrinsics.checkNotNull(interfaceC3793H);
                    arrayList.add(interfaceC3793H);
                }
                return new C4073k(arrayList, "CompositeProvider@ModuleDescriptor for " + this$0.getName());
        }
    }
}
