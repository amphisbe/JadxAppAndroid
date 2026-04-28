package ea;

import a5.AbstractC0702b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3392i extends AbstractC0702b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ha.e f31554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31555c;

    public C3392i(Ha.e signature) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f31554b = signature;
        this.f31555c = signature.k();
    }

    @Override // a5.AbstractC0702b
    public final String e() {
        return this.f31555c;
    }
}
