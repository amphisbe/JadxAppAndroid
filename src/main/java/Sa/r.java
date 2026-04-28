package Sa;

import K9.w;
import kotlin.jvm.internal.Intrinsics;
import y6.u0;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f7373b;

    public /* synthetic */ r(s sVar, int i7) {
        this.f7372a = i7;
        this.f7373b = sVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f7372a) {
            case 0:
                s this$0 = this.f7373b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return K9.p.f0(u0.m(this$0.f7375b), u0.n(this$0.f7375b));
            default:
                s this$02 = this.f7373b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.f7376c ? K9.p.g0(u0.l(this$02.f7375b)) : w.f4882a;
        }
    }
}
