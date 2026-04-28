package h7;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f32809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f32810b;

    static {
        f32809a = System.getProperty("surefire.test.class.path") != null;
        f32810b = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
