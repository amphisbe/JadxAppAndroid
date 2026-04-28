package Wb;

import dc.C3340k;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;

/* JADX INFO: renamed from: Wb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0636c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3340k f8151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3340k f8152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3340k f8153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3340k f8154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C3340k f8155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C3340k f8156i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3340k f8157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3340k f8158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8159c;

    static {
        C3340k c3340k = C3340k.f31224d;
        f8151d = C4350b.r(":");
        f8152e = C4350b.r(":status");
        f8153f = C4350b.r(":method");
        f8154g = C4350b.r(":path");
        f8155h = C4350b.r(":scheme");
        f8156i = C4350b.r(":authority");
    }

    public C0636c(C3340k name, C3340k value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f8157a = name;
        this.f8158b = value;
        this.f8159c = value.d() + name.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0636c)) {
            return false;
        }
        C0636c c0636c = (C0636c) obj;
        return Intrinsics.areEqual(this.f8157a, c0636c.f8157a) && Intrinsics.areEqual(this.f8158b, c0636c.f8158b);
    }

    public final int hashCode() {
        return this.f8158b.hashCode() + (this.f8157a.hashCode() * 31);
    }

    public final String toString() {
        return this.f8157a.r() + ": " + this.f8158b.r();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0636c(String name, String value) {
        this(C4350b.r(name), C4350b.r(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        C3340k c3340k = C3340k.f31224d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0636c(C3340k name, String value) {
        this(name, C4350b.r(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        C3340k c3340k = C3340k.f31224d;
    }
}
