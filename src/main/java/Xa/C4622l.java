package xa;

import Za.AbstractC0685y;
import java.lang.reflect.Modifier;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import na.C4054J;

/* JADX INFO: renamed from: xa.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4622l implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4622l f38829b = new C4622l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4622l f38830c = new C4622l(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4622l f38831d = new C4622l(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4622l f38832e = new C4622l(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4622l f38833f = new C4622l(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38834a;

    public /* synthetic */ C4622l(int i7) {
        this.f38834a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f38834a) {
            case 0:
                qa.v it = (qa.v) obj;
                int i7 = C4624n.f38837v;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!Modifier.isStatic(it.b().getModifiers()));
            case 1:
                C4054J selectMostSpecificInEachOverridableGroup = (C4054J) obj;
                ba.z[] zVarArr = z.f38874m;
                Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                qa.v it2 = (qa.v) obj;
                int i9 = C4608C.f38782p;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(Modifier.isStatic(it2.b().getModifiers()));
            case 3:
                Sa.o it3 = (Sa.o) obj;
                int i10 = C4608C.f38782p;
                Intrinsics.checkNotNullParameter(it3, "it");
                return it3.f();
            default:
                int i11 = C4608C.f38782p;
                InterfaceC3814i interfaceC3814iD = ((AbstractC0685y) obj).h0().d();
                if (interfaceC3814iD instanceof InterfaceC3811f) {
                    return (InterfaceC3811f) interfaceC3814iD;
                }
                return null;
        }
    }
}
