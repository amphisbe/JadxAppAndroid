package Za;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class B extends e0 implements db.e, db.f {
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] value = {"[", Ka.f.f4911c.x((InterfaceC3855b) it.next(), null), "] "};
            Intrinsics.checkNotNullParameter(sb2, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            for (int i7 = 0; i7 < 3; i7++) {
                sb2.append(value[i7]);
            }
        }
        sb2.append(h0());
        if (!b0().isEmpty()) {
            K9.t.H0(b0(), sb2, ", ", (112 & 4) != 0 ? "" : "<", (112 & 8) != 0 ? "" : ">", -1, "...", (112 & 64) != 0 ? null : null);
        }
        if (m0()) {
            sb2.append("?");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // Za.e0
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public abstract B u0(boolean z3);

    @Override // Za.e0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public abstract B w0(K k);
}
