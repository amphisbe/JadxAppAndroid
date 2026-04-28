package Eb;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Cb.g, InterfaceC0439k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cb.g f2501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2503c;

    public g0(Cb.g original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.f2501a = original;
        this.f2502b = original.h() + '?';
        this.f2503c = X.b(original);
    }

    @Override // Eb.InterfaceC0439k
    public final Set a() {
        return this.f2503c;
    }

    @Override // Cb.g
    public final boolean b() {
        return true;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f2501a.c(name);
    }

    @Override // Cb.g
    public final int d() {
        return this.f2501a.d();
    }

    @Override // Cb.g
    public final String e(int i7) {
        return this.f2501a.e(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return Intrinsics.areEqual(this.f2501a, ((g0) obj).f2501a);
        }
        return false;
    }

    @Override // Cb.g
    public final List f(int i7) {
        return this.f2501a.f(i7);
    }

    @Override // Cb.g
    public final Cb.g g(int i7) {
        return this.f2501a.g(i7);
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return this.f2501a.getAnnotations();
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return this.f2501a.getKind();
    }

    @Override // Cb.g
    public final String h() {
        return this.f2502b;
    }

    public final int hashCode() {
        return this.f2501a.hashCode() * 31;
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        return this.f2501a.i(i7);
    }

    @Override // Cb.g
    public final boolean isInline() {
        return this.f2501a.isInline();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2501a);
        sb2.append('?');
        return sb2.toString();
    }
}
