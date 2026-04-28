package fa;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends m implements InterfaceC3486f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f31970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Field field, Object obj) {
        super(field, false);
        Intrinsics.checkNotNullParameter(field, "field");
        this.f31970e = obj;
    }

    @Override // fa.m, fa.InterfaceC3487g
    public final Object call(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        fc.a.e(this, args);
        return ((Field) this.f31980a).get(this.f31970e);
    }
}
