package xa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xa.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4623m implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4624n f38836b;

    public /* synthetic */ C4623m(C4624n c4624n, int i7) {
        this.f38835a = i7;
        this.f38836b = c4624n;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Ia.f it = (Ia.f) obj;
        switch (this.f38835a) {
            case 0:
                C4624n this$0 = this.f38836b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                return this$0.N(it);
            default:
                C4624n this$02 = this.f38836b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                return this$02.O(it);
        }
    }
}
