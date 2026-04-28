package q2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4249f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4249f f36172c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I4.d f36173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I4.d f36174b;

    static {
        C4245b c4245b = C4245b.f36168b;
        f36172c = new C4249f(c4245b, c4245b);
    }

    public C4249f(I4.d dVar, I4.d dVar2) {
        this.f36173a = dVar;
        this.f36174b = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4249f)) {
            return false;
        }
        C4249f c4249f = (C4249f) obj;
        return Intrinsics.areEqual(this.f36173a, c4249f.f36173a) && Intrinsics.areEqual(this.f36174b, c4249f.f36174b);
    }

    public final int hashCode() {
        return this.f36174b.hashCode() + (this.f36173a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f36173a + ", height=" + this.f36174b + ')';
    }
}
