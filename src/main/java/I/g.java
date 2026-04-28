package I;

import android.os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import ob.C4155k;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4155k f3873a;

    public g(C4155k c4155k) {
        super(false);
        this.f3873a = c4155k;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.f3873a.resumeWith(I4.d.e(th));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f3873a.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
