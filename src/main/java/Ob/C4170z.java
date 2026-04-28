package ob;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4170z extends N9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4148g0 f35664b = new C4148g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35665a;

    public C4170z(String str) {
        super(f35664b);
        this.f35665a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4170z) && Intrinsics.areEqual(this.f35665a, ((C4170z) obj).f35665a);
    }

    public final int hashCode() {
        return this.f35665a.hashCode();
    }

    public final String toString() {
        return com.applovin.impl.N.n(new StringBuilder("CoroutineName("), this.f35665a, ')');
    }
}
