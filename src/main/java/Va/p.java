package Va;

import Da.G;
import Za.AbstractC0685y;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f8028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f8029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Xa.u f8030d;

    public /* synthetic */ p(t tVar, G g10, Xa.u uVar, int i7) {
        this.f8027a = i7;
        this.f8028b = tVar;
        this.f8029c = g10;
        this.f8030d = uVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f8027a) {
            case 0:
                t this$0 = this.f8028b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                G proto = this.f8029c;
                Intrinsics.checkNotNullParameter(proto, "$proto");
                Xa.u property = this.f8030d;
                Intrinsics.checkNotNullParameter(property, "$property");
                Ya.o oVar = ((j) this$0.f8044a.f1488a).f7995a;
                p pVar = new p(this$0, proto, property, 2);
                Ya.l lVar = (Ya.l) oVar;
                lVar.getClass();
                return new Ya.h(lVar, pVar);
            case 1:
                t this$02 = this.f8028b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                G proto2 = this.f8029c;
                Intrinsics.checkNotNullParameter(proto2, "$proto");
                Xa.u property2 = this.f8030d;
                Intrinsics.checkNotNullParameter(property2, "$property");
                Ya.o oVar2 = ((j) this$02.f8044a.f1488a).f7995a;
                p pVar2 = new p(this$02, proto2, property2, 3);
                Ya.l lVar2 = (Ya.l) oVar2;
                lVar2.getClass();
                return new Ya.h(lVar2, pVar2);
            case 2:
                t this$03 = this.f8028b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                G proto3 = this.f8029c;
                Intrinsics.checkNotNullParameter(proto3, "$proto");
                Xa.u property3 = this.f8030d;
                Intrinsics.checkNotNullParameter(property3, "$property");
                C1.E eA = this$03.a((InterfaceC3817l) this$03.f8044a.f1490c);
                Intrinsics.checkNotNull(eA);
                InterfaceC0630b interfaceC0630b = ((j) this$03.f8044a.f1488a).f7999e;
                AbstractC0685y returnType = property3.getReturnType();
                Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                return (Na.g) interfaceC0630b.A(eA, proto3, returnType);
            default:
                t this$04 = this.f8028b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                G proto4 = this.f8029c;
                Intrinsics.checkNotNullParameter(proto4, "$proto");
                Xa.u property4 = this.f8030d;
                Intrinsics.checkNotNullParameter(property4, "$property");
                C1.E eA2 = this$04.a((InterfaceC3817l) this$04.f8044a.f1490c);
                Intrinsics.checkNotNull(eA2);
                InterfaceC0630b interfaceC0630b2 = ((j) this$04.f8044a.f1488a).f7999e;
                AbstractC0685y returnType2 = property4.getReturnType();
                Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                return (Na.g) interfaceC0630b2.Z(eA2, proto4, returnType2);
        }
    }
}
