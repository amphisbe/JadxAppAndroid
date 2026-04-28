package Ta;

import Za.AbstractC0685y;
import Za.B;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3811f f7610a;

    public c(InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        this.f7610a = classDescriptor;
    }

    public final boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return Intrinsics.areEqual(this.f7610a, cVar != null ? cVar.f7610a : null);
    }

    @Override // Ta.d
    public final AbstractC0685y getType() {
        B bF = this.f7610a.f();
        Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
        return bF;
    }

    public final int hashCode() {
        return this.f7610a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        B bF = this.f7610a.f();
        Intrinsics.checkNotNullExpressionValue(bF, "getDefaultType(...)");
        sb2.append(bF);
        sb2.append('}');
        return sb2.toString();
    }
}
