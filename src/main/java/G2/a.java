package G2;

import E0.g;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3233c;

    public a(String str, boolean z3) {
        this.f3231a = str;
        this.f3232b = z3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final synchronized Thread newThread(Runnable runnable) {
        g gVar;
        gVar = new g(this, runnable, "glide-" + this.f3231a + "-thread-" + this.f3233c);
        this.f3233c = this.f3233c + 1;
        return gVar;
    }
}
