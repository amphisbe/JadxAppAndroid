package ea;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3386c0 implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f31542b;

    public /* synthetic */ C3386c0(e0 e0Var, int i7) {
        this.f31541a = i7;
        this.f31542b = e0Var;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f31541a) {
            case 0:
                e0 this$0 = this.f31542b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return new d0(this$0);
            default:
                e0 this$02 = this.f31542b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.j();
        }
    }
}
