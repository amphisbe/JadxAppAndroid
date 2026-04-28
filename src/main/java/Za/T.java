package Za;

import kotlin.jvm.internal.Intrinsics;
import ya.C4724a;

/* JADX INFO: loaded from: classes4.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.W f8957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4724a f8958b;

    public T(ka.W typeParameter, C4724a typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        this.f8957a = typeParameter;
        this.f8958b = typeAttr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T)) {
            return false;
        }
        T t10 = (T) obj;
        return Intrinsics.areEqual(t10.f8957a, this.f8957a) && Intrinsics.areEqual(t10.f8958b, this.f8958b);
    }

    public final int hashCode() {
        int iHashCode = this.f8957a.hashCode();
        return this.f8958b.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f8957a + ", typeAttr=" + this.f8958b + ')';
    }
}
