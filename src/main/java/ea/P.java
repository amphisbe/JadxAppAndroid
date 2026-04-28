package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class P implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f31497b;

    public /* synthetic */ P(V v10, int i7) {
        this.f31496a = i7;
        this.f31497b = v10;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31496a) {
            case 0:
                V this$0 = this.f31497b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return new T(this$0);
            default:
                V this$02 = this.f31497b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return C8.a.g(this$02.f31510b);
        }
    }
}
