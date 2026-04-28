package ob;

/* JADX INFO: loaded from: classes4.dex */
public abstract class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f35550a = new ThreadLocal();

    public static W a() {
        ThreadLocal threadLocal = f35550a;
        W w9 = (W) threadLocal.get();
        if (w9 != null) {
            return w9;
        }
        C4147g c4147g = new C4147g(Thread.currentThread());
        threadLocal.set(c4147g);
        return c4147g;
    }
}
