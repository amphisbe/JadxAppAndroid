package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.EnumC3812g;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.b f5980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ia.f f5981c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Ia.b enumClassId, Ia.f enumEntryName) {
        super(new J9.j(enumClassId, enumEntryName));
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        this.f5980b = enumClassId;
        this.f5981c = enumEntryName;
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        B bF;
        Intrinsics.checkNotNullParameter(module, "module");
        Ia.b bVar = this.f5980b;
        InterfaceC3811f interfaceC3811fR = Yb.l.R(module, bVar);
        if (interfaceC3811fR != null) {
            int i7 = La.e.f5410a;
            if (!La.e.n(interfaceC3811fR, EnumC3812g.f34004c)) {
                interfaceC3811fR = null;
            }
            if (interfaceC3811fR != null && (bF = interfaceC3811fR.f()) != null) {
                return bF;
            }
        }
        return bb.l.c(bb.k.f11878A, bVar.toString(), this.f5981c.f4115a);
    }

    @Override // Na.g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f5980b.f());
        sb2.append('.');
        sb2.append(this.f5981c);
        return sb2.toString();
    }
}
