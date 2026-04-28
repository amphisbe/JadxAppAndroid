package ha;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f32842b;

    public /* synthetic */ j(k kVar, int i7) {
        this.f32841a = i7;
        this.f32842b = kVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f32841a) {
            case 0:
                k this$0 = this.f32842b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return p.f32924l.c(this$0.f32851a);
            default:
                k this$02 = this.f32842b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return p.f32924l.c(this$02.f32852b);
        }
    }
}
