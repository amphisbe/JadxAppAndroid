package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f31973f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Field field, boolean z3, boolean z7, int i7) {
        super(field, z3, z7);
        this.f31973f = i7;
    }

    @Override // fa.q, fa.x
    public void c(Object[] args) {
        switch (this.f31973f) {
            case 1:
                Intrinsics.checkNotNullParameter(args, "args");
                super.c(args);
                d(AbstractC0528l.u0(args));
                break;
            default:
                super.c(args);
                break;
        }
    }
}
