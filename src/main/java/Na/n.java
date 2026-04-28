package Na;

import Za.AbstractC0664c;
import Za.K;
import Za.P;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f5985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.n f5986b;

    public n(Set set) {
        K.f8938b.getClass();
        K attributes = K.f8939c;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(this, "constructor");
        AbstractC0664c.w(bb.l.a(bb.h.f11862c, true, "unknown integer literal type"), attributes, this, K9.w.f4882a, false);
        this.f5986b = C8.a.l(new Ka.g(this, 2));
        this.f5985a = set;
    }

    @Override // Za.P
    public final ha.i c() {
        throw null;
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        return null;
    }

    @Override // Za.P
    public final Collection e() {
        return (List) this.f5986b.getValue();
    }

    @Override // Za.P
    public final boolean f() {
        return false;
    }

    @Override // Za.P
    public final List getParameters() {
        return K9.w.f4882a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + K9.t.J0(this.f5985a, ",", null, null, l.f5983a, 30) + ']');
        return sb2.toString();
    }
}
