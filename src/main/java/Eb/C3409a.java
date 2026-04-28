package eb;

import W9.l;
import Za.e0;
import ka.InterfaceC3814i;
import ka.V;
import ka.W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3409a implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3409a f31639b = new C3409a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3409a f31640c = new C3409a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31641a;

    public /* synthetic */ C3409a(int i7) {
        this.f31641a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        e0 it = (e0) obj;
        switch (this.f31641a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC3814i interfaceC3814iD = it.h0().d();
                boolean z3 = false;
                if (interfaceC3814iD != null) {
                    Intrinsics.checkNotNullParameter(interfaceC3814iD, "<this>");
                    if ((interfaceC3814iD instanceof W) && (((W) interfaceC3814iD).d() instanceof V)) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC3814i interfaceC3814iD2 = it.h0().d();
                boolean z7 = false;
                if (interfaceC3814iD2 != null && ((interfaceC3814iD2 instanceof V) || (interfaceC3814iD2 instanceof W))) {
                    z7 = true;
                }
                return Boolean.valueOf(z7);
        }
    }
}
