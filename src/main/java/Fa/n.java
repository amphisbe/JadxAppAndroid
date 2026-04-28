package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends q implements InterfaceC3486f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31972f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Field field, boolean z3, Object obj) {
        super(field, z3, false);
        Intrinsics.checkNotNullParameter(field, "field");
        this.f31972f = obj;
    }

    @Override // fa.q, fa.InterfaceC3487g
    public final Object call(Object[] args) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(args, "args");
        c(args);
        ((Field) this.f31980a).set(this.f31972f, AbstractC0528l.t0(args));
        return J9.A.f4453a;
    }
}
