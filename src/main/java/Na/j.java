package Na;

import J9.A;
import Za.AbstractC0685y;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5982b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String message) {
        super(A.f4453a);
        Intrinsics.checkNotNullParameter(message, "message");
        this.f5982b = message;
    }

    @Override // Na.g
    public final AbstractC0685y a(InterfaceC3787B module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return bb.l.c(bb.k.f11899t, this.f5982b);
    }

    @Override // Na.g
    public final Object b() {
        throw new UnsupportedOperationException();
    }

    @Override // Na.g
    public final String toString() {
        return this.f5982b;
    }
}
