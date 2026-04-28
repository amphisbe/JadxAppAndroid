package d;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3283d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f30901b;

    public /* synthetic */ RunnableC3283d(AbstractActivityC3295p abstractActivityC3295p, int i7) {
        this.f30900a = i7;
        this.f30901b = abstractActivityC3295p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30900a) {
            case 0:
                AbstractActivityC3295p this$0 = this.f30901b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.invalidateMenu();
                return;
            default:
                AbstractActivityC3295p this$02 = this.f30901b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!Intrinsics.areEqual(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e10) {
                    if (!Intrinsics.areEqual(e10.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e10;
                    }
                    return;
                }
        }
    }
}
