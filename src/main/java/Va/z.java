package Va;

import Da.Q;
import ka.InterfaceC3787B;
import ka.InterfaceC3814i;
import ka.V;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f8058b;

    public /* synthetic */ z(D d9, int i7) {
        this.f8057a = i7;
        this.f8058b = d9;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8057a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                D this$0 = this.f8058b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                D6.e eVar = this$0.f7971a;
                Ia.b bVarO = com.bumptech.glide.e.o((Fa.f) eVar.f1489b, iIntValue);
                boolean z3 = bVarO.f4104c;
                j jVar = (j) eVar.f1488a;
                return z3 ? jVar.b(bVarO) : Yb.l.S(jVar.f7996b, bVarO);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                D this$02 = this.f8058b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                D6.e eVar2 = this$02.f7971a;
                Ia.b classId = com.bumptech.glide.e.o((Fa.f) eVar2.f1489b, iIntValue2);
                if (classId.f4104c) {
                    return null;
                }
                InterfaceC3787B interfaceC3787B = ((j) eVar2.f1488a).f7996b;
                Intrinsics.checkNotNullParameter(interfaceC3787B, "<this>");
                Intrinsics.checkNotNullParameter(classId, "classId");
                InterfaceC3814i interfaceC3814iS = Yb.l.S(interfaceC3787B, classId);
                if (interfaceC3814iS instanceof V) {
                    return (V) interfaceC3814iS;
                }
                return null;
            default:
                Q it = (Q) obj;
                D this$03 = this.f8058b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                return P4.f.y(it, (Fa.g) this$03.f7971a.f1491d);
        }
    }
}
