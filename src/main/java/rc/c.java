package rc;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f37164a;

    public c(String str, Throwable th) {
        super(str);
        this.f37164a = th;
        setStackTrace(th.getStackTrace());
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return this.f37164a.toString() + ", " + getMessage();
    }
}
