package ea;

import K9.AbstractC0528l;
import aa.C0710f;
import fa.C3479C;
import fa.C3480D;
import fa.InterfaceC3487g;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ka.EnumC3808c;
import ka.InterfaceC3798M;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import na.C4082t;

/* JADX INFO: loaded from: classes4.dex */
public final class W implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f31513b;

    public /* synthetic */ W(Y y10, int i7) {
        this.f31512a = i7;
        this.f31513b = y10;
    }

    @Override // W9.a
    public final Object invoke() {
        X x3;
        List listW0;
        switch (this.f31512a) {
            case 0:
                Y this$0 = this.f31513b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return B0.d(this$0.a());
            default:
                Y this$02 = this.f31513b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                InterfaceC3798M interfaceC3798MA = this$02.a();
                boolean z3 = interfaceC3798MA instanceof C4082t;
                r rVar = this$02.f31517a;
                if (z3 && Intrinsics.areEqual(B0.g(rVar.f()), interfaceC3798MA) && rVar.f().getKind() == EnumC3808c.f33991b) {
                    InterfaceC3817l interfaceC3817lD = rVar.f().d();
                    Intrinsics.checkNotNull(interfaceC3817lD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class clsK = B0.k((InterfaceC3811f) interfaceC3817lD);
                    if (clsK != null) {
                        return clsK;
                    }
                    throw new V9.a("Cannot determine receiver Java type of inherited declaration: " + interfaceC3798MA);
                }
                InterfaceC3487g interfaceC3487gC = rVar.c();
                boolean z7 = interfaceC3487gC instanceof C3480D;
                int i7 = this$02.f31518b;
                if (z7) {
                    if (rVar.i()) {
                        C3480D c3480d = (C3480D) interfaceC3487gC;
                        C0710f c0710fC = c3480d.c(i7 + 1);
                        int i9 = c3480d.c(0).f9127b + 1;
                        listW0 = K9.t.W0(c3480d.f31943b.a(), new C0710f(c0710fC.f9126a - i9, c0710fC.f9127b - i9, 1));
                    } else {
                        C3480D c3480d2 = (C3480D) interfaceC3487gC;
                        listW0 = K9.t.W0(c3480d2.f31943b.a(), c3480d2.c(i7));
                    }
                    Type[] typeArr = (Type[]) listW0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new V9.a("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) AbstractC0528l.D0(typeArr2);
                    }
                    x3 = new X(typeArr2);
                } else {
                    if (!(interfaceC3487gC instanceof C3479C)) {
                        return (Type) interfaceC3487gC.a().get(i7);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((C3479C) interfaceC3487gC).f31940d.get(i7)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new V9.a("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) AbstractC0528l.D0(typeArr3);
                    }
                    x3 = new X(typeArr3);
                }
                return x3;
        }
    }
}
