package ba;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0987D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0987D f11826c = new C0987D(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0988E f11827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0984A f11828b;

    public C0987D(EnumC0988E enumC0988E, InterfaceC0984A interfaceC0984A) {
        String str;
        this.f11827a = enumC0988E;
        this.f11828b = interfaceC0984A;
        if ((enumC0988E == null) == (interfaceC0984A == null)) {
            return;
        }
        if (enumC0988E == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC0988E + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0987D)) {
            return false;
        }
        C0987D c0987d = (C0987D) obj;
        return this.f11827a == c0987d.f11827a && Intrinsics.areEqual(this.f11828b, c0987d.f11828b);
    }

    public final int hashCode() {
        EnumC0988E enumC0988E = this.f11827a;
        int iHashCode = (enumC0988E == null ? 0 : enumC0988E.hashCode()) * 31;
        InterfaceC0984A interfaceC0984A = this.f11828b;
        return iHashCode + (interfaceC0984A != null ? interfaceC0984A.hashCode() : 0);
    }

    public final String toString() {
        EnumC0988E enumC0988E = this.f11827a;
        int i7 = enumC0988E == null ? -1 : AbstractC0986C.f11825a[enumC0988E.ordinal()];
        if (i7 == -1) {
            return "*";
        }
        InterfaceC0984A interfaceC0984A = this.f11828b;
        if (i7 == 1) {
            return String.valueOf(interfaceC0984A);
        }
        if (i7 == 2) {
            return "in " + interfaceC0984A;
        }
        if (i7 != 3) {
            throw new A0.f();
        }
        return "out " + interfaceC0984A;
    }
}
