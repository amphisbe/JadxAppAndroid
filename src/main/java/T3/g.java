package T3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8.f f7521b;

    public /* synthetic */ g(t8.f fVar, int i7) {
        this.f7520a = i7;
        this.f7521b = fVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f7520a) {
            case 0:
                t8.f popup = this.f7521b;
                Intrinsics.checkNotNullParameter(popup, "$popup");
                popup.c();
                break;
            case 1:
                t8.f popup2 = this.f7521b;
                Intrinsics.checkNotNullParameter(popup2, "$popup");
                popup2.c();
                break;
            default:
                t8.f popup3 = this.f7521b;
                Intrinsics.checkNotNullParameter(popup3, "$popup");
                popup3.c();
                break;
        }
        return J9.A.f4453a;
    }
}
