package E0;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import i1.AbstractC3665a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2064a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2065b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AbstractC3665a abstractC3665a) {
        super("ExoPlayer:SimpleDecoder");
        this.f2065b = abstractC3665a;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f2064a) {
            case 0:
                AbstractC3665a abstractC3665a = (AbstractC3665a) this.f2065b;
                abstractC3665a.getClass();
                do {
                    try {
                    } catch (InterruptedException e2) {
                        throw new IllegalStateException(e2);
                    }
                    break;
                } while (abstractC3665a.d());
                return;
            default:
                Process.setThreadPriority(9);
                if (((G2.a) this.f2065b).f3232b) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                    return;
                } catch (Throwable th) {
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(G2.a aVar, Runnable runnable, String str) {
        super(runnable, str);
        this.f2065b = aVar;
    }
}
