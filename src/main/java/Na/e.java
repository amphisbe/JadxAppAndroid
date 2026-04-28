package Na;

import Za.AbstractC0685y;
import Za.B;
import com.applovin.impl.N;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends o {
    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ha.i iVarC = module.c();
        iVarC.getClass();
        B bS = iVarC.s(ha.k.f32845g);
        Intrinsics.checkNotNullExpressionValue(bS, "getCharType(...)");
        return bS;
    }

    @Override // Na.g
    public final String toString() {
        String strValueOf;
        Object obj = this.f5978a;
        Integer numValueOf = Integer.valueOf(((Character) obj).charValue());
        char cCharValue = ((Character) obj).charValue();
        if (cCharValue == '\b') {
            strValueOf = "\\b";
        } else if (cCharValue == '\t') {
            strValueOf = "\\t";
        } else if (cCharValue == '\n') {
            strValueOf = "\\n";
        } else if (cCharValue == '\f') {
            strValueOf = "\\f";
        } else if (cCharValue == '\r') {
            strValueOf = "\\r";
        } else {
            byte type = (byte) Character.getType(cCharValue);
            strValueOf = (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? "?" : String.valueOf(cCharValue);
        }
        return N.m("\\u%04X ('%s')", "format(...)", 2, new Object[]{numValueOf, strValueOf});
    }
}
