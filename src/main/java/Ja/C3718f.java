package ja;

import K9.t;
import java.util.ArrayList;
import java.util.List;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import na.C4084v;

/* JADX INFO: renamed from: ja.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3718f implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3718f f33462a = new C3718f();

    @Override // W9.l
    public final Object invoke(Object obj) {
        InterfaceC3787B module = (InterfaceC3787B) obj;
        C3717e c3717e = C3719g.f33463d;
        Intrinsics.checkNotNullParameter(module, "module");
        List list = (List) U8.b.v(((C4084v) module.d0(C3719g.f33465f)).f35185e, C4084v.f35182h[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof Wa.d) {
                arrayList.add(obj2);
            }
        }
        return (Wa.d) t.C0(arrayList);
    }
}
