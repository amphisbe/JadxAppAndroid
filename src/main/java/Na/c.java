package Na;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5975b = 1;

    public /* synthetic */ c(Object obj) {
        super(obj);
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        switch (this.f5975b) {
            case 0:
                Intrinsics.checkNotNullParameter(module, "module");
                ha.i iVarC = module.c();
                iVarC.getClass();
                B bS = iVarC.s(ha.k.f32844f);
                Intrinsics.checkNotNullExpressionValue(bS, "getBooleanType(...)");
                return bS;
            case 1:
                Intrinsics.checkNotNullParameter(module, "module");
                ha.i iVarC2 = module.c();
                iVarC2.getClass();
                B bS2 = iVarC2.s(ha.k.f32849m);
                Intrinsics.checkNotNullExpressionValue(bS2, "getDoubleType(...)");
                return bS2;
            default:
                Intrinsics.checkNotNullParameter(module, "module");
                ha.i iVarC3 = module.c();
                iVarC3.getClass();
                B bS3 = iVarC3.s(ha.k.k);
                Intrinsics.checkNotNullExpressionValue(bS3, "getFloatType(...)");
                return bS3;
        }
    }

    @Override // Na.g
    public String toString() {
        switch (this.f5975b) {
            case 1:
                return ((Number) this.f5978a).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) this.f5978a).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public c(double d9) {
        super(Double.valueOf(d9));
    }

    public c(float f5) {
        super(Float.valueOf(f5));
    }
}
