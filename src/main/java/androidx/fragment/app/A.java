package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f9878b;

    public /* synthetic */ A(Fragment fragment, int i7) {
        this.f9877a = i7;
        this.f9878b = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9877a) {
            case 0:
                this.f9878b.startPostponedEnterTransition();
                break;
            default:
                this.f9878b.callStartTransitionListener(false);
                break;
        }
    }
}
