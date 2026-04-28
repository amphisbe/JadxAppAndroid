package H0;

import F0.C0459f;
import F0.T;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f3627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3628b;

    public /* synthetic */ l(Handler handler, T t10) {
        this.f3627a = handler;
        this.f3628b = t10;
    }

    public void a(C0459f c0459f) {
        synchronized (c0459f) {
        }
        Handler handler = this.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0485f(this, c0459f, 1));
        }
    }
}
