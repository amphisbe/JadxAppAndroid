package ob;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ob.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4157l extends C4164t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35635c = AtomicIntegerFieldUpdater.newUpdater(C4157l.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C4157l(C4155k c4155k, Throwable th, boolean z3) {
        if (th == null) {
            th = new CancellationException("Continuation " + c4155k + " was cancelled normally");
        }
        super(z3, th);
        this._resumed$volatile = 0;
    }
}
