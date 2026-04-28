package ob;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ob.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4145f extends AbstractC4135a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f35620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f35621e;

    public C4145f(N9.i iVar, Thread thread, W w9) {
        super(iVar, true);
        this.f35620d = thread;
        this.f35621e = w9;
    }

    @Override // ob.p0
    public final void q(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f35620d;
        if (Intrinsics.areEqual(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
