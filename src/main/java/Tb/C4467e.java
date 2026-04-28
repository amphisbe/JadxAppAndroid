package tb;

/* JADX INFO: renamed from: tb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4467e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient N9.i f37651a;

    public C4467e(N9.i iVar) {
        this.f37651a = iVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f37651a.toString();
    }
}
