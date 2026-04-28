package ka;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: renamed from: ka.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3824s implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3824s f34031b = new C3824s(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3824s f34032c = new C3824s(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3824s f34033d = new C3824s(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3824s f34034e = new C3824s(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3824s f34035f = new C3824s(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34036a;

    public /* synthetic */ C3824s(int i7) {
        this.f34036a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f34036a) {
            case 0:
                Intrinsics.checkNotNullParameter((Ia.b) obj, "it");
                return 0;
            case 1:
                InterfaceC3792G it = (InterfaceC3792G) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return ((AbstractC4046B) it).f35045e;
            case 2:
                InterfaceC3817l it2 = (InterfaceC3817l) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(it2 instanceof InterfaceC3807b);
            case 3:
                InterfaceC3817l it3 = (InterfaceC3817l) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return Boolean.valueOf(!(it3 instanceof InterfaceC3816k));
            default:
                InterfaceC3817l it4 = (InterfaceC3817l) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                List typeParameters = ((InterfaceC3807b) it4).getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                return K9.t.u0(typeParameters);
        }
    }
}
