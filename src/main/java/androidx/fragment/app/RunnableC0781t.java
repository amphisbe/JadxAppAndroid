package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0781t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10146b;

    public /* synthetic */ RunnableC0781t(Object obj, int i7) {
        this.f10145a = i7;
        this.f10146b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10145a) {
            case 0:
                DialogInterfaceOnCancelListenerC0786y dialogInterfaceOnCancelListenerC0786y = (DialogInterfaceOnCancelListenerC0786y) this.f10146b;
                dialogInterfaceOnCancelListenerC0786y.mOnDismissListener.onDismiss(dialogInterfaceOnCancelListenerC0786y.mDialog);
                break;
            case 1:
                M0 m02 = (M0) this.f10146b;
                if (!m02.f9957b.isEmpty()) {
                    m02.i();
                }
                break;
            default:
                ((AbstractC0766i0) this.f10146b).z(true);
                break;
        }
    }
}
