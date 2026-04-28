package ka;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34014b;

    public k0(String name, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f34013a = name;
        this.f34014b = z3;
    }

    public Integer a(k0 second) {
        Intrinsics.checkNotNullParameter(second, "visibility");
        L9.g gVar = j0.f34012a;
        Intrinsics.checkNotNullParameter(this, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (this == second) {
            return 0;
        }
        L9.g gVar2 = j0.f34012a;
        Integer num = (Integer) gVar2.get(this);
        Integer num2 = (Integer) gVar2.get(second);
        if (num == null || num2 == null || Intrinsics.areEqual(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public String b() {
        return this.f34013a;
    }

    public k0 c() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
