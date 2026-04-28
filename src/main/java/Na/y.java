package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5990b = 0;

    public y(byte b8) {
        super(Byte.valueOf(b8));
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        B bF;
        B bF2;
        B bF3;
        B bF4;
        switch (this.f5990b) {
            case 0:
                Intrinsics.checkNotNullParameter(module, "module");
                InterfaceC3811f interfaceC3811fR = Yb.l.R(module, ha.o.f32879S);
                return (interfaceC3811fR == null || (bF = interfaceC3811fR.f()) == null) ? bb.l.c(bb.k.f11905z, "UByte") : bF;
            case 1:
                Intrinsics.checkNotNullParameter(module, "module");
                InterfaceC3811f interfaceC3811fR2 = Yb.l.R(module, ha.o.f32881U);
                return (interfaceC3811fR2 == null || (bF2 = interfaceC3811fR2.f()) == null) ? bb.l.c(bb.k.f11905z, "UInt") : bF2;
            case 2:
                Intrinsics.checkNotNullParameter(module, "module");
                InterfaceC3811f interfaceC3811fR3 = Yb.l.R(module, ha.o.f32882V);
                return (interfaceC3811fR3 == null || (bF3 = interfaceC3811fR3.f()) == null) ? bb.l.c(bb.k.f11905z, "ULong") : bF3;
            default:
                Intrinsics.checkNotNullParameter(module, "module");
                InterfaceC3811f interfaceC3811fR4 = Yb.l.R(module, ha.o.f32880T);
                return (interfaceC3811fR4 == null || (bF4 = interfaceC3811fR4.f()) == null) ? bb.l.c(bb.k.f11905z, "UShort") : bF4;
        }
    }

    @Override // Na.g
    public final String toString() {
        switch (this.f5990b) {
            case 0:
                return ((Number) this.f5978a).intValue() + ".toUByte()";
            case 1:
                return ((Number) this.f5978a).intValue() + ".toUInt()";
            case 2:
                return ((Number) this.f5978a).longValue() + ".toULong()";
            default:
                return ((Number) this.f5978a).intValue() + ".toUShort()";
        }
    }

    public y(short s3) {
        super(Short.valueOf(s3));
    }

    public y(int i7) {
        super(Integer.valueOf(i7));
    }

    public y(long j) {
        super(Long.valueOf(j));
    }
}
