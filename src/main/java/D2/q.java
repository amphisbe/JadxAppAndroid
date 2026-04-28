package D2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T2.f f1349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f1350b;

    public q(T2.f fVar, Executor executor) {
        this.f1349a = fVar;
        this.f1350b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f1349a.equals(((q) obj).f1349a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1349a.hashCode();
    }
}
