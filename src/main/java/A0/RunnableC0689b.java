package a0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0689b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0692e f9044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.b f9045c;

    public /* synthetic */ RunnableC0689b(C0692e c0692e, U.b bVar, int i7) {
        this.f9043a = i7;
        this.f9044b = c0692e;
        this.f9045c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9043a) {
            case 0:
                C0692e this$0 = this.f9044b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                U.b e2 = this.f9045c;
                Intrinsics.checkNotNullParameter(e2, "$e");
                ((T.d) this$0.f()).a(e2);
                break;
            default:
                C0692e this$02 = this.f9044b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                U.b e10 = this.f9045c;
                Intrinsics.checkNotNullParameter(e10, "$e");
                ((T.d) this$02.f()).a(e10);
                break;
        }
    }
}
