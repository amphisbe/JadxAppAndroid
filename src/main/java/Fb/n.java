package Fb;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements Cb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J9.n f3121a;

    public n(W9.a aVar) {
        this.f3121a = C8.a.l(aVar);
    }

    public final Cb.g a() {
        return (Cb.g) this.f3121a.getValue();
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return a().c(name);
    }

    @Override // Cb.g
    public final int d() {
        return a().d();
    }

    @Override // Cb.g
    public final String e(int i7) {
        return a().e(i7);
    }

    @Override // Cb.g
    public final List f(int i7) {
        return a().f(i7);
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        return a().g(i7);
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return a().getKind();
    }

    @Override // Cb.g
    public final String h() {
        return a().h();
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        return a().i(i7);
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }
}
