package Ba;

import ka.C3804T;
import kotlin.jvm.internal.Intrinsics;
import pa.C4226b;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Xa.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4226b f624b;

    public p(C4226b binaryClass, Xa.l abiStability) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f624b = binaryClass;
    }

    @Override // ka.InterfaceC3803S
    public final void a() {
        C3804T NO_SOURCE_FILE = C3804T.f33985b;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
    }

    public final String toString() {
        return p.class.getSimpleName() + ": " + this.f624b;
    }
}
