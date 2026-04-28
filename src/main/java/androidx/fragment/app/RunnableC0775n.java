package androidx.fragment.app;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0775n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f10092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0779q f10093c;

    public /* synthetic */ RunnableC0775n(I0 i02, C0779q c0779q, int i7) {
        this.f10091a = i7;
        this.f10092b = i02;
        this.f10093c = c0779q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10091a) {
            case 0:
                I0 operation = this.f10092b;
                Intrinsics.checkNotNullParameter(operation, "$operation");
                C0779q this$0 = this.f10093c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
                }
                operation.c(this$0);
                break;
            default:
                I0 operation2 = this.f10092b;
                Intrinsics.checkNotNullParameter(operation2, "$operation");
                C0779q this$02 = this.f10093c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation2 + " has completed");
                }
                operation2.c(this$02);
                break;
        }
    }
}
