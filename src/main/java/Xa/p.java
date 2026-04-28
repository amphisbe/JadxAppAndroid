package Xa;

import K9.K;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f8537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f8538c;

    public /* synthetic */ p(r rVar, s sVar, int i7) {
        this.f8536a = i7;
        this.f8537b = rVar;
        this.f8538c = sVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f8536a) {
            case 0:
                r this$0 = this.f8537b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                s this$1 = this.f8538c;
                Intrinsics.checkNotNullParameter(this$1, "this$1");
                return K.E(this$0.f8543a.keySet(), this$1.o());
            default:
                r this$02 = this.f8537b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                s this$12 = this.f8538c;
                Intrinsics.checkNotNullParameter(this$12, "this$1");
                return K.E(this$02.f8544b.keySet(), this$12.p());
        }
    }
}
