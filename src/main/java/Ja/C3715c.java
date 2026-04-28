package ja;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ja.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3715c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.b f33446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.b f33447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ia.b f33448c;

    public C3715c(Ia.b javaClass, Ia.b kotlinReadOnly, Ia.b kotlinMutable) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
        Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
        this.f33446a = javaClass;
        this.f33447b = kotlinReadOnly;
        this.f33448c = kotlinMutable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3715c)) {
            return false;
        }
        C3715c c3715c = (C3715c) obj;
        return Intrinsics.areEqual(this.f33446a, c3715c.f33446a) && Intrinsics.areEqual(this.f33447b, c3715c.f33447b) && Intrinsics.areEqual(this.f33448c, c3715c.f33448c);
    }

    public final int hashCode() {
        return this.f33448c.hashCode() + ((this.f33447b.hashCode() + (this.f33446a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.f33446a + ", kotlinReadOnly=" + this.f33447b + ", kotlinMutable=" + this.f33448c + ')';
    }
}
