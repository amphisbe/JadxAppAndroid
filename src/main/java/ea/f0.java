package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f31549b;

    public /* synthetic */ f0(h0 h0Var, int i7) {
        this.f31548a = i7;
        this.f31549b = h0Var;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31548a) {
            case 0:
                h0 this$0 = this.f31549b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return new g0(this$0);
            default:
                h0 this$02 = this.f31549b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.j();
        }
    }
}
