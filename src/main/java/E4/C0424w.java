package E4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0424w implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8.f f2329b;

    public /* synthetic */ C0424w(t8.f fVar, int i7) {
        this.f2328a = i7;
        this.f2329b = fVar;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f2328a) {
            case 0:
                t8.f dialog = this.f2329b;
                Intrinsics.checkNotNullParameter(dialog, "$dialog");
                dialog.c();
                break;
            case 1:
                t8.f dialog2 = this.f2329b;
                Intrinsics.checkNotNullParameter(dialog2, "$dialog");
                dialog2.c();
                break;
            case 2:
                t8.f dialog3 = this.f2329b;
                Intrinsics.checkNotNullParameter(dialog3, "$dialog");
                dialog3.c();
                break;
            case 3:
                this.f2329b.c();
                break;
            default:
                this.f2329b.c();
                break;
        }
        return J9.A.f4453a;
    }
}
