package c0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1020b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1023e f11921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.b f11922c;

    public /* synthetic */ RunnableC1020b(C1023e c1023e, U.b bVar, int i7) {
        this.f11920a = i7;
        this.f11921b = c1023e;
        this.f11922c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11920a) {
            case 0:
                C1023e this$0 = this.f11921b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                U.b e2 = this.f11922c;
                Intrinsics.checkNotNullParameter(e2, "$e");
                ((T.d) this$0.g()).a(e2);
                break;
            default:
                C1023e this$02 = this.f11921b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                U.b e10 = this.f11922c;
                Intrinsics.checkNotNullParameter(e10, "$e");
                ((T.d) this$02.g()).a(e10);
                break;
        }
    }
}
