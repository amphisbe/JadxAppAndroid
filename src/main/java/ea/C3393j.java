package ea;

import a5.AbstractC0702b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3393j extends AbstractC0702b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ha.e f31558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31559c;

    public C3393j(Ha.e signature) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f31558b = signature;
        this.f31559c = signature.k();
    }

    @Override // a5.AbstractC0702b
    public final String e() {
        return this.f31559c;
    }
}
