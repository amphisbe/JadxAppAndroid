package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Z implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3384b0 f31522b;

    public /* synthetic */ Z(C3384b0 c3384b0, int i7) {
        this.f31521a = i7;
        this.f31522b = c3384b0;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31521a) {
            case 0:
                C3384b0 this$0 = this.f31522b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return new C3382a0(this$0);
            default:
                C3384b0 this$02 = this.f31522b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.k(this$02.j(), null, null);
        }
    }
}
