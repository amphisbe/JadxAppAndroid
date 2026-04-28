package Pa;

import W9.l;
import ka.InterfaceC3809d;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6391b = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6392a;

    public /* synthetic */ b(int i7) {
        this.f6392a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f6392a) {
            case 0:
                InterfaceC3817l it = (InterfaceC3817l) obj;
                int i7 = e.f6396a;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.d();
            default:
                InterfaceC3809d interfaceC3809d = (InterfaceC3809d) obj;
                Intrinsics.checkNotNull(interfaceC3809d);
                return e.l(interfaceC3809d);
        }
    }
}
