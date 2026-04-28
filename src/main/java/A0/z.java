package A0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83b;

    public /* synthetic */ z(String str, int i7) {
        this.f82a = i7;
        this.f83b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f82a) {
            case 0:
                return new Thread(runnable, this.f83b);
            default:
                Thread thread = new Thread(runnable, this.f83b);
                thread.setPriority(10);
                return thread;
        }
    }
}
