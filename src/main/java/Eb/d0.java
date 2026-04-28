package Eb;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements Cb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cb.f f2492b;

    public d0(String serialName, Cb.f kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f2491a = serialName;
        this.f2492b = kind;
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Cb.g
    public final int d() {
        return 0;
    }

    @Override // Cb.g
    public final String e(int i7) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Cb.g
    public final List f(int i7) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return K9.w.f4882a;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return this.f2492b;
    }

    @Override // Cb.g
    public final String h() {
        return this.f2491a;
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return com.applovin.impl.N.n(new StringBuilder("PrimitiveDescriptor("), this.f2491a, ')');
    }
}
