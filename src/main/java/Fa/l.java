package fa;

import K9.AbstractC0528l;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f31971e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Field field, boolean z3, int i7) {
        super(field, z3);
        this.f31971e = i7;
    }

    @Override // fa.x
    public void c(Object[] args) {
        switch (this.f31971e) {
            case 1:
                Intrinsics.checkNotNullParameter(args, "args");
                fc.a.e(this, args);
                d(AbstractC0528l.u0(args));
                break;
            default:
                super.c(args);
                break;
        }
    }
}
