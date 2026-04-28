package v6;

import android.util.Log;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends AbstractRunnableC4528c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f38294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f38295b;

    public u(ExecutorService executorService, TimeUnit timeUnit) {
        this.f38294a = executorService;
        this.f38295b = timeUnit;
    }

    @Override // v6.AbstractRunnableC4528c
    public final void a() {
        ExecutorService executorService = this.f38294a;
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Executing shutdown hook for awaitEvenIfOnMainThread task continuation executor", null);
            }
            executorService.shutdown();
            if (executorService.awaitTermination(2L, this.f38295b)) {
                return;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "awaitEvenIfOnMainThread task continuation executor did not shut down in the allocated time. Requesting immediate shutdown.", null);
            }
            executorService.shutdownNow();
        } catch (InterruptedException unused) {
            Locale locale = Locale.US;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Interrupted while waiting for awaitEvenIfOnMainThread task continuation executor to shut down. Requesting immediate shutdown.", null);
            }
            executorService.shutdownNow();
        }
    }
}
