package ob;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: ob.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4149h implements InterfaceC4151i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35627b;

    public /* synthetic */ C4149h(Object obj, int i7) {
        this.f35626a = i7;
        this.f35627b = obj;
    }

    @Override // ob.InterfaceC4151i
    public final void a(Throwable th) {
        switch (this.f35626a) {
            case 0:
                ((ScheduledFuture) this.f35627b).cancel(false);
                break;
            case 1:
                ((W9.l) this.f35627b).invoke(th);
                break;
            default:
                ((O) this.f35627b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f35626a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f35627b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((W9.l) this.f35627b).getClass().getSimpleName() + '@' + AbstractC4133C.p(this) + ']';
            default:
                return "DisposeOnCancel[" + ((O) this.f35627b) + ']';
        }
    }
}
