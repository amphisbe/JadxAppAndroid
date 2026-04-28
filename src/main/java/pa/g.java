package pa;

import ka.C3804T;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;
import qa.r;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements InterfaceC3803S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f36100b;

    public g(r javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        this.f36100b = javaElement;
    }

    @Override // ka.InterfaceC3803S
    public final void a() {
        C3804T NO_SOURCE_FILE = C3804T.f33985b;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Z1.a.x(g.class, sb2, ": ");
        sb2.append(this.f36100b);
        return sb2.toString();
    }
}
