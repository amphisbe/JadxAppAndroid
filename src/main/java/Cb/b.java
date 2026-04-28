package Cb;

import ba.InterfaceC0999d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0999d f1066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1067c;

    public b(h original, InterfaceC0999d kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.f1065a = original;
        this.f1066b = kClass;
        this.f1067c = original.f1077a + '<' + kClass.getSimpleName() + '>';
    }

    @Override // Cb.g
    public final boolean b() {
        return false;
    }

    @Override // Cb.g
    public final int c(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f1065a.c(name);
    }

    @Override // Cb.g
    public final int d() {
        return this.f1065a.f1079c;
    }

    @Override // Cb.g
    public final String e(int i7) {
        return this.f1065a.f1082f[i7];
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && Intrinsics.areEqual(this.f1065a, bVar.f1065a) && Intrinsics.areEqual(bVar.f1066b, this.f1066b);
    }

    @Override // Cb.g
    public final List f(int i7) {
        return this.f1065a.f1084h[i7];
    }

    @Override // Cb.g
    public final g g(int i7) {
        return this.f1065a.f1083g[i7];
    }

    @Override // Cb.g
    public final List getAnnotations() {
        return this.f1065a.f1080d;
    }

    @Override // Cb.g
    public final U8.b getKind() {
        return this.f1065a.f1078b;
    }

    @Override // Cb.g
    public final String h() {
        return this.f1067c;
    }

    public final int hashCode() {
        return this.f1067c.hashCode() + (this.f1066b.hashCode() * 31);
    }

    @Override // Cb.g
    public final boolean i(int i7) {
        return this.f1065a.f1085i[i7];
    }

    @Override // Cb.g
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f1066b + ", original: " + this.f1065a + ')';
    }
}
