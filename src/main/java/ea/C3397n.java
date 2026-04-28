package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3397n extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3393j f31576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3393j f31577d;

    public C3397n(C3393j getterSignature, C3393j c3393j) {
        Intrinsics.checkNotNullParameter(getterSignature, "getterSignature");
        this.f31576c = getterSignature;
        this.f31577d = c3393j;
    }

    @Override // android.support.v4.media.session.a
    public final String d() {
        return this.f31576c.f31559c;
    }
}
