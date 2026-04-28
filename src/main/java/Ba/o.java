package Ba;

import java.util.Map;
import ka.C3804T;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import xa.C4626p;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements InterfaceC3803S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4626p f623b;

    public o(C4626p packageFragment) {
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f623b = packageFragment;
    }

    @Override // ka.InterfaceC3803S
    public final void a() {
        C3804T NO_SOURCE_FILE = C3804T.f33985b;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C4626p c4626p = this.f623b;
        sb2.append(c4626p);
        sb2.append(": ");
        sb2.append(((Map) U8.b.v(c4626p.f38851i, C4626p.f38848m[0])).keySet());
        return sb2.toString();
    }
}
