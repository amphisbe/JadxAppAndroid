package sb;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: sb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4420a extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Object f37296a;

    public C4420a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f37296a = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
